package com.tencent.tmassistantsdk.storage.table;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.storage.helper.AstSDKDBHelper_V2;
import com.tencent.tmassistantsdk.storage.helper.SqliteHelper;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class DownloadSettingTable implements ITableBase {
    public static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists settingInfo( _id INTEGER PRIMARY KEY AUTOINCREMENT, settingField TEXT , value TEXT,type TEXT);";
    public static final String QUERY_SQL = "select * from settingInfo";
    public static final String TABLE_NAME = "settingInfo";
    private static final String TAG = "DownloadSettingTable";

    public class Columns {
        public static final String SETTINGFIELD = "settingField";
        public static final String TYPE = "type";
        public static final String VALUE = "value";

        public Columns() {
        }
    }

    public static HashMap<String, String> query() {
        HashMap<String, String> map = new HashMap<>();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = AstSDKDBHelper_V2.getInstance().getReadableDatabase().rawQuery(QUERY_SQL, null);
            } catch (Exception e16) {
                m2.n(TAG, e16, "", new Object[0]);
                if (cursorRawQuery != null) {
                }
            }
            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                return map;
            }
            do {
                map.put(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Columns.SETTINGFIELD)), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value")));
            } while (cursorRawQuery.moveToNext());
            cursorRawQuery.close();
            return map;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    public static void save(String str, String str2, String str3) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = AstSDKDBHelper_V2.getInstance().getWritableDatabase();
            if (update(str, str2, str3, writableDatabase) <= 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(Columns.SETTINGFIELD, str);
                contentValues.put("value", str2);
                contentValues.put("type", str3);
                writableDatabase.insert(TABLE_NAME, null, contentValues);
            }
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    private static int update(String str, String str2, String str3, SQLiteDatabase sQLiteDatabase) {
        if (str == null || str2 == null) {
            return -1;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(Columns.SETTINGFIELD, str);
            contentValues.put("value", str2);
            contentValues.put("type", str3);
            int iUpdate = sQLiteDatabase.update(TABLE_NAME, contentValues, "settingField = ?", new String[]{str});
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

    @Override // com.tencent.tmassistantsdk.storage.table.ITableBase
    public void dataMovement(SQLiteDatabase sQLiteDatabase, SQLiteDatabase sQLiteDatabase2) {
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
}
