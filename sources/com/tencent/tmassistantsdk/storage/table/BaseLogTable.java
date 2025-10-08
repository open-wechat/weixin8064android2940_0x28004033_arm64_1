package com.tencent.tmassistantsdk.storage.table;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.storage.helper.AstSDKDBHelper_V2;
import com.tencent.tmassistantsdk.storage.helper.SqliteHelper;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class BaseLogTable implements ITableBase {
    private static final String TAG = "BaseLogTable";

    public static class DataWrapper {
        public List<byte[]> dataList;
        public List<Long> idList;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String createTableSQL() {
        return getCreateTableSQL();
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public void dataMovement(SQLiteDatabase sQLiteDatabase, SQLiteDatabase sQLiteDatabase2) {
    }

    public boolean delete(List<Long> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            stringBuffer.append(",");
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        stringBuffer.append(")");
        getHelper().getWritableDatabase().delete(getTableName(), "_id in " + ((Object) stringBuffer), null);
        return true;
    }

    public abstract String[] getAlterSQL(int i16);

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String[] getAlterSQL(int i16, int i17) {
        return getAlterSQL(i17);
    }

    public abstract String getCreateTableSQL();

    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.tmassistantsdk.storage.table.BaseLogTable.DataWrapper getDatas(int r12) throws java.lang.Throwable {
        /*
            r11 = this;
            com.tencent.tmassistantsdk.storage.table.BaseLogTable$DataWrapper r0 = new com.tencent.tmassistantsdk.storage.table.BaseLogTable$DataWrapper
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.idList = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.dataList = r1
            r1 = 0
            if (r12 <= 0) goto L26
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "0,"
            r2.<init>(r3)
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            r10 = r12
            goto L27
        L26:
            r10 = r1
        L27:
            com.tencent.tmassistantsdk.storage.helper.SqliteHelper r12 = r11.getHelper()
            android.database.sqlite.SQLiteDatabase r2 = r12.getReadableDatabase()
            java.lang.String r3 = r11.getTableName()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L79
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "_id asc"
            android.database.Cursor r12 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L79
            if (r12 == 0) goto L71
            boolean r2 = r12.moveToFirst()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            if (r2 == 0) goto L71
        L46:
            java.lang.String r2 = "_id"
            int r2 = r12.getColumnIndex(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            long r2 = r12.getLong(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            java.util.List<java.lang.Long> r4 = r0.idList     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            r4.add(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            java.lang.String r2 = "logData"
            int r2 = r12.getColumnIndex(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            byte[] r2 = r12.getBlob(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            java.util.List<byte[]> r3 = r0.dataList     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            r3.add(r2)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            boolean r2 = r12.moveToNext()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L8b
            if (r2 != 0) goto L46
            goto L71
        L6f:
            r0 = move-exception
            goto L7b
        L71:
            if (r12 == 0) goto L76
            r12.close()
        L76:
            return r0
        L77:
            r0 = move-exception
            goto L8d
        L79:
            r0 = move-exception
            r12 = r1
        L7b:
            java.lang.String r2 = "BaseLogTable"
            java.lang.String r3 = ""
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L8b
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r4)     // Catch: java.lang.Throwable -> L8b
            if (r12 == 0) goto L8a
            r12.close()
        L8a:
            return r1
        L8b:
            r0 = move-exception
            r1 = r12
        L8d:
            if (r1 == 0) goto L92
            r1.close()
        L92:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.storage.table.BaseLogTable.getDatas(int):com.tencent.tmassistantsdk.storage.table.BaseLogTable$DataWrapper");
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public SqliteHelper getHelper() {
        return AstSDKDBHelper_V2.getInstance();
    }

    public abstract String getInsertSQL();

    public abstract String getTableName();

    public boolean save(byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("logData", bArr);
        return getHelper().getWritableDatabase().insert(getTableName(), null, contentValues) > 0;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String tableName() {
        return getTableName();
    }

    public boolean save(List<byte[]> list) {
        SQLiteDatabase writableDatabase = getHelper().getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement(getInsertSQL());
            Iterator<byte[]> it = list.iterator();
            while (it.hasNext()) {
                sQLiteStatementCompileStatement.bindBlob(1, it.next());
                sQLiteStatementCompileStatement.executeInsert();
            }
            writableDatabase.setTransactionSuccessful();
            return true;
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return false;
        } finally {
            writableDatabase.endTransaction();
        }
    }
}
