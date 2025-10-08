package com.tencent.wcdb;

import com.tencent.wcdb.database.SQLiteDatabase;

/* loaded from: classes10.dex */
public interface DatabaseErrorHandler {
    void onCorruption(SQLiteDatabase sQLiteDatabase);
}
