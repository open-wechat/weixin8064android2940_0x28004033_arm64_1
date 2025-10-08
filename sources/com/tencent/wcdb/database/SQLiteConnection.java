package com.tencent.wcdb.database;

import android.os.Process;
import android.util.Pair;
import android.util.Printer;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.wcdb.CursorWindow;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.database.SQLiteDebug;
import com.tencent.wcdb.database.SQLiteTrace;
import com.tencent.wcdb.extension.SQLiteExtension;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.Log;
import com.tencent.wcdb.support.LruCache;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gl.d4;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class SQLiteConnection implements CancellationSignal.OnCancelListener {
    private static final boolean DEBUG = false;
    private static final String TAG = "WCDB.SQLiteConnection";
    private Throwable mAcquiredStack;
    private Thread mAcquiredThread;
    private int mAcquiredTid;
    private long mAcquiredTimestamp;
    private int mCancellationSignalAttachCount;
    private SQLiteCipherSpec mCipher;
    private final SQLiteDatabaseConfiguration mConfiguration;
    private final int mConnectionId;
    private long mConnectionPtr;
    private final boolean mIsPrimaryConnection;
    private final boolean mIsReadOnlyConnection;
    private int mNativeHandleCount;
    private Operation mNativeOperation;
    private boolean mOnlyAllowReadOnlyOperations;
    private byte[] mPassword;
    private final SQLiteConnectionPool mPool;
    private final PreparedStatementCache mPreparedStatementCache;
    private PreparedStatement mPreparedStatementPool;
    private final OperationLog mRecentOperations = new OperationLog();
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final Pattern TRIM_SQL_PATTERN = Pattern.compile("[\\s]*\\n+[\\s]*");
    private static final String[] HMAC_ALGO_MAPPING = {"HMAC_SHA1", "HMAC_SHA256", "HMAC_SHA512"};
    private static final String[] PBKDF2_ALGO_MAPPING = {"PBKDF2_HMAC_SHA1", "PBKDF2_HMAC_SHA256", "PBKDF2_HMAC_SHA512"};

    public static final class Operation {
        private static final SimpleDateFormat sDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        ArrayList<Object> mBindArgs;
        int mCookie;
        long mEndTime;
        Exception mException;
        boolean mFinished;
        String mKind;
        String mSql;
        long mStartTime;
        int mTid;
        int mType;

        private Operation() {
        }

        public /* synthetic */ Operation(AnonymousClass1 anonymousClass1) {
            this();
        }

        public String getFormattedStartTime() {
            return sDateFormat.format(new Date(this.mStartTime));
        }

        private String getStatus() {
            return !this.mFinished ? "running" : this.mException != null ? StateEvent.ProcessResult.FAILED : "succeeded";
        }

        public void describe(StringBuilder sb6, boolean z16) {
            ArrayList<Object> arrayList;
            sb6.append(this.mKind);
            if (this.mFinished) {
                sb6.append(" took ");
                sb6.append(this.mEndTime - this.mStartTime);
                sb6.append("ms");
            } else {
                sb6.append(" started ");
                sb6.append(System.currentTimeMillis() - this.mStartTime);
                sb6.append("ms ago");
            }
            sb6.append(" - ");
            sb6.append(getStatus());
            if (this.mSql != null) {
                sb6.append(", sql=\"");
                sb6.append(SQLiteConnection.trimSqlForDisplay(this.mSql));
                sb6.append("\"");
            }
            if (this.mTid > 0) {
                sb6.append(", tid=");
                sb6.append(this.mTid);
            }
            if (z16 && (arrayList = this.mBindArgs) != null && arrayList.size() != 0) {
                sb6.append(", bindArgs=[");
                int size = this.mBindArgs.size();
                for (int i16 = 0; i16 < size; i16++) {
                    Object obj = this.mBindArgs.get(i16);
                    if (i16 != 0) {
                        sb6.append(", ");
                    }
                    if (obj == null) {
                        sb6.append("null");
                    } else if (obj instanceof byte[]) {
                        sb6.append("<byte[]>");
                    } else if (obj instanceof String) {
                        sb6.append("\"");
                        sb6.append((String) obj);
                        sb6.append("\"");
                    } else {
                        sb6.append(obj);
                    }
                }
                sb6.append("]");
            }
            Exception exc = this.mException;
            if (exc == null || exc.getMessage() == null) {
                return;
            }
            sb6.append(", exception=\"");
            sb6.append(this.mException.getMessage());
            sb6.append("\"");
        }

        public JSONObject dumpJSON(boolean z16) throws JSONException {
            JSONObject jSONObjectPutOpt = new JSONObject().put("start", this.mStartTime).put("kind", this.mKind).put("duration", (this.mFinished ? this.mEndTime : System.currentTimeMillis()) - this.mStartTime).put("status", getStatus()).putOpt("sql", this.mSql);
            int i16 = this.mTid;
            return jSONObjectPutOpt.putOpt("tid", i16 > 0 ? Integer.valueOf(i16) : null).putOpt("exception", this.mException);
        }
    }

    public static final class PreparedStatement {
        private WeakReference<SQLiteConnection> mConnection;
        private boolean mInCache;
        private boolean mInUse;
        private int mNumParameters;
        private Operation mOperation;
        private PreparedStatement mPoolNext;
        private boolean mReadOnly;
        private String mSql;
        private long mStatementPtr;
        private int mType;

        public PreparedStatement(SQLiteConnection sQLiteConnection) {
            this.mConnection = new WeakReference<>(sQLiteConnection);
        }

        public void attachCancellationSignal(CancellationSignal cancellationSignal) {
            SQLiteConnection sQLiteConnection = this.mConnection.get();
            if (sQLiteConnection == null) {
                return;
            }
            sQLiteConnection.attachCancellationSignal(cancellationSignal);
        }

        public void beginOperation(String str, Object[] objArr) {
            SQLiteConnection sQLiteConnection = this.mConnection.get();
            if (sQLiteConnection == null) {
                return;
            }
            Operation operationBeginOperation = sQLiteConnection.mRecentOperations.beginOperation(str, this.mSql, objArr);
            this.mOperation = operationBeginOperation;
            operationBeginOperation.mType = this.mType;
        }

        public void bindArguments(Object[] objArr) {
            SQLiteConnection sQLiteConnection = this.mConnection.get();
            if (sQLiteConnection == null) {
                return;
            }
            sQLiteConnection.bindArguments(this, objArr);
        }

        public void detachCancellationSignal(CancellationSignal cancellationSignal) {
            SQLiteConnection sQLiteConnection = this.mConnection.get();
            if (sQLiteConnection == null) {
                return;
            }
            sQLiteConnection.detachCancellationSignal(cancellationSignal);
        }

        public void endOperation(String str) {
            SQLiteConnection sQLiteConnection;
            if (this.mOperation == null || (sQLiteConnection = this.mConnection.get()) == null) {
                return;
            }
            if (sQLiteConnection.mRecentOperations.endOperationDeferLog(this.mOperation.mCookie)) {
                sQLiteConnection.mRecentOperations.logOperation(this.mOperation.mCookie, str);
            }
            this.mOperation = null;
        }

        public void failOperation(Exception exc) {
            SQLiteConnection sQLiteConnection;
            if (this.mOperation == null || (sQLiteConnection = this.mConnection.get()) == null) {
                return;
            }
            sQLiteConnection.mRecentOperations.failOperation(this.mOperation.mCookie, exc);
        }

        public long getPtr() {
            return this.mStatementPtr;
        }

        public String getSQL() {
            return this.mSql;
        }

        public int getType() {
            return this.mType;
        }

        public boolean isReadOnly() {
            return this.mReadOnly;
        }

        public void reset(boolean z16) {
            SQLiteConnection sQLiteConnection = this.mConnection.get();
            if (sQLiteConnection == null) {
                return;
            }
            sQLiteConnection.resetStatement(this, z16);
        }
    }

    public final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i16) {
            super(i16);
        }

        public void dump(Printer printer) {
            printer.println("  Prepared statement cache:");
            Map<String, PreparedStatement> mapSnapshot = snapshot();
            if (mapSnapshot.isEmpty()) {
                printer.println("    <none>");
                return;
            }
            int i16 = 0;
            for (Map.Entry<String, PreparedStatement> entry : mapSnapshot.entrySet()) {
                PreparedStatement value = entry.getValue();
                if (value.mInCache) {
                    printer.println("    " + i16 + ": statementPtr=0x" + Long.toHexString(value.getPtr()) + ", numParameters=" + value.mNumParameters + ", type=" + value.mType + ", readOnly=" + value.mReadOnly + ", sql=\"" + SQLiteConnection.trimSqlForDisplay(entry.getKey()) + "\"");
                }
                i16++;
            }
        }

        @Override // com.tencent.wcdb.support.LruCache
        public void entryRemoved(boolean z16, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            preparedStatement.mInCache = false;
            if (preparedStatement.mInUse) {
                return;
            }
            SQLiteConnection.this.finalizePreparedStatement(preparedStatement);
        }
    }

    private SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i16, boolean z16, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec) {
        this.mPassword = bArr;
        this.mCipher = sQLiteCipherSpec != null ? new SQLiteCipherSpec(sQLiteCipherSpec) : null;
        this.mPool = sQLiteConnectionPool;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.mConfiguration = sQLiteDatabaseConfiguration2;
        this.mConnectionId = i16;
        this.mIsPrimaryConnection = z16;
        this.mIsReadOnlyConnection = (sQLiteDatabaseConfiguration.openFlags & 1) != 0;
        this.mPreparedStatementCache = new PreparedStatementCache(sQLiteDatabaseConfiguration2.maxSqlCacheSize);
    }

    private void applyBlockGuardPolicy(PreparedStatement preparedStatement) {
    }

    public void attachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            int i16 = this.mCancellationSignalAttachCount + 1;
            this.mCancellationSignalAttachCount = i16;
            if (i16 == 1) {
                nativeResetCancel(this.mConnectionPtr, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    public void bindArguments(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.mNumParameters) {
            throw new SQLiteBindOrColumnIndexOutOfRangeException("Expected " + preparedStatement.mNumParameters + " bind arguments but " + length + " were provided.");
        }
        if (length == 0) {
            return;
        }
        long ptr = preparedStatement.getPtr();
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = objArr[i16];
            int typeOfObject = DatabaseUtils.getTypeOfObject(obj);
            if (typeOfObject == 0) {
                nativeBindNull(this.mConnectionPtr, ptr, i16 + 1);
            } else if (typeOfObject == 1) {
                nativeBindLong(this.mConnectionPtr, ptr, i16 + 1, ((Number) obj).longValue());
            } else if (typeOfObject == 2) {
                nativeBindDouble(this.mConnectionPtr, ptr, i16 + 1, ((Number) obj).doubleValue());
            } else if (typeOfObject == 4) {
                nativeBindBlob(this.mConnectionPtr, ptr, i16 + 1, (byte[]) obj);
            } else if (obj instanceof Boolean) {
                nativeBindLong(this.mConnectionPtr, ptr, i16 + 1, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                nativeBindString(this.mConnectionPtr, ptr, i16 + 1, obj.toString());
            }
        }
    }

    public void detachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            int i16 = this.mCancellationSignalAttachCount - 1;
            this.mCancellationSignalAttachCount = i16;
            if (i16 == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.mConnectionPtr, false);
            }
        }
    }

    private void dispose(boolean z16) {
        if (this.mConnectionPtr != 0) {
            int i16 = this.mRecentOperations.beginOperation("close", null, null).mCookie;
            try {
                this.mPreparedStatementCache.evictAll();
                nativeClose(this.mConnectionPtr);
                this.mConnectionPtr = 0L;
            } finally {
                this.mRecentOperations.endOperation(i16);
            }
        }
    }

    public void finalizePreparedStatement(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.mConnectionPtr, preparedStatement.getPtr());
        recyclePreparedStatement(preparedStatement);
    }

    private SQLiteDebug.DbStats getMainDbStatsUnsafe(int i16, long j16, long j17) {
        String str = this.mConfiguration.path;
        if (!this.mIsPrimaryConnection) {
            str = str + " (" + this.mConnectionId + ")";
        }
        return new SQLiteDebug.DbStats(str, j16, j17, i16, this.mPreparedStatementCache.hitCount(), this.mPreparedStatementCache.missCount(), this.mPreparedStatementCache.size());
    }

    private static boolean isCacheable(int i16) {
        return i16 == 2 || i16 == 1;
    }

    private static native void nativeBindBlob(long j16, long j17, int i16, byte[] bArr);

    private static native void nativeBindDouble(long j16, long j17, int i16, double d16);

    private static native void nativeBindLong(long j16, long j17, int i16, long j18);

    private static native void nativeBindNull(long j16, long j17, int i16);

    private static native void nativeBindString(long j16, long j17, int i16, String str);

    private static native void nativeCancel(long j16);

    private static native void nativeClose(long j16);

    private static native void nativeExecute(long j16, long j17);

    private static native int nativeExecuteForChangedRowCount(long j16, long j17);

    private static native long nativeExecuteForCursorWindow(long j16, long j17, long j18, int i16, int i17, boolean z16);

    private static native long nativeExecuteForLastInsertedRowId(long j16, long j17);

    private static native long nativeExecuteForLong(long j16, long j17);

    private static native String nativeExecuteForString(long j16, long j17);

    private static native void nativeFinalizeStatement(long j16, long j17);

    private static native int nativeGetColumnCount(long j16, long j17);

    private static native String nativeGetColumnName(long j16, long j17, int i16);

    private static native int nativeGetDbLookaside(long j16);

    private static native int nativeGetParameterCount(long j16, long j17);

    private static native boolean nativeIsReadOnly(long j16, long j17);

    private native long nativeOpen(String str, int i16, String str2);

    private static native long nativePrepareStatement(long j16, String str);

    private static native void nativeRegisterCustomFunction(long j16, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterLocalizedCollators(long j16, String str);

    private static native void nativeResetCancel(long j16, boolean z16);

    private static native void nativeResetStatement(long j16, long j17, boolean z16);

    private static native long nativeSQLiteHandle(long j16, boolean z16);

    private static native void nativeSetKey(long j16, byte[] bArr);

    private static native void nativeSetUpdateNotification(long j16, boolean z16, boolean z17);

    private static native void nativeSetWalHook(long j16);

    private static native long nativeWalCheckpoint(long j16, String str);

    private void notifyChange(String str, String str2, long[] jArr, long[] jArr2, long[] jArr3) {
        this.mPool.notifyChanges(str, str2, jArr, jArr2, jArr3);
    }

    private void notifyCheckpoint(String str, int i16) {
        this.mPool.notifyCheckpoint(str, i16);
    }

    private PreparedStatement obtainPreparedStatement(String str, long j16, int i16, int i17, boolean z16) {
        PreparedStatement preparedStatement = this.mPreparedStatementPool;
        if (preparedStatement != null) {
            this.mPreparedStatementPool = preparedStatement.mPoolNext;
            preparedStatement.mPoolNext = null;
            preparedStatement.mInCache = false;
        } else {
            preparedStatement = new PreparedStatement(this);
        }
        preparedStatement.mSql = str;
        preparedStatement.mStatementPtr = j16;
        preparedStatement.mNumParameters = i16;
        preparedStatement.mType = i17;
        preparedStatement.mReadOnly = z16;
        return preparedStatement;
    }

    public static SQLiteConnection open(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i16, boolean z16, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec) {
        return new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i16, z16, bArr, sQLiteCipherSpec);
    }

    private void recyclePreparedStatement(PreparedStatement preparedStatement) {
        preparedStatement.mSql = null;
        preparedStatement.mPoolNext = this.mPreparedStatementPool;
        this.mPreparedStatementPool = preparedStatement;
    }

    public void resetStatement(PreparedStatement preparedStatement, boolean z16) {
        nativeResetStatement(this.mConnectionPtr, preparedStatement.getPtr(), z16);
    }

    private void setCheckpointStrategy() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection) {
            return;
        }
        if (this.mConfiguration.customWALHookEnabled) {
            nativeSetWalHook(this.mConnectionPtr);
        } else if (executeForLong("PRAGMA wal_autocheckpoint", null, null) != 100) {
            executeForLong("PRAGMA wal_autocheckpoint=100", null, null);
        }
    }

    private void setCipherSpec() {
        SQLiteCipherSpec sQLiteCipherSpec = this.mCipher;
        if (sQLiteCipherSpec != null) {
            if (sQLiteCipherSpec.kdfIteration != 0) {
                execute("PRAGMA kdf_iter=" + this.mCipher.kdfIteration, null, null);
            }
            execute("PRAGMA cipher_use_hmac=" + this.mCipher.hmacEnabled, null, null);
            if (this.mCipher.hmacAlgorithm != -1) {
                execute("PRAGMA cipher_hmac_algorithm=" + HMAC_ALGO_MAPPING[this.mCipher.hmacAlgorithm], null, null);
            }
            if (this.mCipher.kdfAlgorithm != -1) {
                execute("PRAGMA cipher_kdf_algorithm=" + PBKDF2_ALGO_MAPPING[this.mCipher.kdfAlgorithm], null, null);
            }
        }
    }

    private void setForeignKeyModeFromConfiguration() {
        if (this.mIsReadOnlyConnection) {
            return;
        }
        long j16 = this.mConfiguration.foreignKeyConstraintsEnabled ? 1L : 0L;
        if (executeForLong("PRAGMA foreign_keys", null, null) != j16) {
            execute("PRAGMA foreign_keys=" + j16, null, null);
        }
    }

    private void setJournalMode(String str) {
        String strExecuteForString = executeForString("PRAGMA journal_mode", null, null);
        if (strExecuteForString.equalsIgnoreCase(str)) {
            return;
        }
        try {
            if (executeForString("PRAGMA journal_mode=" + str, null, null).equalsIgnoreCase(str)) {
                return;
            }
        } catch (SQLiteDatabaseLockedException unused) {
        }
        Log.w(TAG, "Could not change the database journal mode of '" + this.mConfiguration.label + "' from '" + strExecuteForString + "' to '" + str + "' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
    }

    private void setJournalSizeLimit() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection || executeForLong("PRAGMA journal_size_limit", null, null) == 524288) {
            return;
        }
        executeForLong("PRAGMA journal_size_limit=524288", null, null);
    }

    private void setLocaleFromConfiguration() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        int i16 = sQLiteDatabaseConfiguration.openFlags | 16;
        sQLiteDatabaseConfiguration.openFlags = i16;
        if ((i16 & 16) != 0) {
            return;
        }
        String string = sQLiteDatabaseConfiguration.locale.toString();
        nativeRegisterLocalizedCollators(this.mConnectionPtr, string);
        if (this.mIsReadOnlyConnection) {
            return;
        }
        try {
            execute("CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)", null, null);
            String strExecuteForString = executeForString("SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1", null, null);
            if (strExecuteForString == null || !strExecuteForString.equals(string)) {
                execute("BEGIN", null, null);
                try {
                    execute("DELETE FROM android_metadata", null, null);
                    execute("INSERT INTO android_metadata (locale) VALUES(?)", new Object[]{string}, null);
                    execute("REINDEX LOCALIZED", null, null);
                    execute("COMMIT", null, null);
                } catch (Throwable th6) {
                    execute("ROLLBACK", null, null);
                    throw th6;
                }
            }
        } catch (RuntimeException e16) {
            throw new SQLiteException("Failed to change locale for db '" + this.mConfiguration.label + "' to '" + string + "'.", e16);
        }
    }

    private void setPageSize() {
        long j16;
        String str;
        int i16;
        if (this.mConfiguration.isInMemoryDb()) {
            return;
        }
        if (this.mPassword != null) {
            SQLiteCipherSpec sQLiteCipherSpec = this.mCipher;
            if (sQLiteCipherSpec == null || (i16 = sQLiteCipherSpec.pageSize) <= 0) {
                i16 = SQLiteGlobal.defaultPageSize;
            }
            j16 = i16;
            str = "PRAGMA cipher_page_size";
        } else {
            j16 = SQLiteGlobal.defaultPageSize;
            str = "PRAGMA page_size";
        }
        if (executeForLong(str, null, null) != j16) {
            execute(str + "=" + j16, null, null);
        }
    }

    private void setReadOnlyFromConfiguration() {
        if (this.mIsReadOnlyConnection) {
            execute("PRAGMA query_only = 1", null, null);
        }
    }

    private void setSyncModeFromConfiguration() {
        execute("PRAGMA synchronous=" + this.mConfiguration.synchronousMode, null, null);
    }

    private void setUpdateNotificationFromConfiguration() {
        long j16 = this.mConnectionPtr;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        nativeSetUpdateNotification(j16, sQLiteDatabaseConfiguration.updateNotificationEnabled, sQLiteDatabaseConfiguration.updateNotificationRowID);
    }

    private void setWalModeFromConfiguration() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection) {
            return;
        }
        setJournalMode((this.mConfiguration.openFlags & 536870912) != 0 ? "WAL" : SQLiteGlobal.defaultJournalMode);
    }

    private void throwIfStatementForbidden(PreparedStatement preparedStatement) {
        if (!this.mOnlyAllowReadOnlyOperations || preparedStatement.mReadOnly) {
            return;
        }
        Log.e(TAG, "Executing write operation in read-only connection.");
        Throwable th6 = this.mAcquiredStack;
        if (th6 != null) {
            for (StackTraceElement stackTraceElement : th6.getStackTrace()) {
                Log.e(TAG, "  at " + stackTraceElement.toString());
            }
        }
        throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
    }

    public static String trimSqlForDisplay(String str) {
        return TRIM_SQL_PATTERN.matcher(str).replaceAll(" ");
    }

    public PreparedStatement acquirePreparedStatement(String str) {
        boolean z16;
        PreparedStatement preparedStatementObtainPreparedStatement = this.mPreparedStatementCache.get(str);
        if (preparedStatementObtainPreparedStatement == null) {
            z16 = false;
        } else {
            if (!preparedStatementObtainPreparedStatement.mInUse) {
                preparedStatementObtainPreparedStatement.mInUse = true;
                return preparedStatementObtainPreparedStatement;
            }
            z16 = true;
        }
        long jNativePrepareStatement = nativePrepareStatement(this.mConnectionPtr, str);
        try {
            int iNativeGetParameterCount = nativeGetParameterCount(this.mConnectionPtr, jNativePrepareStatement);
            int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
            preparedStatementObtainPreparedStatement = obtainPreparedStatement(str, jNativePrepareStatement, iNativeGetParameterCount, sqlStatementType, nativeIsReadOnly(this.mConnectionPtr, jNativePrepareStatement));
            if (!z16 && isCacheable(sqlStatementType)) {
                this.mPreparedStatementCache.put(str, preparedStatementObtainPreparedStatement);
                preparedStatementObtainPreparedStatement.mInCache = true;
            }
            preparedStatementObtainPreparedStatement.mInUse = true;
            return preparedStatementObtainPreparedStatement;
        } catch (RuntimeException e16) {
            if (preparedStatementObtainPreparedStatement == null || !preparedStatementObtainPreparedStatement.mInCache) {
                nativeFinalizeStatement(this.mConnectionPtr, jNativePrepareStatement);
            }
            throw e16;
        }
    }

    public void close() {
        dispose(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0043 A[Catch: all -> 0x00c8, SQLiteException -> 0x00cd, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x00cd, blocks: (B:51:0x002e, B:52:0x003d, B:54:0x0043, B:60:0x0086, B:62:0x009d, B:63:0x00b1), top: B:75:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009d A[Catch: all -> 0x00c8, SQLiteException -> 0x00cd, TryCatch #1 {SQLiteException -> 0x00cd, blocks: (B:51:0x002e, B:52:0x003d, B:54:0x0043, B:60:0x0086, B:62:0x009d, B:63:0x00b1), top: B:75:0x002e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void collectDbStats(java.util.ArrayList<com.tencent.wcdb.database.SQLiteDebug.DbStats> r26) {
        /*
            r25 = this;
            r9 = r25
            r0 = r26
            java.lang.String r10 = "PRAGMA "
            long r1 = r9.mConnectionPtr
            int r2 = nativeGetDbLookaside(r1)
            r11 = 0
            r12 = 0
            java.lang.String r1 = "PRAGMA page_count;"
            long r3 = r9.executeForLong(r1, r11, r11)     // Catch: com.tencent.wcdb.database.SQLiteException -> L1c
            java.lang.String r1 = "PRAGMA page_size;"
            long r5 = r9.executeForLong(r1, r11, r11)     // Catch: com.tencent.wcdb.database.SQLiteException -> L1d
            goto L1e
        L1c:
            r3 = r12
        L1d:
            r5 = r12
        L1e:
            r1 = r25
            com.tencent.wcdb.database.SQLiteDebug$DbStats r1 = r1.getMainDbStatsUnsafe(r2, r3, r5)
            r0.add(r1)
            com.tencent.wcdb.CursorWindow r14 = new com.tencent.wcdb.CursorWindow
            java.lang.String r1 = "collectDbStats"
            r14.<init>(r1)
            java.lang.String r2 = "PRAGMA database_list;"
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r25
            r4 = r14
            r1.executeForCursorWindow(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r1 = 1
            r2 = r1
        L3d:
            int r3 = r14.getNumRows()     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            if (r2 >= r3) goto Lcd
            java.lang.String r3 = r14.getString(r2, r1)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r4 = 2
            java.lang.String r4 = r14.getString(r2, r4)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            r5.<init>()     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            r5.append(r10)     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            r5.append(r3)     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            java.lang.String r6 = ".page_count;"
            r5.append(r6)     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            java.lang.String r5 = r5.toString()     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            long r5 = r9.executeForLong(r5, r11, r11)     // Catch: com.tencent.wcdb.database.SQLiteException -> L81 java.lang.Throwable -> Lc8
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            r7.<init>()     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            r7.append(r10)     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            r7.append(r3)     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            java.lang.String r8 = ".page_size;"
            r7.append(r8)     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            java.lang.String r7 = r7.toString()     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            long r7 = r9.executeForLong(r7, r11, r11)     // Catch: com.tencent.wcdb.database.SQLiteException -> L82 java.lang.Throwable -> Lc8
            r17 = r5
            r19 = r7
            goto L86
        L81:
            r5 = r12
        L82:
            r17 = r5
            r19 = r12
        L86:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r5.<init>()     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            java.lang.String r6 = "  (attached) "
            r5.append(r6)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r5.append(r3)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            int r5 = r4.length()     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            if (r5 == 0) goto Lb1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r5.<init>()     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r5.append(r3)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            java.lang.String r3 = ": "
            r5.append(r3)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r5.append(r4)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
        Lb1:
            r16 = r3
            com.tencent.wcdb.database.SQLiteDebug$DbStats r3 = new com.tencent.wcdb.database.SQLiteDebug$DbStats     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r15 = r3
            r15.<init>(r16, r17, r19, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            r0.add(r3)     // Catch: java.lang.Throwable -> Lc8 com.tencent.wcdb.database.SQLiteException -> Lcd
            int r2 = r2 + 1
            goto L3d
        Lc8:
            r0 = move-exception
            r14.close()
            throw r0
        Lcd:
            r14.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wcdb.database.SQLiteConnection.collectDbStats(java.util.ArrayList):void");
    }

    public void collectDbStatsUnsafe(ArrayList<SQLiteDebug.DbStats> arrayList) {
        arrayList.add(getMainDbStatsUnsafe(0, 0L, 0L));
    }

    public String describeCurrentOperationUnsafe() {
        return this.mRecentOperations.describeCurrentOperation();
    }

    public void dump(Printer printer, boolean z16) {
        printer.println("Connection #" + this.mConnectionId + ":");
        if (z16) {
            printer.println("  connectionPtr: 0x" + Long.toHexString(this.mConnectionPtr));
        }
        printer.println("  isPrimaryConnection: " + this.mIsPrimaryConnection);
        printer.println("  onlyAllowReadOnlyOperations: " + this.mOnlyAllowReadOnlyOperations);
        if (this.mAcquiredThread != null) {
            printer.println("  acquiredThread: " + this.mAcquiredThread + " (tid: " + this.mAcquiredTid + ")");
        }
        this.mRecentOperations.dump(printer, z16);
        if (z16) {
            this.mPreparedStatementCache.dump(printer);
        }
    }

    public JSONObject dumpJSON(boolean z16) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(d4.COL_ID, this.mConnectionId).put("ptr", Long.toHexString(this.mConnectionPtr)).put("primary", this.mIsPrimaryConnection).put("readOnly", this.mOnlyAllowReadOnlyOperations);
        Thread thread = this.mAcquiredThread;
        JSONObject jSONObjectPutOpt = jSONObjectPut.putOpt("thread", thread != null ? thread.toString() : null);
        int i16 = this.mAcquiredTid;
        return jSONObjectPutOpt.putOpt("tid", i16 > 0 ? Integer.valueOf(i16) : null).put("operations", this.mRecentOperations.dumpJSON(z16));
    }

    public void endNativeHandle(Exception exc) {
        int i16 = this.mNativeHandleCount - 1;
        this.mNativeHandleCount = i16;
        if (i16 != 0 || this.mNativeOperation == null) {
            return;
        }
        nativeSQLiteHandle(this.mConnectionPtr, false);
        if (exc == null) {
            this.mRecentOperations.endOperationDeferLog(this.mNativeOperation.mCookie);
        } else {
            this.mRecentOperations.failOperation(this.mNativeOperation.mCookie, exc);
        }
        this.mNativeOperation = null;
    }

    public void ensureOpen() {
        if (this.mConnectionPtr != 0) {
            return;
        }
        boolean z16 = this.mOnlyAllowReadOnlyOperations;
        try {
            try {
                this.mOnlyAllowReadOnlyOperations = false;
                open();
            } catch (SQLiteException e16) {
                SQLiteDebug.collectLastIOTraceStats(this);
                dispose(false);
                throw e16;
            }
        } finally {
            this.mOnlyAllowReadOnlyOperations = z16;
        }
    }

    public void execute(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        Operation operationBeginOperation = this.mRecentOperations.beginOperation("execute", str, objArr);
        int i16 = operationBeginOperation.mCookie;
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        nativeExecute(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr());
                    } finally {
                        detachCancellationSignal(cancellationSignal);
                    }
                } finally {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                }
            } catch (RuntimeException e16) {
                this.mRecentOperations.failOperation(i16, e16);
                throw e16;
            }
        } finally {
            this.mRecentOperations.endOperation(i16);
        }
    }

    public int executeForChangedRowCount(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        Operation operationBeginOperation = this.mRecentOperations.beginOperation("executeForChangedRowCount", str, objArr);
        int i16 = operationBeginOperation.mCookie;
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        int iNativeExecuteForChangedRowCount = nativeExecuteForChangedRowCount(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr());
                        if (this.mRecentOperations.endOperationDeferLog(i16)) {
                            this.mRecentOperations.logOperation(i16, "changedRows=" + iNativeExecuteForChangedRowCount);
                        }
                        return iNativeExecuteForChangedRowCount;
                    } finally {
                        detachCancellationSignal(cancellationSignal);
                    }
                } finally {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                }
            } catch (RuntimeException e16) {
                this.mRecentOperations.failOperation(i16, e16);
                throw e16;
            }
        } catch (Throwable th6) {
            if (this.mRecentOperations.endOperationDeferLog(i16)) {
                this.mRecentOperations.logOperation(i16, "changedRows=0");
            }
            throw th6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.tencent.wcdb.database.SQLiteConnection$OperationLog] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.tencent.wcdb.database.SQLiteConnection$OperationLog] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    public int executeForCursorWindow(String str, Object[] objArr, CursorWindow cursorWindow, int i16, int i17, boolean z16, CancellationSignal cancellationSignal) {
        String str2;
        int i18;
        ?? r152;
        ?? r96;
        ?? r46;
        int i19;
        int i26;
        int i27;
        PreparedStatement preparedStatement;
        int i28;
        int numRows;
        String str3 = ", countedRows=";
        String str4 = ", filledRows=";
        String str5 = ", actualPos=";
        String str6 = "', startPos=";
        ?? r86 = "window='";
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        cursorWindow.acquireReference();
        try {
            ?? r56 = "executeForCursorWindow";
            Operation operationBeginOperation = this.mRecentOperations.beginOperation("executeForCursorWindow", str, objArr);
            int i29 = operationBeginOperation.mCookie;
            try {
                try {
                    PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                    operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                    try {
                        throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                        bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                        applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                        attachCancellationSignal(cancellationSignal);
                        try {
                            try {
                                preparedStatement = preparedStatementAcquirePreparedStatement;
                                i27 = i29;
                            } catch (Throwable th6) {
                                th = th6;
                                i28 = i29;
                                preparedStatement = preparedStatementAcquirePreparedStatement;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            preparedStatement = preparedStatementAcquirePreparedStatement;
                            i28 = i29;
                        }
                        try {
                            long jNativeExecuteForCursorWindow = nativeExecuteForCursorWindow(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr(), cursorWindow.mWindowPtr, i16, i17, z16);
                            i26 = (int) (jNativeExecuteForCursorWindow >> 32);
                            int i36 = (int) jNativeExecuteForCursorWindow;
                            try {
                                numRows = cursorWindow.getNumRows();
                            } catch (Throwable th8) {
                                th = th8;
                            }
                            try {
                                cursorWindow.setStartPosition(i26);
                                try {
                                    detachCancellationSignal(cancellationSignal);
                                    try {
                                        releasePreparedStatement(preparedStatement);
                                        if (this.mRecentOperations.endOperationDeferLog(i27)) {
                                            this.mRecentOperations.logOperation(i27, "window='" + cursorWindow + "', startPos=" + i16 + ", actualPos=" + i26 + ", filledRows=" + numRows + ", countedRows=" + i36);
                                        }
                                        return i36;
                                    } catch (RuntimeException e16) {
                                        e = e16;
                                        this.mRecentOperations.failOperation(i27, e);
                                        throw e;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        i18 = i16;
                                        str4 = "window='";
                                        str5 = ", countedRows=";
                                        str2 = "', startPos=";
                                        r96 = ", actualPos=";
                                        str6 = ", filledRows=";
                                        r46 = i36;
                                        i19 = numRows;
                                        r152 = i27;
                                        if (this.mRecentOperations.endOperationDeferLog(r152)) {
                                            this.mRecentOperations.logOperation(r152, str4 + cursorWindow + str2 + i18 + r96 + i26 + str6 + i19 + str5 + r46);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    try {
                                        releasePreparedStatement(preparedStatement);
                                        throw th;
                                    } catch (RuntimeException e17) {
                                        e = e17;
                                        this.mRecentOperations.failOperation(i27, e);
                                        throw e;
                                    }
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                i27 = i27;
                                try {
                                    detachCancellationSignal(cancellationSignal);
                                    throw th;
                                } catch (Throwable th12) {
                                    th = th12;
                                    releasePreparedStatement(preparedStatement);
                                    throw th;
                                }
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            i28 = i27;
                            i27 = i28;
                            detachCancellationSignal(cancellationSignal);
                            throw th;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        preparedStatement = preparedStatementAcquirePreparedStatement;
                        i27 = i29;
                    }
                } catch (RuntimeException e18) {
                    e = e18;
                    i27 = i29;
                } catch (Throwable th15) {
                    th = th15;
                    str2 = "', startPos=";
                    str6 = ", filledRows=";
                    str4 = "window='";
                    i18 = i16;
                    r152 = i29;
                    r96 = ", actualPos=";
                    str5 = ", countedRows=";
                    r46 = -1;
                    i19 = -1;
                    i26 = -1;
                }
            } catch (Throwable th16) {
                th = th16;
                i26 = -1;
                r46 = operationBeginOperation;
                i19 = r56;
                i18 = r86;
                r96 = i29;
                r152 = str3;
            }
        } finally {
            cursorWindow.releaseReference();
        }
    }

    public long executeForLastInsertedRowId(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        Operation operationBeginOperation = this.mRecentOperations.beginOperation("executeForLastInsertedRowId", str, objArr);
        int i16 = operationBeginOperation.mCookie;
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        return nativeExecuteForLastInsertedRowId(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr());
                    } finally {
                        detachCancellationSignal(cancellationSignal);
                    }
                } finally {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                }
            } catch (RuntimeException e16) {
                this.mRecentOperations.failOperation(i16, e16);
                throw e16;
            }
        } finally {
            this.mRecentOperations.endOperation(i16);
        }
    }

    public long executeForLong(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        Operation operationBeginOperation = this.mRecentOperations.beginOperation("executeForLong", str, objArr);
        int i16 = operationBeginOperation.mCookie;
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        return nativeExecuteForLong(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr());
                    } finally {
                        detachCancellationSignal(cancellationSignal);
                    }
                } finally {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                }
            } catch (RuntimeException e16) {
                this.mRecentOperations.failOperation(i16, e16);
                throw e16;
            }
        } finally {
            this.mRecentOperations.endOperation(i16);
        }
    }

    public String executeForString(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        Operation operationBeginOperation = this.mRecentOperations.beginOperation("executeForString", str, objArr);
        int i16 = operationBeginOperation.mCookie;
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        return nativeExecuteForString(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr());
                    } finally {
                        detachCancellationSignal(cancellationSignal);
                    }
                } finally {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                }
            } catch (RuntimeException e16) {
                this.mRecentOperations.failOperation(i16, e16);
                throw e16;
            }
        } finally {
            this.mRecentOperations.endOperation(i16);
        }
    }

    public void finalize() throws Throwable {
        try {
            SQLiteConnectionPool sQLiteConnectionPool = this.mPool;
            if (sQLiteConnectionPool != null && this.mConnectionPtr != 0) {
                sQLiteConnectionPool.onConnectionLeaked();
            }
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public int getConnectionId() {
        return this.mConnectionId;
    }

    public long getNativeHandle(String str) {
        if (this.mConnectionPtr == 0) {
            return 0L;
        }
        if (str != null && this.mNativeOperation == null) {
            Operation operationBeginOperation = this.mRecentOperations.beginOperation(str, null, null);
            this.mNativeOperation = operationBeginOperation;
            operationBeginOperation.mType = 99;
        }
        this.mNativeHandleCount++;
        return nativeSQLiteHandle(this.mConnectionPtr, true);
    }

    public boolean isPreparedStatementInCache(String str) {
        return this.mPreparedStatementCache.get(str) != null;
    }

    public boolean isPrimaryConnection() {
        return this.mIsPrimaryConnection;
    }

    @Override // com.tencent.wcdb.support.CancellationSignal.OnCancelListener
    public void onCancel() {
        nativeCancel(this.mConnectionPtr);
    }

    public void prepare(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        Operation operationBeginOperation = this.mRecentOperations.beginOperation("prepare", str, null);
        int i16 = operationBeginOperation.mCookie;
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                operationBeginOperation.mType = preparedStatementAcquirePreparedStatement.mType;
                if (sQLiteStatementInfo != null) {
                    try {
                        sQLiteStatementInfo.numParameters = preparedStatementAcquirePreparedStatement.mNumParameters;
                        sQLiteStatementInfo.readOnly = preparedStatementAcquirePreparedStatement.mReadOnly;
                        int iNativeGetColumnCount = nativeGetColumnCount(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr());
                        if (iNativeGetColumnCount == 0) {
                            sQLiteStatementInfo.columnNames = EMPTY_STRING_ARRAY;
                        } else {
                            sQLiteStatementInfo.columnNames = new String[iNativeGetColumnCount];
                            for (int i17 = 0; i17 < iNativeGetColumnCount; i17++) {
                                sQLiteStatementInfo.columnNames[i17] = nativeGetColumnName(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.getPtr(), i17);
                            }
                        }
                    } finally {
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    }
                }
            } catch (RuntimeException e16) {
                this.mRecentOperations.failOperation(i16, e16);
                throw e16;
            }
        } finally {
            this.mRecentOperations.endOperation(i16);
        }
    }

    public void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.mOnlyAllowReadOnlyOperations = false;
        long j16 = WCDBInitializationProbe.apiEnv;
        long jNativeSQLiteHandle = nativeSQLiteHandle(this.mConnectionPtr, true);
        try {
            Iterator<SQLiteExtension> it = sQLiteDatabaseConfiguration.extensions.iterator();
            while (it.hasNext()) {
                SQLiteExtension next = it.next();
                if (!this.mConfiguration.extensions.contains(next)) {
                    next.initialize(jNativeSQLiteHandle, j16);
                }
            }
            nativeSQLiteHandle(this.mConnectionPtr, false);
            int i16 = sQLiteDatabaseConfiguration.openFlags;
            SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.mConfiguration;
            boolean z16 = ((i16 ^ sQLiteDatabaseConfiguration2.openFlags) & 536870912) != 0;
            boolean z17 = sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled != sQLiteDatabaseConfiguration2.foreignKeyConstraintsEnabled;
            boolean z18 = !sQLiteDatabaseConfiguration.locale.equals(sQLiteDatabaseConfiguration2.locale);
            boolean z19 = sQLiteDatabaseConfiguration.customWALHookEnabled;
            SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration3 = this.mConfiguration;
            boolean z26 = z19 != sQLiteDatabaseConfiguration3.customWALHookEnabled;
            boolean z27 = sQLiteDatabaseConfiguration.synchronousMode != sQLiteDatabaseConfiguration3.synchronousMode;
            boolean z28 = (sQLiteDatabaseConfiguration.updateNotificationEnabled == sQLiteDatabaseConfiguration3.updateNotificationEnabled && sQLiteDatabaseConfiguration.updateNotificationRowID == sQLiteDatabaseConfiguration3.updateNotificationRowID) ? false : true;
            sQLiteDatabaseConfiguration3.updateParametersFrom(sQLiteDatabaseConfiguration);
            this.mPreparedStatementCache.resize(sQLiteDatabaseConfiguration.maxSqlCacheSize);
            if (z17) {
                setForeignKeyModeFromConfiguration();
            }
            if (z16) {
                setWalModeFromConfiguration();
            }
            if (z27) {
                setSyncModeFromConfiguration();
            }
            if (z26) {
                setCheckpointStrategy();
            }
            if (z18) {
                setLocaleFromConfiguration();
            }
            if (z28) {
                setUpdateNotificationFromConfiguration();
            }
        } catch (Throwable th6) {
            nativeSQLiteHandle(this.mConnectionPtr, false);
            throw th6;
        }
    }

    public void releasePreparedStatement(PreparedStatement preparedStatement) {
        preparedStatement.mInUse = false;
        if (!preparedStatement.mInCache) {
            finalizePreparedStatement(preparedStatement);
            return;
        }
        try {
            resetStatement(preparedStatement, true);
        } catch (SQLiteException unused) {
            this.mPreparedStatementCache.remove(preparedStatement.mSql);
        }
    }

    public void setAcquisitionState(boolean z16, boolean z17) {
        if (!z16) {
            this.mAcquiredThread = null;
            this.mAcquiredTid = 0;
            this.mAcquiredStack = null;
            this.mAcquiredTimestamp = 0L;
            return;
        }
        this.mAcquiredThread = Thread.currentThread();
        this.mAcquiredTid = Process.myTid();
        if (z17) {
            this.mAcquiredStack = new Throwable();
            this.mAcquiredTimestamp = System.currentTimeMillis();
        } else {
            this.mAcquiredStack = null;
            this.mAcquiredTimestamp = 0L;
        }
    }

    public void setOnlyAllowReadOnlyOperations(boolean z16) {
        this.mOnlyAllowReadOnlyOperations = z16;
    }

    public String toString() {
        return "SQLiteConnection: " + this.mConfiguration.path + " (" + this.mConnectionId + ")";
    }

    public SQLiteTrace.TraceInfo<String> traceCurrentOperationUnsafe() {
        return this.mRecentOperations.traceCurrentOperation();
    }

    public SQLiteTrace.TraceInfo<StackTraceElement[]> tracePersistAcquisitionUnsafe() {
        Throwable th6 = this.mAcquiredStack;
        if (th6 == null) {
            return null;
        }
        return new SQLiteTrace.TraceInfo<>(th6.getStackTrace(), this.mAcquiredTimestamp, this.mAcquiredTid);
    }

    public Pair<Integer, Integer> walCheckpoint(String str) {
        if (str == null || str.isEmpty()) {
            str = FlattProperty.PROC_MM;
        }
        long jNativeWalCheckpoint = nativeWalCheckpoint(this.mConnectionPtr, str);
        return new Pair<>(Integer.valueOf((int) (jNativeWalCheckpoint >> 32)), Integer.valueOf((int) (jNativeWalCheckpoint & KeyboardMap.kValueMask)));
    }

    public final class OperationLog {
        private static final int COOKIE_GENERATION_SHIFT = 8;
        private static final int COOKIE_INDEX_MASK = 255;
        private static final int MAX_RECENT_OPERATIONS = 20;
        private int mGeneration;
        private int mIndex;
        private final Operation[] mOperations;

        private OperationLog() {
            this.mOperations = new Operation[20];
        }

        private boolean endOperationDeferLogLocked(Operation operation) {
            if (operation == null) {
                return false;
            }
            operation.mEndTime = System.currentTimeMillis();
            operation.mFinished = true;
            Exception exc = operation.mException;
            if (exc == null || exc.getMessage() == null) {
                return SQLiteDebug.shouldLogSlowQuery(operation.mEndTime - operation.mStartTime);
            }
            return true;
        }

        private Operation getOperationLocked(int i16) {
            Operation operation = this.mOperations[i16 & 255];
            if (operation.mCookie == i16) {
                return operation;
            }
            return null;
        }

        private void logOperationLocked(Operation operation, String str) {
            StringBuilder sb6 = new StringBuilder();
            operation.describe(sb6, false);
            if (str != null) {
                sb6.append(", ");
                sb6.append(str);
            }
            Log.i(SQLiteConnection.TAG, sb6.toString());
        }

        private int newOperationCookieLocked(int i16) {
            int i17 = this.mGeneration;
            this.mGeneration = i17 + 1;
            return i16 | (i17 << 8);
        }

        public Operation beginOperation(String str, String str2, Object[] objArr) {
            Operation operation;
            synchronized (this.mOperations) {
                int i16 = (this.mIndex + 1) % 20;
                operation = this.mOperations[i16];
                if (operation == null) {
                    operation = new Operation();
                    this.mOperations[i16] = operation;
                } else {
                    operation.mFinished = false;
                    operation.mException = null;
                    ArrayList<Object> arrayList = operation.mBindArgs;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                }
                operation.mStartTime = System.currentTimeMillis();
                operation.mKind = str;
                operation.mSql = str2;
                if (objArr != null) {
                    ArrayList<Object> arrayList2 = operation.mBindArgs;
                    if (arrayList2 == null) {
                        operation.mBindArgs = new ArrayList<>();
                    } else {
                        arrayList2.clear();
                    }
                    for (Object obj : objArr) {
                        if (obj == null || !(obj instanceof byte[])) {
                            operation.mBindArgs.add(obj);
                        } else {
                            operation.mBindArgs.add(SQLiteConnection.EMPTY_BYTE_ARRAY);
                        }
                    }
                }
                operation.mCookie = newOperationCookieLocked(i16);
                operation.mTid = SQLiteConnection.this.mAcquiredTid;
                this.mIndex = i16;
            }
            return operation;
        }

        public String describeCurrentOperation() {
            synchronized (this.mOperations) {
                Operation operation = this.mOperations[this.mIndex];
                if (operation == null || operation.mFinished) {
                    return null;
                }
                StringBuilder sb6 = new StringBuilder();
                operation.describe(sb6, false);
                return sb6.toString();
            }
        }

        public void dump(Printer printer, boolean z16) {
            synchronized (this.mOperations) {
                printer.println("  Most recently executed operations:");
                int i16 = this.mIndex;
                Operation operation = this.mOperations[i16];
                if (operation != null) {
                    int i17 = 0;
                    do {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("    ");
                        sb6.append(i17);
                        sb6.append(": [");
                        sb6.append(operation.getFormattedStartTime());
                        sb6.append("] ");
                        operation.describe(sb6, z16);
                        printer.println(sb6.toString());
                        i16 = i16 > 0 ? i16 - 1 : 19;
                        i17++;
                        operation = this.mOperations[i16];
                        if (operation == null) {
                            break;
                        }
                    } while (i17 < 20);
                } else {
                    printer.println("    <none>");
                }
            }
        }

        public JSONArray dumpJSON(boolean z16) {
            JSONArray jSONArray = new JSONArray();
            synchronized (this.mOperations) {
                int i16 = this.mIndex;
                int i17 = 0;
                while (true) {
                    Operation operation = this.mOperations[i16];
                    if (operation == null) {
                        break;
                    }
                    int i18 = i17 + 1;
                    if (i17 >= 20) {
                        break;
                    }
                    jSONArray.put(operation.dumpJSON(z16));
                    i16 = i16 > 0 ? i16 - 1 : 19;
                    i17 = i18;
                }
            }
            return jSONArray;
        }

        public void endOperation(int i16) {
            String str;
            String str2;
            int i17;
            long j16;
            synchronized (this.mOperations) {
                Operation operationLocked = getOperationLocked(i16);
                if (endOperationDeferLogLocked(operationLocked)) {
                    logOperationLocked(operationLocked, null);
                }
                str = operationLocked.mSql;
                str2 = operationLocked.mKind;
                i17 = operationLocked.mType;
                j16 = operationLocked.mEndTime - operationLocked.mStartTime;
            }
            if ("prepare".equals(str2) || SQLiteConnection.this.mAcquiredThread == null) {
                return;
            }
            SQLiteConnection.this.mPool.traceExecute(str, i17, j16);
        }

        public boolean endOperationDeferLog(int i16) {
            synchronized (this.mOperations) {
                Operation operationLocked = getOperationLocked(i16);
                if (operationLocked == null) {
                    return false;
                }
                boolean zEndOperationDeferLogLocked = endOperationDeferLogLocked(operationLocked);
                String str = operationLocked.mSql;
                String str2 = operationLocked.mKind;
                int i17 = operationLocked.mType;
                long j16 = operationLocked.mEndTime - operationLocked.mStartTime;
                if (!"prepare".equals(str2) && SQLiteConnection.this.mAcquiredThread != null) {
                    SQLiteConnection.this.mPool.traceExecute(str, i17, j16);
                }
                return zEndOperationDeferLogLocked;
            }
        }

        public void failOperation(int i16, Exception exc) {
            synchronized (this.mOperations) {
                Operation operationLocked = getOperationLocked(i16);
                if (operationLocked != null) {
                    operationLocked.mException = exc;
                }
            }
        }

        public void logOperation(int i16, String str) {
            synchronized (this.mOperations) {
                Operation operationLocked = getOperationLocked(i16);
                if (operationLocked != null) {
                    logOperationLocked(operationLocked, str);
                }
            }
        }

        public SQLiteTrace.TraceInfo<String> traceCurrentOperation() {
            synchronized (this.mOperations) {
                Operation operation = this.mOperations[this.mIndex];
                if (operation == null || operation.mFinished) {
                    return null;
                }
                return new SQLiteTrace.TraceInfo<>(operation.mSql, operation.mStartTime, operation.mTid);
            }
        }

        public /* synthetic */ OperationLog(SQLiteConnection sQLiteConnection, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private void open() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        long jNativeOpen = nativeOpen(sQLiteDatabaseConfiguration.path, sQLiteDatabaseConfiguration.openFlags, sQLiteDatabaseConfiguration.vfsName);
        this.mConnectionPtr = jNativeOpen;
        byte[] bArr = this.mPassword;
        if (bArr != null && bArr.length == 0) {
            this.mPassword = null;
        }
        byte[] bArr2 = this.mPassword;
        if (bArr2 != null) {
            nativeSetKey(jNativeOpen, bArr2);
            setCipherSpec();
        }
        setPageSize();
        setReadOnlyFromConfiguration();
        setForeignKeyModeFromConfiguration();
        setWalModeFromConfiguration();
        setSyncModeFromConfiguration();
        setJournalSizeLimit();
        setCheckpointStrategy();
        setLocaleFromConfiguration();
        long j16 = WCDBInitializationProbe.apiEnv;
        long jNativeSQLiteHandle = nativeSQLiteHandle(this.mConnectionPtr, true);
        try {
            Iterator<SQLiteExtension> it = this.mConfiguration.extensions.iterator();
            while (it.hasNext()) {
                it.next().initialize(jNativeSQLiteHandle, j16);
            }
            nativeSQLiteHandle(this.mConnectionPtr, false);
            setUpdateNotificationFromConfiguration();
        } catch (Throwable th6) {
            nativeSQLiteHandle(this.mConnectionPtr, false);
            throw th6;
        }
    }
}
