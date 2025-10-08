package com.tencent.wcdb.database;

import android.os.Environment;
import android.os.StatFs;
import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class SQLiteGlobal {
    private static final String TAG = "WCDB.SQLiteGlobal";
    public static final String defaultJournalMode = "PERSIST";
    public static final int defaultPageSize;
    public static final String defaultSyncMode = "FULL";
    public static final int journalSizeLimit = 524288;
    public static final int walAutoCheckpoint = 100;
    public static final int walConnectionPoolSize = 4;
    public static final String walSyncMode = "FULL";
    private byte _hellAccFlag_;

    public static class Initializer {
        static {
            SQLiteGlobal.nativeInitialize(SQLiteGlobal.defaultPageSize);
        }

        private Initializer() {
        }

        public static void init() {
        }
    }

    static {
        int blockSize;
        if (!WCDBInitializationProbe.libLoaded) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("wcdb_legacy");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/wcdb/database/SQLiteGlobal", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/wcdb/database/SQLiteGlobal", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        }
        try {
            blockSize = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getBlockSize();
        } catch (RuntimeException unused) {
            blockSize = 4096;
        }
        defaultPageSize = blockSize;
    }

    private SQLiteGlobal() {
    }

    public static void initialize() {
        Initializer.init();
    }

    public static void loadLib() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeInitialize(int i16);

    private static native int nativeReleaseMemory();

    public static int releaseMemory() {
        return nativeReleaseMemory();
    }
}
