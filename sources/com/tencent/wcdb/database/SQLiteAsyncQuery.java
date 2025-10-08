package com.tencent.wcdb.database;

import com.tencent.wcdb.database.SQLiteConnection;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.Log;

/* loaded from: classes10.dex */
public class SQLiteAsyncQuery extends SQLiteProgram {
    private static final String TAG = "WCDB.SQLiteAsyncQuery";
    private final int mResultColumns;

    public SQLiteAsyncQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, objArr, cancellationSignal);
        this.mResultColumns = getColumnNames().length;
    }

    private static native int nativeCount(long j16);

    private static native int nativeFillRows(long j16, long j17, int i16, int i17);

    public void acquire() {
        if (this.mPreparedStatement == null) {
            acquirePreparedStatement(true);
            this.mPreparedStatement.bindArguments(getBindArgs());
        }
    }

    public int fillRows(ChunkedCursorWindow chunkedCursorWindow, int i16, int i17) {
        acquire();
        int numColumns = chunkedCursorWindow.getNumColumns();
        int i18 = this.mResultColumns;
        if (numColumns != i18) {
            chunkedCursorWindow.setNumColumns(i18);
        }
        try {
            return nativeFillRows(this.mPreparedStatement.getPtr(), chunkedCursorWindow.mWindowPtr, i16, i17);
        } catch (SQLiteException e16) {
            Log.e(TAG, "Got exception on fillRows: " + e16.getMessage() + ", SQL: " + getSql());
            checkCorruption(e16);
            throw e16;
        }
    }

    public int getCount() {
        acquire();
        try {
            return nativeCount(this.mPreparedStatement.getPtr());
        } catch (SQLiteException e16) {
            Log.e(TAG, "Got exception on getCount: " + e16.getMessage() + ", SQL: " + getSql());
            checkCorruption(e16);
            throw e16;
        }
    }

    public void release() {
        releasePreparedStatement();
    }

    public void reset() {
        SQLiteConnection.PreparedStatement preparedStatement = this.mPreparedStatement;
        if (preparedStatement != null) {
            preparedStatement.reset(false);
        }
    }
}
