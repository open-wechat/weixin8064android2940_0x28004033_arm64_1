package com.tencent.tmassistantsdk.storage.helper;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.storage.table.ITableBase;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;

/* loaded from: classes11.dex */
public abstract class SqliteHelper extends SQLiteOpenHelper {
    private static final String TAG = "MicroMsg.SqliteHelper";

    public SqliteHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i16) {
        super(context, str, cursorFactory, i16);
    }

    private void createTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        TMLog.i("sqliteHelper", "tables count:" + getTables().length);
        for (Class<?> cls : getTables()) {
            try {
                ITableBase iTableBase = (ITableBase) cls.newInstance();
                String strCreateTableSQL = iTableBase.createTableSQL();
                if (strCreateTableSQL != null && strCreateTableSQL.length() > 0) {
                    sQLiteDatabase.execSQL(strCreateTableSQL);
                }
                TMLog.i("sqliteHelper", "sql=" + strCreateTableSQL);
                if (GlobalUtil.isDBExist(AstSDKDBHelper.DB_NAME)) {
                    TMLog.i("sqliteHelper", "dataMovement");
                    iTableBase.dataMovement(AstSDKDBHelper.getInstance().getReadableDatabase(), sQLiteDatabase);
                }
            } catch (IllegalAccessException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            } catch (InstantiationException e17) {
                m2.n(TAG, e17, "", new Object[0]);
            }
        }
        GlobalUtil.deleteOldDB(AstSDKDBHelper.DB_NAME);
    }

    private void deleteTable(SQLiteDatabase sQLiteDatabase) {
        for (Class<?> cls : getTables()) {
            try {
                sQLiteDatabase.delete(((ITableBase) cls.newInstance()).tableName(), null, null);
            } catch (IllegalAccessException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            } catch (InstantiationException e17) {
                m2.n(TAG, e17, "", new Object[0]);
            }
        }
    }

    public abstract int getDBVersion();

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase readableDatabase;
        try {
            readableDatabase = super.getReadableDatabase();
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            readableDatabase = null;
        }
        while (true) {
            if (readableDatabase.isDbLockedByCurrentThread() || readableDatabase.isDbLockedByOtherThreads()) {
                SystemClock.sleep(10L);
            }
        }
        return readableDatabase;
    }

    public abstract Class<?>[] getTables();

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = super.getWritableDatabase();
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            writableDatabase = null;
        }
        while (true) {
            if (writableDatabase.isDbLockedByCurrentThread() || writableDatabase.isDbLockedByOtherThreads()) {
                SystemClock.sleep(10L);
            }
        }
        return writableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        createTable(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) throws SQLException {
        deleteTable(sQLiteDatabase);
        createTable(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.onOpen(sQLiteDatabase);
        int version = sQLiteDatabase.getVersion();
        TMLog.i("sqliteHelper", " dbversion:" + version + " newVersion:" + getDBVersion());
        if (version == 0) {
            return;
        }
        if (version < getDBVersion()) {
            onUpgrade(sQLiteDatabase, version, getDBVersion());
        } else if (version > getDBVersion()) {
            onDowngrade(sQLiteDatabase, version, getDBVersion());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) throws SQLException {
        while (i16 < i17) {
            for (Class<?> cls : getTables()) {
                try {
                    String[] alterSQL = ((ITableBase) cls.newInstance()).getAlterSQL(i16, i16 + 1);
                    TMLog.i("sqliteHelper", " upgrade:" + alterSQL);
                    if (alterSQL != null) {
                        for (String str : alterSQL) {
                            sQLiteDatabase.execSQL(str);
                        }
                    }
                } catch (Exception e16) {
                    m2.n(TAG, e16, "", new Object[0]);
                }
            }
            i16++;
        }
    }
}
