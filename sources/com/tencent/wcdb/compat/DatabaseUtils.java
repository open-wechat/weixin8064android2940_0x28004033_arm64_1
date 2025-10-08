package com.tencent.wcdb.compat;

import android.os.CancellationSignal;
import com.tencent.wcdb.core.Handle;

/* loaded from: classes10.dex */
public final class DatabaseUtils {

    /* renamed from: com.tencent.wcdb.compat.DatabaseUtils$1 */
    public class AnonymousClass1 implements CancellationSignal.OnCancelListener {
        public AnonymousClass1() {
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            cancellationSignal.cancel();
        }
    }

    private DatabaseUtils() {
    }

    public static void bindCancellationSignal(Handle handle, CancellationSignal cancellationSignal) {
        if (cancellationSignal == null) {
            return;
        }
        Handle.CancellationSignal cancellationSignal2 = new Handle.CancellationSignal();
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.tencent.wcdb.compat.DatabaseUtils.1
            public AnonymousClass1() {
            }

            @Override // android.os.CancellationSignal.OnCancelListener
            public void onCancel() {
                cancellationSignal.cancel();
            }
        });
        if (cancellationSignal.isCanceled()) {
            cancellationSignal2.cancel();
        }
        handle.attachCancellationSignal(cancellationSignal2);
    }

    public static long longForQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(str);
        try {
            sQLiteStatementCompileStatement.bindAllArgs(objArr);
            long jSimpleQueryForLong = sQLiteStatementCompileStatement.simpleQueryForLong();
            sQLiteStatementCompileStatement.close();
            return jSimpleQueryForLong;
        } catch (Throwable th6) {
            if (sQLiteStatementCompileStatement != null) {
                try {
                    sQLiteStatementCompileStatement.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static String stringForQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(str);
        try {
            sQLiteStatementCompileStatement.bindAllArgs(objArr);
            String strSimpleQueryForString = sQLiteStatementCompileStatement.simpleQueryForString();
            sQLiteStatementCompileStatement.close();
            return strSimpleQueryForString;
        } catch (Throwable th6) {
            if (sQLiteStatementCompileStatement != null) {
                try {
                    sQLiteStatementCompileStatement.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }
}
