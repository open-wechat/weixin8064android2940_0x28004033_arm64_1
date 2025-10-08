package com.tencent.tmassistantsdk.channel;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import org.json.JSONException;
import vj0.b;

/* loaded from: classes11.dex */
public class DBOption {
    protected static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists channeldata( itemId INTEGER PRIMARY KEY AUTOINCREMENT, itemData BLOB);";
    protected static final int DATEBASE_VERSION = 1;
    protected static final String DB_NAME = ".SystemConfig.db";
    protected static final String QUERY_ALL_SQL = "select * from channeldata";
    protected static final String TABLE_NAME = "channeldata";
    protected String DB_PATH;

    public DBOption() {
        this.DB_PATH = "";
        String str = b.D() + "/assistant/";
        this.DB_PATH = str;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.t(z2VarO.f199953b);
        }
        this.DB_PATH += DB_NAME;
    }

    private void checkAndCreateTable(SQLiteDatabase sQLiteDatabase) {
        int version = sQLiteDatabase.getVersion();
        if (version != 1) {
            sQLiteDatabase.beginTransaction();
            if (version == 0) {
                try {
                    sQLiteDatabase.execSQL(CREATE_TABLE_SQL);
                } finally {
                    sQLiteDatabase.endTransaction();
                }
            }
            sQLiteDatabase.setVersion(1);
            sQLiteDatabase.setTransactionSuccessful();
        }
    }

    private void closeDB(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            sQLiteDatabase.close();
        } catch (Exception unused) {
        }
    }

    private synchronized SQLiteDatabase getReadableDatabase() {
        z7 z7VarA = z7.a(this.DB_PATH);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            return null;
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        for (int i16 = 0; i16 < 20; i16++) {
            try {
                sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(w6.i(this.DB_PATH, true), null, 1);
            } catch (SQLiteException unused) {
            }
            if (sQLiteDatabaseOpenDatabase != null) {
                break;
            }
            SystemClock.sleep(50L);
        }
        return sQLiteDatabaseOpenDatabase;
    }

    private SQLiteDatabase getWritableDatabase() {
        int i16 = 0;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        while (true) {
            if (i16 >= 20) {
                break;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(w6.i(this.DB_PATH, true), (SQLiteDatabase.CursorFactory) null);
            } catch (SQLiteException unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase != null) {
                checkAndCreateTable(sQLiteDatabaseOpenOrCreateDatabase);
                break;
            }
            SystemClock.sleep(50L);
            i16++;
        }
        return sQLiteDatabaseOpenOrCreateDatabase;
    }

    public boolean delete(long j16) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase == null) {
            return false;
        }
        writableDatabase.delete(TABLE_NAME, "itemId=?", new String[]{j16 + ""});
        closeDB(writableDatabase);
        return true;
    }

    public long insert(TMAssistantSDKChannelDataItem tMAssistantSDKChannelDataItem) {
        byte[] buffer;
        SQLiteDatabase writableDatabase;
        if (tMAssistantSDKChannelDataItem == null || (buffer = tMAssistantSDKChannelDataItem.getBuffer()) == null || (writableDatabase = getWritableDatabase()) == null) {
            return -1L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("itemData", buffer);
        long jInsert = writableDatabase.insert(TABLE_NAME, "", contentValues);
        closeDB(writableDatabase);
        return jInsert;
    }

    public ArrayList<TMAssistantSDKChannelDataItem> queryAll() throws JSONException {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        ArrayList<TMAssistantSDKChannelDataItem> arrayList = null;
        if (readableDatabase != null) {
            Cursor cursorRawQuery = readableDatabase.rawQuery(QUERY_ALL_SQL, null);
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                int columnIndex = cursorRawQuery.getColumnIndex("itemId");
                int columnIndex2 = cursorRawQuery.getColumnIndex("itemData");
                ArrayList<TMAssistantSDKChannelDataItem> arrayList2 = new ArrayList<>();
                do {
                    int i16 = cursorRawQuery.getInt(columnIndex);
                    TMAssistantSDKChannelDataItem dataItemFromByte = TMAssistantSDKChannelDataItem.getDataItemFromByte(cursorRawQuery.getBlob(columnIndex2));
                    if (dataItemFromByte != null) {
                        dataItemFromByte.mDBIdentity = i16;
                        arrayList2.add(dataItemFromByte);
                    }
                } while (cursorRawQuery.moveToNext());
                closeDB(readableDatabase);
                arrayList = arrayList2;
            }
            cursorRawQuery.close();
            closeDB(readableDatabase);
        }
        return arrayList;
    }
}
