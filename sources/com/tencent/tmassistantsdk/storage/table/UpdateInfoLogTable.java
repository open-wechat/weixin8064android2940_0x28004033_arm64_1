package com.tencent.tmassistantsdk.storage.table;

/* loaded from: classes11.dex */
public class UpdateInfoLogTable extends BaseLogTable {
    private static final String CREATE_TABLE_SQL = "CREATE TABLE if not exists SelfUpdateInfoLogData( _id INTEGER PRIMARY KEY AUTOINCREMENT, logData BLOB );";
    private static final String INSERT_SQL = "INSERT INTO SelfUpdateInfoLogData logData = ?";
    private static final String TABLE_NAME = "SelfUpdateInfoLogData";
    private static UpdateInfoLogTable mInstance;

    public static synchronized UpdateInfoLogTable getInstance() {
        if (mInstance == null) {
            mInstance = new UpdateInfoLogTable();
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
        return INSERT_SQL;
    }

    @Override // com.tencent.tmassistantsdk.storage.table.BaseLogTable
    public String getTableName() {
        return TABLE_NAME;
    }
}
