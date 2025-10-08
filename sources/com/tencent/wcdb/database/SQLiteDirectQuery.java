package com.tencent.wcdb.database;

import com.tencent.wcdb.database.SQLiteConnection;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.Log;

/* loaded from: classes10.dex */
public class SQLiteDirectQuery extends SQLiteProgram {
    private static final int[] SQLITE_TYPE_MAPPING = {3, 1, 2, 3, 4, 0};
    private static final String TAG = "WCDB.SQLiteDirectQuery";
    private final CancellationSignal mCancellationSignal;

    public SQLiteDirectQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, objArr, cancellationSignal);
        this.mCancellationSignal = cancellationSignal;
    }

    private static native byte[] nativeGetBlob(long j16, int i16);

    private static native double nativeGetDouble(long j16, int i16);

    private static native long nativeGetLong(long j16, int i16);

    private static native String nativeGetString(long j16, int i16);

    private static native int nativeGetType(long j16, int i16);

    private static native int nativeStep(long j16, int i16);

    public byte[] getBlob(int i16) {
        return nativeGetBlob(this.mPreparedStatement.getPtr(), i16);
    }

    public double getDouble(int i16) {
        return nativeGetDouble(this.mPreparedStatement.getPtr(), i16);
    }

    public long getLong(int i16) {
        return nativeGetLong(this.mPreparedStatement.getPtr(), i16);
    }

    public String getString(int i16) {
        return nativeGetString(this.mPreparedStatement.getPtr(), i16);
    }

    public int getType(int i16) {
        return SQLITE_TYPE_MAPPING[nativeGetType(this.mPreparedStatement.getPtr(), i16)];
    }

    @Override // com.tencent.wcdb.database.SQLiteProgram, com.tencent.wcdb.database.SQLiteClosable
    public void onAllReferencesReleased() {
        synchronized (this) {
            SQLiteConnection.PreparedStatement preparedStatement = this.mPreparedStatement;
            if (preparedStatement != null) {
                preparedStatement.detachCancellationSignal(this.mCancellationSignal);
                this.mPreparedStatement.endOperation(null);
            }
        }
        super.onAllReferencesReleased();
    }

    public synchronized void reset(boolean z16) {
        SQLiteConnection.PreparedStatement preparedStatement = this.mPreparedStatement;
        if (preparedStatement != null) {
            preparedStatement.reset(false);
            if (z16) {
                this.mPreparedStatement.detachCancellationSignal(this.mCancellationSignal);
                this.mPreparedStatement.endOperation(null);
                releasePreparedStatement();
            }
        }
    }

    public int step(int i16) {
        try {
            if (acquirePreparedStatement(true)) {
                this.mPreparedStatement.beginOperation("directQuery", getBindArgs());
                this.mPreparedStatement.attachCancellationSignal(this.mCancellationSignal);
            }
            return nativeStep(this.mPreparedStatement.getPtr(), i16);
        } catch (RuntimeException e16) {
            if (e16 instanceof SQLiteException) {
                Log.e(TAG, "Got exception on stepping: " + e16.getMessage() + ", SQL: " + getSql());
                checkCorruption((SQLiteException) e16);
            }
            SQLiteConnection.PreparedStatement preparedStatement = this.mPreparedStatement;
            if (preparedStatement != null) {
                preparedStatement.detachCancellationSignal(this.mCancellationSignal);
                this.mPreparedStatement.failOperation(e16);
            }
            releasePreparedStatement();
            throw e16;
        }
    }
}
