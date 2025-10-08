package com.tencent.tmassistantsdk.storage.table;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.storage.helper.AstSDKDBHelper_V2;
import com.tencent.tmassistantsdk.storage.helper.SqliteHelper;
import com.tencent.tmassistantsdk.storage.model.ClientInfo;

/* loaded from: classes11.dex */
public class ClientInfoTable implements ITableBase {
    public static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists clientinfo( _id INTEGER PRIMARY KEY AUTOINCREMENT, clientId TEXT , taskId INTEGER, taskUrl TEXT);";
    public static final String QUERY_CLIENTINFO = "select * from clientinfo where clientId = ?";
    public static final String QUERY_CLIENTINFO_ALL = "select * from clientinfo";
    public static final String TABLE_NAME = "clientinfo";
    private static final String TAG = "ClientInfoTable";

    public class Columns {
        public static final String CLIENTID = "clientId";
        public static final String TASKID = "taskId";
        public static final String TASKURL = "taskUrl";

        public Columns() {
        }
    }

    private static ClientInfo cursor2object(Cursor cursor) {
        ClientInfo clientInfo = new ClientInfo();
        clientInfo.clientId = cursor.getString(cursor.getColumnIndex(Columns.CLIENTID));
        clientInfo.taskId = cursor.getInt(cursor.getColumnIndex("taskId"));
        clientInfo.taskUrl = cursor.getString(cursor.getColumnIndex("taskUrl"));
        return clientInfo;
    }

    public static void delete(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            AstSDKDBHelper_V2.getInstance().getWritableDatabase().delete(TABLE_NAME, "clientId = ? and taskUrl = ?", new String[]{str, str2});
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    public static void deleteItemsByURL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            AstSDKDBHelper_V2.getInstance().getWritableDatabase().delete(TABLE_NAME, "taskUrl = ?", new String[]{str});
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    private static void fillValues(ContentValues contentValues, ClientInfo clientInfo) {
        if (clientInfo != null) {
            contentValues.put(Columns.CLIENTID, clientInfo.clientId);
            contentValues.put("taskId", Integer.valueOf(clientInfo.taskId));
            contentValues.put("taskUrl", clientInfo.taskUrl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<com.tencent.tmassistantsdk.storage.model.ClientInfo> query(java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r6 == 0) goto L56
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.tencent.tmassistantsdk.storage.helper.SqliteHelper r2 = com.tencent.tmassistantsdk.storage.helper.AstSDKDBHelper_V2.getInstance()
            android.database.sqlite.SQLiteDatabase r2 = r2.getReadableDatabase()
            java.lang.String r3 = "select * from clientinfo where clientId = ?"
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3d
            android.database.Cursor r6 = r2.rawQuery(r3, r6)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3d
            if (r6 == 0) goto L32
            boolean r2 = r6.moveToFirst()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L4f
            if (r2 == 0) goto L32
        L22:
            com.tencent.tmassistantsdk.storage.model.ClientInfo r2 = cursor2object(r6)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L4f
            r1.add(r2)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L4f
            boolean r2 = r6.moveToNext()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L4f
            if (r2 != 0) goto L22
            goto L32
        L30:
            r1 = move-exception
            goto L3f
        L32:
            if (r6 == 0) goto L37
            r6.close()
        L37:
            return r1
        L38:
            r6 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
            goto L50
        L3d:
            r1 = move-exception
            r6 = r0
        L3f:
            java.lang.String r2 = "ClientInfoTable"
            java.lang.String r3 = ""
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L4f
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r4)     // Catch: java.lang.Throwable -> L4f
            if (r6 == 0) goto L56
            r6.close()
            goto L56
        L4f:
            r0 = move-exception
        L50:
            if (r6 == 0) goto L55
            r6.close()
        L55:
            throw r0
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.storage.table.ClientInfoTable.query(java.lang.String):java.util.ArrayList");
    }

    public static void save(ClientInfo clientInfo) {
        if (clientInfo != null) {
            try {
                SQLiteDatabase writableDatabase = AstSDKDBHelper_V2.getInstance().getWritableDatabase();
                if (update(clientInfo, writableDatabase) <= 0) {
                    ContentValues contentValues = new ContentValues();
                    fillValues(contentValues, clientInfo);
                    writableDatabase.insert(TABLE_NAME, null, contentValues);
                }
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
    }

    private static int update(ClientInfo clientInfo, SQLiteDatabase sQLiteDatabase) {
        if (clientInfo == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            fillValues(contentValues, clientInfo);
            int iUpdate = sQLiteDatabase.update(TABLE_NAME, contentValues, "clientId = ? and taskUrl = ?", new String[]{clientInfo.clientId, clientInfo.taskUrl});
            if (iUpdate > 0) {
                return iUpdate;
            }
            return 0;
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return -2;
        }
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String createTableSQL() {
        return CREATE_TABLE_SQL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[PHI: r6
  0x0032: PHI (r6v4 android.database.Cursor) = (r6v3 android.database.Cursor), (r6v5 android.database.Cursor) binds: [B:21:0x0046, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dataMovement(android.database.sqlite.SQLiteDatabase r6, android.database.sqlite.SQLiteDatabase r7) throws java.lang.Throwable {
        /*
            r5 = this;
            if (r7 == 0) goto L58
            if (r6 == 0) goto L58
            r7.beginTransaction()
            r0 = 0
            java.lang.String r1 = "select * from clientinfo"
            android.database.Cursor r6 = r6.rawQuery(r1, r0)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            if (r6 == 0) goto L30
            boolean r1 = r6.moveToFirst()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            if (r1 == 0) goto L30
        L16:
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            r1.<init>()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            com.tencent.tmassistantsdk.storage.model.ClientInfo r2 = cursor2object(r6)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            fillValues(r1, r2)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            java.lang.String r2 = "clientinfo"
            r7.insert(r2, r0, r1)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            boolean r1 = r6.moveToNext()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L50
            if (r1 != 0) goto L16
            goto L30
        L2e:
            r0 = move-exception
            goto L3c
        L30:
            if (r6 == 0) goto L49
        L32:
            r6.close()
            goto L49
        L36:
            r7 = move-exception
            goto L52
        L38:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L3c:
            java.lang.String r1 = "ClientInfoTable"
            java.lang.String r2 = ""
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L50
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r2, r3)     // Catch: java.lang.Throwable -> L50
            if (r6 == 0) goto L49
            goto L32
        L49:
            r7.setTransactionSuccessful()
            r7.endTransaction()
            goto L58
        L50:
            r7 = move-exception
            r0 = r6
        L52:
            if (r0 == 0) goto L57
            r0.close()
        L57:
            throw r7
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.storage.table.ClientInfoTable.dataMovement(android.database.sqlite.SQLiteDatabase, android.database.sqlite.SQLiteDatabase):void");
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String[] getAlterSQL(int i16, int i17) {
        return null;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public SqliteHelper getHelper() {
        return AstSDKDBHelper_V2.getInstance();
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String tableName() {
        return TABLE_NAME;
    }

    public static void save(String str, String str2) {
        ClientInfo clientInfo = new ClientInfo();
        clientInfo.clientId = str;
        clientInfo.taskUrl = str2;
        save(clientInfo);
    }
}
