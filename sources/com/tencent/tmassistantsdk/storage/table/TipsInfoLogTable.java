package com.tencent.tmassistantsdk.storage.table;

/* loaded from: classes11.dex */
public class TipsInfoLogTable extends BaseLogTable {
    public static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists TipsInfoLogData( _id INTEGER PRIMARY KEY AUTOINCREMENT, logData BLOB );";
    protected static final String SQL_INSERT = "INSERT INTO TipsInfoLogData logData = ?";
    public static final String TABLE_NAME = "TipsInfoLogData";
    protected static TipsInfoLogTable mInstance;

    public static synchronized TipsInfoLogTable getInstance() {
        if (mInstance == null) {
            mInstance = new TipsInfoLogTable();
        }
        return mInstance;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.BaseLogTable
    public String[] getAlterSQL(int i16) {
        if (i16 > 1) {
            return new String[]{getCreateTableSQL()};
        }
        return null;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.BaseLogTable
    public String getCreateTableSQL() {
        return CREATE_TABLE_SQL;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.BaseLogTable
    public String getInsertSQL() {
        return SQL_INSERT;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.BaseLogTable
    public String getTableName() {
        return TABLE_NAME;
    }
}
