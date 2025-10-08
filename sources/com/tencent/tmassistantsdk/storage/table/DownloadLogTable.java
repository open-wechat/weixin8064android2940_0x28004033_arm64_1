package com.tencent.tmassistantsdk.storage.table;

/* loaded from: classes11.dex */
public class DownloadLogTable extends BaseLogTable {
    public static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists downloadLogData( _id INTEGER PRIMARY KEY AUTOINCREMENT, logData BLOB );";
    protected static final String SQL_INSERT = "INSERT INTO downloadLogData logData = ?";
    public static final String TABLE_NAME = "downloadLogData";
    protected static DownloadLogTable mInstance;

    public static synchronized DownloadLogTable getInstance() {
        if (mInstance == null) {
            mInstance = new DownloadLogTable();
        }
        return mInstance;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.BaseLogTable
    public String[] getAlterSQL(int i16) {
        return new String[]{getCreateTableSQL()};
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
