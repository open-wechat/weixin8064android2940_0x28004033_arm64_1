package com.tencent.wcdb.database;

import java.util.List;

/* loaded from: classes10.dex */
public interface SQLiteTrace {

    public static class TraceInfo<T> {
        public final T info;
        public final int tid;
        public final long time;

        public TraceInfo(T t16, long j16, int i16) {
            this.info = t16;
            this.time = j16;
            this.tid = i16;
        }
    }

    void onConnectionObtained(SQLiteDatabase sQLiteDatabase, String str, long j16, boolean z16);

    void onConnectionPoolBusy(SQLiteDatabase sQLiteDatabase, String str, long j16, boolean z16, List<TraceInfo<String>> list, List<TraceInfo<StackTraceElement[]>> list2);

    void onDatabaseCorrupted(SQLiteDatabase sQLiteDatabase);

    void onSQLExecuted(SQLiteDatabase sQLiteDatabase, String str, int i16, long j16);
}
