package com.tencent.tmassistantsdk.storage.table;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.downloadservice.taskmanager.ServiceDownloadTask;
import com.tencent.tmassistantsdk.storage.helper.AstSDKDBHelper_V2;
import com.tencent.tmassistantsdk.storage.helper.SqliteHelper;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class DownloadInfoTable implements ITableBase {
    public static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists downloadInfo( _id INTEGER PRIMARY KEY AUTOINCREMENT, taskId INTEGER , uId TEXT, taskUrl TEXT, secondaryUrl TEXT, finalUrl TEXT, requestFileSize INTEGER, fileName TEXT, contentType TEXT, redirectCnt INTEGER, retryCnt INTEGER, totalBytes INTEGER,status INTEGER,receivedBytes INTEGER,priority INTEGER,netType TEXT,downloadFailedErrCode INTEGER,downloadFailedTime INTEGER,headerParams TEXT);";
    public static final String QUERY_ALL = "select * from downloadInfo";
    public static final String QUERY_DOWNLOADINFO_URL = "select * from downloadInfo where taskUrl = ?";
    public static final String QUERY_UNFINISHED_TASK = "select a.taskUrl,a.status,b.clientId from downloadInfo as a left outer join clientinfo as b on a.taskUrl = b.taskUrl where b.clientId is not null and (a.status = 2 or a.status = 1)";
    public static final String TABLE_NAME = "downloadInfo";
    private static final String TAG = "DownloadInfoTable";

    public static void add(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            try {
                SQLiteDatabase writableDatabase = AstSDKDBHelper_V2.getInstance().getWritableDatabase();
                if (update(downloadInfo, writableDatabase) <= 0) {
                    ContentValues contentValues = new ContentValues();
                    DownloadInfo.writeToContentValues(contentValues, downloadInfo);
                    writableDatabase.insert(TABLE_NAME, null, contentValues);
                }
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
    }

    public static void del(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            AstSDKDBHelper_V2.getInstance().getWritableDatabase().delete(TABLE_NAME, "taskUrl = ?", new String[]{str});
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    public static ArrayList<DownloadInfo> load() {
        ArrayList<DownloadInfo> arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = AstSDKDBHelper_V2.getInstance().getReadableDatabase().rawQuery(QUERY_ALL, null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    do {
                        arrayList.add(DownloadInfo.readFromCursor(cursorRawQuery));
                    } while (cursorRawQuery.moveToNext());
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return arrayList;
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return arrayList;
            }
        } catch (Throwable th6) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[PHI: r6
  0x0043: PHI (r6v7 android.database.Cursor) = (r6v6 android.database.Cursor), (r6v9 android.database.Cursor) binds: [B:22:0x0041, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.tmassistantsdk.downloadservice.DownloadInfo query(java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r6 == 0) goto L4e
            int r1 = r6.length()
            if (r1 <= 0) goto L4e
            com.tencent.tmassistantsdk.storage.helper.SqliteHelper r1 = com.tencent.tmassistantsdk.storage.helper.AstSDKDBHelper_V2.getInstance()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            android.database.sqlite.SQLiteDatabase r1 = r1.getReadableDatabase()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            java.lang.String r2 = "select * from downloadInfo where taskUrl = ?"
            java.lang.String[] r6 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            android.database.Cursor r6 = r1.rawQuery(r2, r6)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L35
            if (r6 == 0) goto L2d
            boolean r1 = r6.moveToFirst()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L47
            if (r1 == 0) goto L2d
            com.tencent.tmassistantsdk.downloadservice.DownloadInfo r0 = com.tencent.tmassistantsdk.downloadservice.DownloadInfo.readFromCursor(r6)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L47
            r6.close()
            return r0
        L2b:
            r1 = move-exception
            goto L37
        L2d:
            if (r6 == 0) goto L4e
            goto L43
        L30:
            r6 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
            goto L48
        L35:
            r1 = move-exception
            r6 = r0
        L37:
            java.lang.String r2 = "DownloadInfoTable"
            java.lang.String r3 = ""
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L47
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r4)     // Catch: java.lang.Throwable -> L47
            if (r6 == 0) goto L4e
        L43:
            r6.close()
            goto L4e
        L47:
            r0 = move-exception
        L48:
            if (r6 == 0) goto L4d
            r6.close()
        L4d:
            throw r0
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.storage.table.DownloadInfoTable.query(java.lang.String):com.tencent.tmassistantsdk.downloadservice.DownloadInfo");
    }

    public static void save(ArrayList<DownloadInfo> arrayList) {
        if (arrayList != null) {
            SQLiteDatabase writableDatabase = AstSDKDBHelper_V2.getInstance().getWritableDatabase();
            try {
                try {
                    writableDatabase.beginTransaction();
                    Iterator<DownloadInfo> it = arrayList.iterator();
                    while (it.hasNext()) {
                        DownloadInfo next = it.next();
                        if (update(next, writableDatabase) <= 0) {
                            ContentValues contentValues = new ContentValues();
                            DownloadInfo.writeToContentValues(contentValues, next);
                            writableDatabase.insert(TABLE_NAME, null, contentValues);
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                } catch (Exception e16) {
                    m2.n(TAG, e16, "", new Object[0]);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        }
    }

    private static int update(DownloadInfo downloadInfo, SQLiteDatabase sQLiteDatabase) {
        if (downloadInfo == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            DownloadInfo.writeToContentValues(contentValues, downloadInfo);
            int iUpdate = sQLiteDatabase.update(TABLE_NAME, contentValues, "taskUrl = ?", new String[]{downloadInfo.mURL});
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
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037 A[PHI: r7
  0x0037: PHI (r7v4 android.database.Cursor) = (r7v3 android.database.Cursor), (r7v5 android.database.Cursor) binds: [B:23:0x0050, B:16:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dataMovement(android.database.sqlite.SQLiteDatabase r7, android.database.sqlite.SQLiteDatabase r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "downloadInfo"
            if (r8 == 0) goto L62
            if (r7 == 0) goto L62
            r8.beginTransaction()
            r1 = 0
            java.lang.String r2 = "select * from downloadInfo"
            android.database.Cursor r7 = r7.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            if (r7 == 0) goto L35
            boolean r2 = r7.moveToFirst()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            if (r2 == 0) goto L35
            java.lang.String r2 = "start move data!"
            com.tencent.tmassistantsdk.util.TMLog.i(r0, r2)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
        L1d:
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            r2.<init>()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            com.tencent.tmassistantsdk.downloadservice.DownloadInfo r3 = com.tencent.tmassistantsdk.downloadservice.DownloadInfo.readFromSimpleCursor(r7)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            com.tencent.tmassistantsdk.downloadservice.DownloadInfo.writeToContentValues(r2, r3)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            r8.insert(r0, r1, r2)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            boolean r2 = r7.moveToNext()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L5a
            if (r2 != 0) goto L1d
            goto L35
        L33:
            r1 = move-exception
            goto L41
        L35:
            if (r7 == 0) goto L53
        L37:
            r7.close()
            goto L53
        L3b:
            r8 = move-exception
            goto L5c
        L3d:
            r7 = move-exception
            r5 = r1
            r1 = r7
            r7 = r5
        L41:
            java.lang.String r2 = "DownloadInfoTable"
            java.lang.String r3 = ""
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L5a
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r4)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = "move data exception!"
            com.tencent.tmassistantsdk.util.TMLog.i(r0, r1)     // Catch: java.lang.Throwable -> L5a
            if (r7 == 0) goto L53
            goto L37
        L53:
            r8.setTransactionSuccessful()
            r8.endTransaction()
            goto L62
        L5a:
            r8 = move-exception
            r1 = r7
        L5c:
            if (r1 == 0) goto L61
            r1.close()
        L61:
            throw r8
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.storage.table.DownloadInfoTable.dataMovement(android.database.sqlite.SQLiteDatabase, android.database.sqlite.SQLiteDatabase):void");
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String[] getAlterSQL(int i16, int i17) {
        return (i16 == 1 && i17 == 2) ? new String[]{"alter table downloadInfo add column headerParams TEXT;"} : new String[]{"alter table downloadInfo add column netType TEXT;", "alter table downloadInfo add column downloadFailedErrCode INTEGER;", "alter table downloadInfo add column downloadFailedTime INTEGER;"};
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public SqliteHelper getHelper() {
        return AstSDKDBHelper_V2.getInstance();
    }

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public String tableName() {
        return TABLE_NAME;
    }

    public static ArrayList<ServiceDownloadTask> query() {
        ArrayList<ServiceDownloadTask> arrayList = new ArrayList<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = AstSDKDBHelper_V2.getInstance().getReadableDatabase().rawQuery(QUERY_UNFINISHED_TASK, null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    do {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(ClientInfoTable.Columns.CLIENTID));
                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("taskUrl"));
                        int i16 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status"));
                        ServiceDownloadTask serviceDownloadTask = new ServiceDownloadTask(string, string2);
                        serviceDownloadTask.mState = i16;
                        arrayList.add(serviceDownloadTask);
                    } while (cursorRawQuery.moveToNext());
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return arrayList;
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return arrayList;
            }
        } catch (Throwable th6) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th6;
        }
    }
}
