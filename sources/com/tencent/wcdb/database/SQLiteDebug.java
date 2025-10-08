package com.tencent.wcdb.database;

import android.util.Printer;
import com.tencent.wcdb.support.Log;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class SQLiteDebug {
    private static final String TAG = "WCDB.SQLiteDebug";
    private static final ThreadLocal<Throwable> sLastCorruptionException;
    private static volatile int sLastErrorLine;
    private static volatile ArrayList<IOTraceStats> sLastIOTraceStats;

    public static class DbStats {
        public String cache;
        public String dbName;
        public long dbSize;
        public int lookaside;
        public long pageSize;

        public DbStats(String str, long j16, long j17, int i16, int i17, int i18, int i19) {
            this.dbName = str;
            this.pageSize = j17 / 1024;
            this.dbSize = (j16 * j17) / 1024;
            this.lookaside = i16;
            this.cache = i17 + "/" + i18 + "/" + i19;
        }
    }

    public static class IOTraceStats {
        public String dbName;
        public String journalMode;
        public long lastJournalReadOffset;
        public byte[] lastJournalReadPage;
        public long lastJournalWriteOffset;
        public byte[] lastJournalWritePage;
        public long lastReadOffset;
        public byte[] lastReadPage;
        public long lastWriteOffset;
        public byte[] lastWritePage;
        public long pageCount;
        public long pageSize;
        public String path;

        public String toString() {
            return String.format("[%s | %s] pageSize: %d, pageCount: %d, journal: %s, lastRead: %d, lastWrite: %d, lastJournalRead: %d, lastJournalWrite: %d", this.dbName, this.path, Long.valueOf(this.pageSize), Long.valueOf(this.pageCount), this.journalMode, Long.valueOf(this.lastReadOffset), Long.valueOf(this.lastWriteOffset), Long.valueOf(this.lastJournalReadOffset), Long.valueOf(this.lastJournalWriteOffset));
        }
    }

    public static class PagerStats {
        public ArrayList<DbStats> dbStats;
        public int largestMemAlloc;
        public int memoryUsed;
        public int pageCacheOverflow;
    }

    static {
        SQLiteGlobal.initialize();
        sLastCorruptionException = new ThreadLocal<>();
    }

    private SQLiteDebug() {
    }

    public static void collectLastIOTraceStats(SQLiteConnection sQLiteConnection) {
        try {
            sLastErrorLine = nativeGetLastErrorLine();
            ArrayList<IOTraceStats> arrayList = new ArrayList<>();
            long nativeHandle = sQLiteConnection.getNativeHandle(null);
            if (nativeHandle != 0) {
                nativeGetIOTraceStats(nativeHandle, arrayList);
                sQLiteConnection.endNativeHandle(null);
            }
            sLastIOTraceStats = arrayList;
        } catch (RuntimeException e16) {
            Log.e(TAG, "Cannot collect I/O trace statistics: " + e16.getMessage());
        }
    }

    public static void dump(Printer printer, String[] strArr) {
        boolean z16 = false;
        for (String str : strArr) {
            if (str.equals("-v")) {
                z16 = true;
            }
        }
        SQLiteDatabase.dumpAll(printer, z16);
    }

    public static PagerStats getDatabaseInfo() {
        PagerStats pagerStats = new PagerStats();
        nativeGetPagerStats(pagerStats);
        pagerStats.dbStats = SQLiteDatabase.getDbStats();
        return pagerStats;
    }

    public static Throwable getLastCorruptionException() {
        return sLastCorruptionException.get();
    }

    public static int getLastErrorLine() {
        return sLastErrorLine;
    }

    public static ArrayList<IOTraceStats> getLastIOTraceStats() {
        return sLastIOTraceStats;
    }

    private static native void nativeGetIOTraceStats(long j16, ArrayList<IOTraceStats> arrayList);

    private static native int nativeGetLastErrorLine();

    private static native void nativeGetPagerStats(PagerStats pagerStats);

    private static native void nativeSetIOTraceFlags(int i16);

    public static void setIOTraceFlags(int i16) {
        nativeSetIOTraceFlags(i16);
    }

    public static void setLastCorruptionException(Throwable th6) {
        sLastCorruptionException.set(th6);
    }

    public static final boolean shouldLogSlowQuery(long j16) {
        return j16 > 300;
    }

    public static void collectLastIOTraceStats(SQLiteDatabase sQLiteDatabase) {
        try {
            sLastErrorLine = nativeGetLastErrorLine();
            ArrayList<IOTraceStats> arrayList = new ArrayList<>();
            long jAcquireNativeConnectionHandle = sQLiteDatabase.acquireNativeConnectionHandle("collectIoStat", false, false);
            if (jAcquireNativeConnectionHandle != 0) {
                nativeGetIOTraceStats(jAcquireNativeConnectionHandle, arrayList);
            }
            sQLiteDatabase.releaseNativeConnection(jAcquireNativeConnectionHandle, null);
            sLastIOTraceStats = arrayList;
        } catch (RuntimeException e16) {
            Log.e(TAG, "Cannot collect I/O trace statistics: " + e16.getMessage());
        }
    }
}
