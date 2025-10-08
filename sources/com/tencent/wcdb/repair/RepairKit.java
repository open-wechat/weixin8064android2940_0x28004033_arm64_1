package com.tencent.wcdb.repair;

import android.database.Cursor;
import com.tencent.wcdb.AbstractCursor;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.IOException;

/* loaded from: classes10.dex */
public class RepairKit implements CancellationSignal.OnCancelListener {
    public static final int FLAG_ALL_TABLES = 2;
    public static final int FLAG_CHECK_TABLE_COLUMNS = 4;
    public static final int FLAG_NO_CREATE_TABLES = 1;
    private static final int INTEGRITY_DATA = 2;
    private static final int INTEGRITY_HEADER = 1;
    private static final int INTEGRITY_KDF_SALT = 4;
    public static final int RESULT_CANCELED = 1;
    public static final int RESULT_FAILED = -1;
    public static final int RESULT_IGNORE = 2;
    public static final int RESULT_OK = 0;
    private static final String TAG = "WCDB.RepairKit";
    private Callback mCallback;
    private RepairCursor mCurrentCursor;
    private int mIntegrityFlags;
    private LeafInfo mLeafInfo;
    private MasterInfo mMasterInfo;
    private long mNativePtr;

    public interface Callback {
        int onProgress(String str, int i16, Cursor cursor);
    }

    public static class LeafInfo {
        long mLeafPtr;

        private LeafInfo(long j16) {
            this.mLeafPtr = j16;
        }

        public static LeafInfo load(String str) {
            long jNativeLoadLeaf = RepairKit.nativeLoadLeaf(str);
            if (jNativeLoadLeaf != 0) {
                return new LeafInfo(jNativeLoadLeaf);
            }
            throw new IOException("Cannot load leaf info.");
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static com.tencent.wcdb.repair.RepairKit.LeafInfo scan(com.tencent.wcdb.database.SQLiteDatabase r8, java.lang.String[] r9, com.tencent.wcdb.support.CancellationSignal r10) {
            /*
                r0 = 1
                long[] r1 = new long[r0]
                if (r10 == 0) goto Ld
                com.tencent.wcdb.repair.RepairKit$LeafInfo$1 r2 = new com.tencent.wcdb.repair.RepairKit$LeafInfo$1
                r2.<init>()
                r10.setOnCancelListener(r2)
            Ld:
                r2 = 0
                if (r9 == 0) goto L14
                int r3 = r9.length
                if (r3 != 0) goto L14
                r9 = r2
            L14:
                java.lang.String r3 = "scanLeaf"
                r4 = 0
                long r3 = r8.acquireNativeConnectionHandle(r3, r0, r4)
                if (r10 == 0) goto L26
                r10.throwIfCanceled()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
                goto L26
            L21:
                r9 = move-exception
                r0 = r2
                goto L4e
            L24:
                r9 = move-exception
                goto L49
            L26:
                if (r10 != 0) goto L29
                r1 = r2
            L29:
                long r0 = com.tencent.wcdb.repair.RepairKit.access$700(r3, r9, r1)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
                r5 = 0
                int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r9 == 0) goto L41
                com.tencent.wcdb.repair.RepairKit$LeafInfo r9 = new com.tencent.wcdb.repair.RepairKit$LeafInfo     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
                r9.<init>(r0)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
                if (r10 == 0) goto L3d
                r10.setOnCancelListener(r2)
            L3d:
                r8.releaseNativeConnection(r3, r2)
                return r9
            L41:
                com.tencent.wcdb.database.SQLiteException r9 = new com.tencent.wcdb.database.SQLiteException     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
                java.lang.String r0 = "Cannot scan leaf info."
                r9.<init>(r0)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
                throw r9     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L24
            L49:
                throw r9     // Catch: java.lang.Throwable -> L4a
            L4a:
                r0 = move-exception
                r7 = r0
                r0 = r9
                r9 = r7
            L4e:
                if (r10 == 0) goto L53
                r10.setOnCancelListener(r2)
            L53:
                r8.releaseNativeConnection(r3, r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.wcdb.repair.RepairKit.LeafInfo.scan(com.tencent.wcdb.database.SQLiteDatabase, java.lang.String[], com.tencent.wcdb.support.CancellationSignal):com.tencent.wcdb.repair.RepairKit$LeafInfo");
        }

        public void finalize() throws Throwable {
            release();
            super.finalize();
        }

        public void release() {
            long j16 = this.mLeafPtr;
            if (j16 == 0) {
                return;
            }
            RepairKit.nativeFreeLeaf(j16);
            this.mLeafPtr = 0L;
        }

        public void save(String str) {
            long j16 = this.mLeafPtr;
            if (j16 != 0 && !RepairKit.nativeSaveLeaf(j16, str)) {
                throw new IOException("Cannot save leaf info.");
            }
        }
    }

    public static class MasterInfo {
        byte[] mKDFSalt;
        long mMasterPtr;

        private MasterInfo(long j16, byte[] bArr) {
            this.mMasterPtr = j16;
            this.mKDFSalt = bArr;
        }

        public static MasterInfo load(String str, byte[] bArr, String[] strArr) {
            if (str == null) {
                return make(strArr);
            }
            byte[] bArr2 = new byte[16];
            long jNativeLoadMaster = RepairKit.nativeLoadMaster(str, bArr, strArr, bArr2);
            if (jNativeLoadMaster != 0) {
                return new MasterInfo(jNativeLoadMaster, bArr2);
            }
            throw new SQLiteException("Cannot create MasterInfo.");
        }

        public static MasterInfo make(String[] strArr) {
            long jNativeMakeMaster = RepairKit.nativeMakeMaster(strArr);
            if (jNativeMakeMaster != 0) {
                return new MasterInfo(jNativeMakeMaster, null);
            }
            throw new SQLiteException("Cannot create MasterInfo.");
        }

        public static boolean save(SQLiteDatabase sQLiteDatabase, String str, byte[] bArr) {
            long jAcquireNativeConnectionHandle = sQLiteDatabase.acquireNativeConnectionHandle("backupMaster", true, false);
            boolean zNativeSaveMaster = RepairKit.nativeSaveMaster(jAcquireNativeConnectionHandle, str, bArr);
            sQLiteDatabase.releaseNativeConnection(jAcquireNativeConnectionHandle, null);
            return zNativeSaveMaster;
        }

        public void finalize() throws Throwable {
            release();
            super.finalize();
        }

        public void release() {
            long j16 = this.mMasterPtr;
            if (j16 == 0) {
                return;
            }
            RepairKit.nativeFreeMaster(j16);
            this.mMasterPtr = 0L;
        }
    }

    public static class RepairCursor extends AbstractCursor {
        long mPtr;

        private RepairCursor() {
        }

        private static native byte[] nativeGetBlob(long j16, int i16);

        private static native int nativeGetColumnCount(long j16);

        private static native double nativeGetDouble(long j16, int i16);

        private static native long nativeGetLong(long j16, int i16);

        private static native String nativeGetString(long j16, int i16);

        private static native int nativeGetType(long j16, int i16);

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public byte[] getBlob(int i16) {
            return nativeGetBlob(this.mPtr, i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public int getColumnCount() {
            return nativeGetColumnCount(this.mPtr);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public String[] getColumnNames() {
            throw new UnsupportedOperationException();
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public int getCount() {
            throw new UnsupportedOperationException();
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public double getDouble(int i16) {
            return nativeGetDouble(this.mPtr, i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public float getFloat(int i16) {
            return (float) getDouble(i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public int getInt(int i16) {
            return (int) getLong(i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public long getLong(int i16) {
            return nativeGetLong(this.mPtr, i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public short getShort(int i16) {
            return (short) getLong(i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public String getString(int i16) {
            return nativeGetString(this.mPtr, i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public int getType(int i16) {
            return nativeGetType(this.mPtr, i16);
        }

        @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
        public boolean isNull(int i16) {
            return getType(i16) == 0;
        }
    }

    public static class Statistics {
        public final int damagedPages;
        public final int parsedPages;
        public final int totalPages;
        public final int validPages;

        public Statistics(int[] iArr) {
            this.totalPages = iArr[0];
            this.validPages = iArr[1];
            this.parsedPages = iArr[2];
            this.damagedPages = iArr[3];
        }
    }

    public RepairKit(String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, MasterInfo masterInfo) {
        this(str, bArr, sQLiteCipherSpec, masterInfo, null);
    }

    public static String lastError() {
        return nativeLastError();
    }

    private static native void nativeCancel(long j16);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeCancelScanLeaf(long j16);

    private static native void nativeFini(long j16);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFreeLeaf(long j16);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFreeMaster(long j16);

    private static native int[] nativeGetStatistics(long j16);

    private static native long nativeInit(String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, byte[] bArr2);

    private static native int nativeIntegrityFlags(long j16);

    private static native String nativeLastError();

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeLoadLeaf(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeLoadMaster(String str, byte[] bArr, String[] strArr, byte[] bArr2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeMakeMaster(String[] strArr);

    private native int nativeOutput(long j16, long j17, long j18, long j19, int i16);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeSaveLeaf(long j16, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeSaveMaster(long j16, String str, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeScanLeaf(long j16, String[] strArr, long[] jArr);

    private int onProgress(String str, int i16, long j16) {
        if (this.mCallback == null) {
            return 0;
        }
        if (this.mCurrentCursor == null) {
            this.mCurrentCursor = new RepairCursor();
        }
        RepairCursor repairCursor = this.mCurrentCursor;
        repairCursor.mPtr = j16;
        return this.mCallback.onProgress(str, i16, repairCursor);
    }

    public void finalize() throws Throwable {
        release();
        super.finalize();
    }

    public Callback getCallback() {
        return this.mCallback;
    }

    public Statistics getStatistics() {
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            return new Statistics(nativeGetStatistics(j16));
        }
        throw new IllegalArgumentException();
    }

    public boolean isDataCorrupted() {
        return (this.mIntegrityFlags & 2) == 0;
    }

    public boolean isHeaderCorrupted() {
        return (this.mIntegrityFlags & 1) == 0;
    }

    public boolean isSaltCorrupted() {
        return (this.mIntegrityFlags & 4) == 0;
    }

    @Override // com.tencent.wcdb.support.CancellationSignal.OnCancelListener
    public void onCancel() {
        long j16 = this.mNativePtr;
        if (j16 == 0) {
            return;
        }
        nativeCancel(j16);
    }

    public int output(SQLiteDatabase sQLiteDatabase, int i16) {
        if (this.mNativePtr == 0) {
            throw new IllegalArgumentException();
        }
        MasterInfo masterInfo = this.mMasterInfo;
        long j16 = masterInfo == null ? 0L : masterInfo.mMasterPtr;
        LeafInfo leafInfo = this.mLeafInfo;
        long j17 = leafInfo == null ? 0L : leafInfo.mLeafPtr;
        long jAcquireNativeConnectionHandle = sQLiteDatabase.acquireNativeConnectionHandle("repair", false, false);
        int iNativeOutput = nativeOutput(this.mNativePtr, jAcquireNativeConnectionHandle, j16, j17, i16);
        sQLiteDatabase.releaseNativeConnection(jAcquireNativeConnectionHandle, null);
        this.mCurrentCursor = null;
        this.mIntegrityFlags = nativeIntegrityFlags(this.mNativePtr);
        return iNativeOutput;
    }

    public void release() {
        LeafInfo leafInfo = this.mLeafInfo;
        if (leafInfo != null) {
            leafInfo.release();
            this.mLeafInfo = null;
        }
        MasterInfo masterInfo = this.mMasterInfo;
        if (masterInfo != null) {
            masterInfo.release();
            this.mMasterInfo = null;
        }
        long j16 = this.mNativePtr;
        if (j16 != 0) {
            nativeFini(j16);
            this.mNativePtr = 0L;
        }
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    public RepairKit(String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, MasterInfo masterInfo, LeafInfo leafInfo) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        long jNativeInit = nativeInit(str, bArr, sQLiteCipherSpec, masterInfo == null ? null : masterInfo.mKDFSalt);
        this.mNativePtr = jNativeInit;
        if (jNativeInit == 0) {
            throw new SQLiteException("Failed initialize RepairKit.");
        }
        this.mIntegrityFlags = nativeIntegrityFlags(jNativeInit);
        this.mMasterInfo = masterInfo;
        this.mLeafInfo = leafInfo;
    }

    public int output(SQLiteDatabase sQLiteDatabase, int i16, CancellationSignal cancellationSignal) {
        if (cancellationSignal.isCanceled()) {
            return 1;
        }
        cancellationSignal.setOnCancelListener(this);
        int iOutput = output(sQLiteDatabase, i16);
        cancellationSignal.setOnCancelListener(null);
        return iOutput;
    }
}
