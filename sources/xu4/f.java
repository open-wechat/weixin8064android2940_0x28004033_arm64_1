package xu4;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.system.ErrnoException;
import android.system.Os;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.AccessControlFileSystem;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.CursorWindow;
import com.tencent.wcdb.DatabaseErrorHandler;
import com.tencent.wcdb.database.SQLiteCheckpointListener;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDatabaseConfiguration;
import com.tencent.wcdb.database.SQLiteDebug;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteGlobal;
import com.tencent.wcdb.database.SQLiteTrace;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import rd5.t0;
import ti1.q0;

/* loaded from: classes10.dex */
public class f implements SQLiteTrace, DatabaseErrorHandler {

    /* renamed from: j */
    public static final SharedPreferences f427801j;

    /* renamed from: k */
    public static final int f427802k;

    /* renamed from: m */
    public static final SQLiteCheckpointListener f427804m;

    /* renamed from: o */
    public static boolean f427806o;

    /* renamed from: p */
    public static boolean f427807p;

    /* renamed from: q */
    public static SQLiteTrace f427808q;

    /* renamed from: r */
    public static SQLiteTrace f427809r;

    /* renamed from: s */
    public static final ql3.b f427810s;

    /* renamed from: t */
    public static final int[] f427811t;

    /* renamed from: u */
    public static final Pattern f427812u;

    /* renamed from: v */
    public static final String[] f427813v;

    /* renamed from: a */
    public SQLiteDatabase f427814a = null;

    /* renamed from: b */
    public SQLiteDatabase f427815b = null;

    /* renamed from: c */
    public boolean f427816c = false;

    /* renamed from: d */
    public volatile String f427817d = "";

    /* renamed from: e */
    public final HashMap f427818e;

    /* renamed from: f */
    public static final Set f427797f = Collections.synchronizedSet(new HashSet());

    /* renamed from: g */
    public static final ThreadLocal f427798g = new ThreadLocal();

    /* renamed from: h */
    public static final Map f427799h = new ConcurrentHashMap();

    /* renamed from: i */
    public static final Map f427800i = new ConcurrentHashMap();

    /* renamed from: l */
    public static final SQLiteCipherSpec f427803l = new SQLiteCipherSpec().setPageSize(1024).setSQLCipherVersion(1);

    /* renamed from: n */
    public static final o f427805n = new o();

    static {
        SQLiteGlobal.loadLib();
        SQLiteDebug.setIOTraceFlags(0);
        CursorWindow.windowSize(ErrorCode.YT_SDK_PARAM_ERROR);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("db_config", 0);
        f427801j = sharedPreferences;
        f427802k = sharedPreferences.getInt("flags", 0);
        sharedPreferences.getInt("acp", 100);
        f427804m = new g(null, 1, Integer.MAX_VALUE, 10000L);
        ((q0) ((co4.q) n0.c(co4.q.class))).getClass();
        nl.d0.f312535a.b(new h());
        f427810s = new ql3.b(463);
        f427811t = new int[]{27, 39, 24, 36, 27, 39, 48, 54, 33, 45, 30, 42, 33, 45, 51, 57};
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f427812u = vs4.c.a() ? Pattern.compile("^\\s*create\\s+(?:unique\\s+)?index\\s+(?:if\\s+not\\s+exists\\s+)?(\\S+)\\s+on\\s+(\\S+)\\s*\\(", 66) : null;
        f427813v = new String[]{"messagecreatetaklertimeindex", "messagecreatetaklertypetimeindex", "messagecreatetimeindex", "messageidindex", "messagemessagetalkerflagmsgseqindex", "messagemessagetalkermsgseqindex", "messagesendcreatetimeindex", "messagesvridindex", "messagetalkercreatetimeissendindex", "messagetalkeridtypeindex", "messagetalkerstatusindex", "messagetalkersvridindex", "messagetalkertypeindex"};
    }

    public f() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f427818e = vs4.c.a() ? new HashMap() : null;
    }

    public static void c(f fVar) {
        l lVar = new l(fVar);
        m2.j("MicroMsg.MMDataBase", "vacuumedSet = " + f427797f, null);
        m2.j("MicroMsg.MMDataBase", "db.getPath() = " + fVar.j(), null);
        ((t0) t0.f344539d).k(new m(fVar, lVar), 10000L, "vacuum-task");
    }

    public static boolean l(String str) {
        boolean z16 = false;
        if (!str.endsWith("EnMicroMsg.db")) {
            return false;
        }
        boolean z17 = true;
        if (!w6.k(vj0.b.f0() + "/AsyncCP.flag")) {
            int i16 = r4.G().getInt("clicfg_wcdb_async_checkpoint", 0);
            long jL = w6.l(str.concat("-wal"));
            m2.j("MicroMsg.MMDataBase", "Async value: %d, WAL size: %d", Integer.valueOf(i16), Long.valueOf(jL));
            if (i16 == 1 || (i16 == 2 && jL > 33554432)) {
                z16 = true;
            }
            z17 = z16;
        }
        m2.j("MicroMsg.MMDataBase", "Async checkpoint enabled: " + z17, null);
        return z17;
    }

    public static boolean m() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void p() {
        m2.j("MicroMsg.MMDataBase", "markCorruptIgnore, thread: " + Thread.currentThread(), null);
        f427798g.set(Boolean.TRUE);
    }

    public static void q(String str) {
        z7 z7Var;
        z7 z7Var2;
        x1 x1VarM;
        r6 r6Var = new r6(z7.a(str));
        r6 r6VarR = r6Var.r();
        String name = r6Var.getName();
        r6 r6VarR2 = r6Var.r();
        String strK = e8.k("corrupted", false, true);
        z7 z7Var3 = r6VarR2 == null ? z7.f199962i : r6VarR2.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str2 = z7Var3.f199965f;
            z7Var3 = new z7(z7Var3.f199963d, z7Var3.f199964e, str2 + '/' + strK, z7Var3.f199966g, z7Var3.f199967h);
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var3, null);
        if (z2VarO.a()) {
            z2VarO.f199952a.t(z2VarO.f199953b);
        }
        String strK2 = e8.k(name, false, true);
        if (strK2 == null || strK2.isEmpty()) {
            z7Var = z7Var3;
        } else {
            String str3 = z7Var3.f199965f;
            z7Var = new z7(z7Var3.f199963d, z7Var3.f199964e, str3 + '/' + strK2, z7Var3.f199966g, z7Var3.f199967h);
        }
        long jZ = r6Var.z();
        z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
        long j16 = 0;
        if (z2VarO2.a() && (x1VarM = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        long jY = r6Var.y();
        try {
            jY = Math.min(Os.stat(str).st_atime * 1000, jY);
        } catch (ErrnoException e16) {
            m2.e("MicroMsg.MMDataBase", "Cannot get access time: %s", e16);
        }
        String[] strArr = {"", "-journal", "-wal", ".ini", ".sm", ".li"};
        if (jZ < j16 && jZ < 8388608 && System.currentTimeMillis() - jY < 259200000) {
            m2.e("MicroMsg.MMDataBase", "Repeated corruption detected, delete corrupted. baseSize: %d, targetSize: %d, createTime: %d", Long.valueOf(jZ), Long.valueOf(j16), Long.valueOf(jY));
            for (int i16 = 0; i16 < 6; i16++) {
                String strK3 = e8.k(name + strArr[i16], false, true);
                z7 z7Var4 = r6VarR == null ? z7.f199962i : r6VarR.f199852d;
                if (strK3 != null && !strK3.isEmpty()) {
                    String str4 = z7Var4.f199965f;
                    z7Var4 = new z7(z7Var4.f199963d, z7Var4.f199964e, str4 + '/' + strK3, z7Var4.f199966g, z7Var4.f199967h);
                }
                AccessControlFileSystem.c(3, z7Var4);
                z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7Var4, null);
                if (z2VarO3.a()) {
                    z2VarO3.f199952a.e(z2VarO3.f199953b);
                }
                AccessControlFileSystem.e(3);
            }
            return;
        }
        m2.j("MicroMsg.MMDataBase", "Not repeated corruption, move and backup. baseSize: %d, targetSize: %d", Long.valueOf(jZ), Long.valueOf(j16));
        int i17 = 0;
        for (int i18 = 6; i17 < i18; i18 = 6) {
            String str5 = strArr[i17];
            String strK4 = e8.k(name + str5, false, true);
            z7 z7Var5 = r6VarR == null ? z7.f199962i : r6VarR.f199852d;
            if (strK4 != null && !strK4.isEmpty()) {
                String str6 = z7Var5.f199965f;
                z7Var5 = new z7(z7Var5.f199963d, z7Var5.f199964e, str6 + '/' + strK4, z7Var5.f199966g, z7Var5.f199967h);
            }
            AccessControlFileSystem.c(9, z7Var5);
            String strK5 = e8.k(name + str5, false, true);
            if (strK5 == null || strK5.isEmpty()) {
                z7Var2 = z7Var3;
            } else {
                String str7 = z7Var3.f199965f;
                z7Var2 = new z7(z7Var3.f199963d, z7Var3.f199964e, str7 + '/' + strK5, z7Var3.f199966g, z7Var3.f199967h);
            }
            z2 z2VarO4 = com.tencent.mm.vfs.a3.f199467a.o(z7Var5, null);
            z2 z2VarO5 = com.tencent.mm.vfs.a3.f199467a.o(z7Var2, null);
            if (z2VarO4.a() && z2VarO5.a()) {
                try {
                    z2VarO5.f199952a.v(z2VarO5.f199953b, z2VarO4.f199952a, z2VarO4.f199953b);
                } catch (IOException unused) {
                }
            }
            AccessControlFileSystem.e(9);
            i17++;
        }
    }

    public static f r(String str, String str2, int i16, boolean z16) {
        byte[] bytes;
        SQLiteCipherSpec sQLiteCipherSpec;
        int i17;
        try {
            r6 r6Var = new r6(str + "-vfslog");
            r6 r6Var2 = new r6(str + "-vfslo1");
            if (r6Var.m() && r6Var.z() > 256) {
                r6Var.l();
            }
            if (r6Var2.m() && r6Var2.z() > 256) {
                r6Var2.l();
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.MMDataBase", th6, "", new Object[0]);
        }
        f fVar = new f();
        String str3 = x8.K0(str) ? SQLiteDatabaseConfiguration.MEMORY_DB_PATH : str;
        if (x8.K0(str2)) {
            bytes = null;
            sQLiteCipherSpec = null;
        } else {
            bytes = str2.getBytes();
            sQLiteCipherSpec = f427803l;
        }
        if (z16 && b.f427782a) {
            i17 = 805306368;
        } else {
            if (!b.f427782a) {
                w6.h(str + "-shm");
            }
            i17 = 268435456;
        }
        int i18 = i17;
        try {
            if (str3.endsWith("EnMicroMsg.db")) {
                fVar.f427814a = SQLiteDatabase.openDatabase(str3, bytes, sQLiteCipherSpec, null, i18, fVar, 32);
            } else {
                fVar.f427814a = SQLiteDatabase.openDatabase(str3, bytes, sQLiteCipherSpec, null, i18, fVar);
            }
            fVar.f427814a.setTraceCallback(fVar);
            if (l(str)) {
                fVar.f427814a.setCheckpointCallback(f427804m);
                m2.j("MicroMsg.MMDataBase", "Enable async checkpointer for DB: " + fVar.j(), null);
            }
            ((ConcurrentHashMap) f427799h).put(fVar.j(), fVar);
            c(fVar);
            if (fVar.f427814a == null) {
                return null;
            }
            return fVar;
        } catch (SQLiteException e16) {
            ql3.f fVar2 = ql3.f.INSTANCE;
            StringBuilder sb6 = new StringBuilder("DB (");
            z7 z7VarA = z7.a(str3);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            sb6.append(strSubstring);
            sb6.append(") can't open: ");
            sb6.append(c4.c(e16));
            fVar2.i("DBCantOpen", sb6.toString(), null);
            throw e16;
        }
    }

    public static f s(String str, boolean z16) {
        int i16;
        f fVar = new f();
        if (str == null || str.length() == 0) {
            SQLiteDatabase sQLiteDatabaseCreate = SQLiteDatabase.create(null);
            fVar.f427815b = sQLiteDatabaseCreate;
            if (sQLiteDatabaseCreate == null) {
                return null;
            }
            return fVar;
        }
        if (z16 && b.f427782a) {
            i16 = 805306368;
        } else {
            if (!b.f427782a) {
                w6.h(str.concat("-shm"));
            }
            i16 = 268435456;
        }
        try {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, null, i16, fVar);
            fVar.f427815b = sQLiteDatabaseOpenDatabase;
            sQLiteDatabaseOpenDatabase.setTraceCallback(fVar);
            if (l(str)) {
                fVar.f427815b.setCheckpointCallback(f427804m);
                m2.j("MicroMsg.MMDataBase", "Enable async checkpointer for DB: " + fVar.j(), null);
            }
            ((ConcurrentHashMap) f427800i).put(fVar.j(), fVar);
            c(fVar);
            if (fVar.f427815b == null) {
                return null;
            }
            return fVar;
        } catch (SQLiteException e16) {
            ql3.f fVar2 = ql3.f.INSTANCE;
            StringBuilder sb6 = new StringBuilder("DB (");
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            sb6.append(strSubstring);
            sb6.append(") can't open: ");
            boolean z17 = x8.f182599a;
            sb6.append(c4.c(e16));
            fVar2.i("DBCantOpen", sb6.toString(), null);
            throw e16;
        }
    }

    public static void u() {
        m2.j("MicroMsg.MMDataBase", "removeCorruptIgnore, thread: " + Thread.currentThread(), null);
        f427798g.remove();
    }

    public void a() {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f427815b;
        }
        if (m()) {
            f427805n.a(sQLiteDatabase, 32769, "BEGIN TRANSACTION;");
        }
        try {
            sQLiteDatabase.beginTransaction();
        } catch (Exception e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
        }
    }

    public void b() {
        try {
            SQLiteDatabase sQLiteDatabase = this.f427814a;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.f427814a.close();
                this.f427814a = null;
            }
            SQLiteDatabase sQLiteDatabase2 = this.f427815b;
            if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                this.f427815b.close();
                this.f427815b = null;
            }
            f427799h.remove(j());
            f427800i.remove(j());
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MMDataBase", "exception:%s", c4.c(e16));
        }
    }

    public void d() {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f427815b;
        }
        if (m()) {
            f427805n.a(sQLiteDatabase, 32769, "COMMIT;");
        }
        try {
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Exception e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
        }
    }

    public void e(String str) {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f427815b;
        }
        if (m()) {
            f427805n.a(sQLiteDatabase, 32769, str);
        }
        sQLiteDatabase.execSQL(str);
    }

    public long f() {
        x1 x1VarM;
        z7 z7VarA = z7.a(j());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            return x1VarM.f199919c;
        }
        return 0L;
    }

    public long g() {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f427815b;
        }
        long j16 = -1;
        if (sQLiteDatabase == null) {
            m2.e("MicroMsg.MMDataBase", "getFreeListSize db is null", null);
            return -1L;
        }
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA freelist_count", null);
            while (cursorRawQuery.moveToNext()) {
                j16 = cursorRawQuery.getLong(0);
            }
            cursorRawQuery.close();
            m2.j("MicroMsg.MMDataBase", "getFreeListCount, count = " + j16, null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.MMDataBase", "getFreeListSize error, t = " + th6.getMessage(), null);
        }
        return j16 * i();
    }

    public final String h(String str, String str2) {
        boolean z16 = false;
        for (String str3 : str.split(" ")) {
            String strTrim = str3.trim();
            if (z16 && !strTrim.isEmpty()) {
                return str3;
            }
            if (strTrim.equalsIgnoreCase(str2)) {
                z16 = true;
            }
        }
        return "";
    }

    public long i() {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f427815b;
        }
        if (sQLiteDatabase == null) {
            return -1L;
        }
        try {
            return sQLiteDatabase.getPageSize();
        } catch (Throwable th6) {
            m2.e("MicroMsg.MMDataBase", "getPageSize error : " + th6.getMessage(), null);
            return -1L;
        }
    }

    public String j() {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.getPath();
        }
        SQLiteDatabase sQLiteDatabase2 = this.f427815b;
        return sQLiteDatabase2 != null ? sQLiteDatabase2.getPath() : "";
    }

    public final String k() {
        SharedPreferences sharedPreferences = f427801j;
        int i16 = sharedPreferences.getInt("acp", 100);
        return String.format("flags: 0x%04x\nacp: %d / %d", Integer.valueOf(sharedPreferences.getInt("flags", 0)), Integer.valueOf(i16 >>> 16), Integer.valueOf(i16 & 65535));
    }

    public boolean n() {
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.isOpen();
        }
        SQLiteDatabase sQLiteDatabase2 = this.f427815b;
        if (sQLiteDatabase2 != null) {
            return sQLiteDatabase2.isOpen();
        }
        return false;
    }

    public boolean o() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            StatFs statFs2 = new StatFs(vj0.b.f0());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes();
            long jF = f();
            m2.j("MicroMsg.MMDataBase", "dataFreeSpace = " + availableBytes + ", sdcardFreeSpace = " + availableBytes2 + ", dbFileSize = " + jF, null);
            long j16 = jF * 2;
            return availableBytes > j16 && availableBytes2 > j16;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onConnectionObtained(SQLiteDatabase sQLiteDatabase, String str, long j16, boolean z16) {
        if (sQLiteDatabase.getPath().endsWith("EnMicroMsg.db")) {
            int i16 = f427811t[(sQLiteDatabase.isWriteAheadLoggingEnabled() ? 2 : 0) + (sQLiteDatabase.getAsyncCheckpointEnabled() ? 4 : 0) + (z16 ? 8 : 0) + 1];
            f427810s.b(i16 + 1, i16 + 2, (int) j16);
        }
        if (m()) {
            f427805n.a(sQLiteDatabase, (z16 ? 32768 : 0) | 3, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onConnectionPoolBusy(SQLiteDatabase sQLiteDatabase, String str, long j16, boolean z16, List list, List list2) {
        String str2;
        if (vs4.c.f385908d) {
            return;
        }
        int i16 = 0;
        if (m()) {
            f427805n.a(sQLiteDatabase, (z16 ? 32768 : 0) | 2, str);
        }
        z7 z7VarA = z7.a(sQLiteDatabase.getPath());
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder(2048);
        sb6.append(strSubstring);
        sb6.append("\n");
        char c16 = '\n';
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SQLiteTrace.TraceInfo traceInfo = (SQLiteTrace.TraceInfo) it.next();
                sb6.append("[RUNNING] ");
                sb6.append((String) traceInfo.info);
                sb6.append('\n');
            }
            sb6.append('\n');
        }
        String str4 = "  at ";
        if (list2 != null && !list2.isEmpty()) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                SQLiteTrace.TraceInfo traceInfo2 = (SQLiteTrace.TraceInfo) it5.next();
                sb6.append("[TRANSACTION]\n");
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) traceInfo2.info;
                int length = stackTraceElementArr.length;
                for (int i17 = i16; i17 < length; i17++) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i17];
                    sb6.append("  at ");
                    sb6.append(stackTraceElement.toString());
                    sb6.append('\n');
                }
                sb6.append('\n');
                i16 = 0;
            }
        }
        String string = sb6.toString();
        if (this.f427817d.equals(string)) {
            return;
        }
        m2.s("MicroMsg.MMDataBase", "Database connection pool busy: " + strSubstring, null);
        m2.s("MicroMsg.MMDataBase", "[REQUEST primary: " + z16 + "] " + str, null);
        if (list == null || list.isEmpty()) {
            str2 = "  at ";
        } else {
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                SQLiteTrace.TraceInfo traceInfo3 = (SQLiteTrace.TraceInfo) it6.next();
                m2.s("MicroMsg.MMDataBase", "[RUNNING tid: %d (%d ms)] %s", Integer.valueOf(traceInfo3.tid), Long.valueOf(jCurrentTimeMillis - traceInfo3.time), traceInfo3.info);
                str4 = str4;
                c16 = '\n';
            }
            str2 = str4;
            sb6.append(c16);
        }
        if (list2 != null && !list2.isEmpty()) {
            Iterator it7 = list2.iterator();
            while (it7.hasNext()) {
                SQLiteTrace.TraceInfo traceInfo4 = (SQLiteTrace.TraceInfo) it7.next();
                sb6.setLength(0);
                sb6.append(String.format("[TRANSACTION tid: %d (%d ms)]\n", Integer.valueOf(traceInfo4.tid), Long.valueOf(jCurrentTimeMillis - traceInfo4.time)));
                StackTraceElement[] stackTraceElementArr2 = (StackTraceElement[]) traceInfo4.info;
                int length2 = stackTraceElementArr2.length;
                int i18 = 0;
                while (i18 < length2) {
                    StackTraceElement stackTraceElement2 = stackTraceElementArr2[i18];
                    sb6.append(str2);
                    sb6.append(stackTraceElement2.toString());
                    sb6.append('\n');
                    i18++;
                    it7 = it7;
                }
                sb6.append('\n');
                m2.s("MicroMsg.MMDataBase", sb6.toString(), null);
                str2 = str2;
                it7 = it7;
            }
        }
        sb6.setLength(0);
        sQLiteDatabase.dump(new i(this, sb6), false);
        String string2 = sb6.toString();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("SQL", str);
        linkedHashMap.put("dump", string2);
        linkedHashMap.put("settings", k());
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.i("DBPoolBusy", string, linkedHashMap);
        this.f427817d = string;
        fVar.idkeyStat(463L, 6L, 1L, false);
        try {
            StringBuilder sb7 = new StringBuilder();
            if (list == null) {
                return;
            }
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                sb7.append(((String) ((SQLiteTrace.TraceInfo) it8.next()).info) + "\n");
            }
            vs4.c.f385911g = sb7.toString();
            boolean z17 = com.tencent.mm.app.x.INSTANCE.f51246n;
            boolean zM = m();
            ql3.f fVar2 = ql3.f.INSTANCE;
            Object[] objArr = new Object[7];
            objArr[0] = str;
            objArr[1] = Long.valueOf(j16);
            objArr[2] = Integer.valueOf(z16 ? 1 : 0);
            objArr[3] = sb7.toString();
            objArr[4] = Integer.valueOf(z17 ? 1 : 0);
            objArr[5] = Integer.valueOf(zM ? 1 : 0);
            objArr[6] = strSubstring;
            fVar2.c(20584, objArr);
        } catch (Throwable th6) {
            m2.e("MicroMsg.MMDataBase", "report db busy failed = " + th6.getMessage(), null);
        }
    }

    @Override // com.tencent.wcdb.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase) throws ExecutionException, InterruptedException {
        final Throwable lastCorruptionException;
        if (Boolean.TRUE.equals(f427798g.get())) {
            m2.j("MicroMsg.MMDataBase", "needIgnoreCorrupt, thread: " + Thread.currentThread(), null);
            return;
        }
        boolean zIsOpen = sQLiteDatabase.isOpen();
        String path = sQLiteDatabase.getPath();
        m2.e("MicroMsg.MMDataBase", "Database corrupted, isOpen: %s, path: %s", Boolean.toString(zIsOpen), path);
        List<Pair<String, String>> attachedDbs = sQLiteDatabase.getAttachedDbs();
        if (zIsOpen) {
            if (!this.f427816c) {
                this.f427816c = true;
            }
            try {
                ql3.f.INSTANCE.idkeyStat(181L, !sQLiteDatabase.isWriteAheadLoggingEnabled() ? 42 : sQLiteDatabase.getAsyncCheckpointEnabled() ? 43 : 41, 1L, true);
                v(sQLiteDatabase);
                sQLiteDatabase.close();
                if (attachedDbs == null) {
                    q(path);
                } else {
                    Iterator<Pair<String, String>> it = attachedDbs.iterator();
                    while (it.hasNext()) {
                        q((String) it.next().second);
                    }
                }
                if (path.contains("EnMicroMsg.db") && (lastCorruptionException = SQLiteDebug.getLastCorruptionException()) != null) {
                    m2.n("MicroMsg.MMDataBase", lastCorruptionException, "Database corrupted, force crash.", new Object[0]);
                    ((t0) t0.f344539d).l(new Callable() { // from class: xu4.f$$a
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Throwable th6 = lastCorruptionException;
                            if (th6 instanceof RuntimeException) {
                                throw ((RuntimeException) th6);
                            }
                            throw new RuntimeException(th6);
                        }
                    }, 1500L).get();
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onDatabaseCorrupted(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // com.tencent.wcdb.database.SQLiteTrace
    public void onSQLExecuted(SQLiteDatabase sQLiteDatabase, String str, int i16, long j16) {
        String str2;
        if (str == null) {
            return;
        }
        if (sQLiteDatabase.getPath().endsWith("EnMicroMsg.db")) {
            int i17 = f427811t[(sQLiteDatabase.isWriteAheadLoggingEnabled() ? 2 : 0) + (sQLiteDatabase.getAsyncCheckpointEnabled() ? 4 : 0) + (i16 != 1 ? 8 : 0)];
            f427810s.b(i17 + 1, i17 + 2, (int) j16);
        }
        SQLiteTrace sQLiteTrace = f427808q;
        if (sQLiteTrace != null) {
            sQLiteTrace.onSQLExecuted(sQLiteDatabase, str, i16, j16);
        }
        if (m()) {
            o oVar = f427805n;
            synchronized (oVar) {
                oVar.f427835b = 0;
                oVar.f427837d = 0L;
            }
        }
        if (this.f427818e != null && i16 == 8) {
            Matcher matcher = f427812u.matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                synchronized (this.f427818e) {
                    str2 = (String) this.f427818e.put(strGroup, str);
                    if (str2 == null || str2.equals(str)) {
                        str2 = null;
                    } else {
                        this.f427818e.put(strGroup, str2);
                    }
                }
                if (str2 != null) {
                    throw new AssertionError(String.format("Duplicated index created: %s, SQL: %s, existing: %s", strGroup, str, str2));
                }
                if (strGroup2.equalsIgnoreCase(StateEvent.Name.MESSAGE) && Arrays.binarySearch(f427813v, strGroup.toLowerCase(Locale.ENGLISH)) < 0) {
                    throw new AssertionError(String.format("New index for message table found: %s, SQL: %s", strGroup, str));
                }
            }
        }
        if (f427809r != null && sQLiteDatabase.getPath().endsWith("SnsMicroMsg.db")) {
            f427809r.onSQLExecuted(sQLiteDatabase, str, i16, j16);
        }
        if (j16 >= 2000) {
            int i18 = Looper.getMainLooper() == Looper.myLooper() ? 1 : 0;
            if (i18 == 1) {
                w(str, sQLiteDatabase.getPath(), j16, i18, i16, 1);
            } else if (j16 >= 10000) {
                w(str, sQLiteDatabase.getPath(), j16, i18, i16, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.database.Cursor t(java.lang.String r9, java.lang.String[] r10, int r11, boolean r12) {
        /*
            r8 = this;
            com.tencent.wcdb.database.SQLiteDatabase r0 = r8.f427814a
            if (r0 == 0) goto L5
            goto L7
        L5:
            com.tencent.wcdb.database.SQLiteDatabase r0 = r8.f427815b
        L7:
            r1 = r0
            int r0 = xu4.f.f427802k
            r2 = 2
            r0 = r0 & r2
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L12
            r0 = r4
            goto L13
        L12:
            r0 = r3
        L13:
            r7 = 4
            r5 = 0
            if (r11 != r7) goto L1b
            com.tencent.wcdb.database.SQLiteDatabase$CursorFactory r0 = yu4.k.f439817r
        L19:
            r2 = r0
            goto L3a
        L1b:
            r6 = 100
            if (r11 != r6) goto L22
            com.tencent.wcdb.database.SQLiteDatabase$CursorFactory r0 = com.tencent.wcdb.database.SQLiteDirectCursor.FACTORY
            goto L19
        L22:
            boolean r6 = vs4.c.a()
            if (r6 != 0) goto L2d
            if (r0 == 0) goto L2b
            goto L2d
        L2b:
            r2 = r5
            goto L3a
        L2d:
            if (r11 == 0) goto L2b
            if (r11 == r4) goto L37
            if (r11 == r2) goto L34
            goto L2b
        L34:
            com.tencent.wcdb.database.SQLiteDatabase$CursorFactory r0 = com.tencent.wcdb.database.SQLiteDirectCursor.FACTORY
            goto L19
        L37:
            com.tencent.wcdb.database.SQLiteDatabase$CursorFactory r0 = com.tencent.wcdb.database.SQLiteCursor.FACTORY
            goto L19
        L3a:
            boolean r0 = m()
            if (r0 == 0) goto L55
            int r0 = com.tencent.wcdb.DatabaseUtils.getSqlStatementType(r9)
            if (r0 != r4) goto L48
            r0 = r4
            goto L49
        L48:
            r0 = r3
        L49:
            if (r0 == 0) goto L4e
            r3 = 32768(0x8000, float:4.5918E-41)
        L4e:
            r0 = r3 | 1
            xu4.o r3 = xu4.f.f427805n
            r3.a(r1, r0, r9)
        L55:
            if (r12 == 0) goto L74
            com.tencent.wcdb.support.CancellationSignal r12 = new com.tencent.wcdb.support.CancellationSignal
            r12.<init>()
            r5 = 0
            r3 = r9
            r4 = r10
            r6 = r12
            com.tencent.wcdb.Cursor r10 = r1.rawQueryWithFactory(r2, r3, r4, r5, r6)
            if (r11 == 0) goto L6e
            if (r11 == r7) goto L6e
            xu4.p r11 = new xu4.p
            r11.<init>(r10, r9, r12)
            goto L73
        L6e:
            xu4.n r11 = new xu4.n
            r11.<init>(r10, r12)
        L73:
            return r11
        L74:
            com.tencent.wcdb.Cursor r10 = r1.rawQueryWithFactory(r2, r9, r10, r5)
            if (r11 == 0) goto L82
            if (r11 == r7) goto L82
            xu4.q r11 = new xu4.q
            r11.<init>(r10, r9)
            r10 = r11
        L82:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: xu4.f.t(java.lang.String, java.lang.String[], int, boolean):android.database.Cursor");
    }

    public final void v(SQLiteDatabase sQLiteDatabase) {
        int lastErrorLine = SQLiteDebug.getLastErrorLine();
        String strK = k();
        z7 z7VarA = z7.a(sQLiteDatabase.getPath());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK2 = e8.k(str, false, false);
            if (!str.equals(strK2)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK2, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        ql3.f.INSTANCE.c(22323, strSubstring, Integer.valueOf(f427801j.getInt("flags", 0)), strK, 0, Integer.valueOf(lastErrorLine), Build.FINGERPRINT);
    }

    public final void w(String str, String str2, long j16, int i16, int i17, int i18) {
        String strH;
        if (str.startsWith("select") || str.startsWith("SELECT") || str.startsWith("delete") || str.startsWith("DELETE")) {
            strH = h(str, "from");
        } else if (str.startsWith("update") || str.startsWith("UPDATE")) {
            strH = h(str, "update");
        } else if (str.startsWith("insert") || str.startsWith("INSERT")) {
            strH = h(str, "into");
            if (strH.contains("(")) {
                strH = strH.substring(strH.indexOf("(") + 1);
            }
        } else {
            strH = "";
        }
        ql3.f.INSTANCE.c(22631, str2, str, "", "", Long.valueOf(j16), com.tencent.mm.app.z.f51272c, Integer.valueOf(i16), str2.substring(str2.lastIndexOf("/") + 1), strH, com.tencent.mm.app.x.l(), Integer.valueOf(i17), Integer.valueOf(com.tencent.mm.app.x.INSTANCE.f51246n ? 1 : 0), Integer.valueOf(i18), Thread.currentThread().getName());
    }

    public synchronized boolean x() {
        m2.j("MicroMsg.MMDataBase", "vacuum, dbPath = " + j(), null);
        if (f427806o) {
            m2.j("MicroMsg.MMDataBase", "isVacuuming", null);
            return false;
        }
        if (!o()) {
            m2.e("MicroMsg.MMDataBase", "isStorageAvailableSatisfyVacuum = false", null);
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f427815b;
        }
        if (sQLiteDatabase == null) {
            m2.e("MicroMsg.MMDataBase", "getFreeListSize db is null", null);
            return false;
        }
        f427806o = true;
        m2.j("MicroMsg.MMDataBase", "Vacuum Start", null);
        try {
            sQLiteDatabase.execSQL("vacuum");
            f427806o = false;
            m2.j("MicroMsg.MMDataBase", "Vacuum Done", null);
            return true;
        } catch (Throwable th6) {
            try {
                m2.e("MicroMsg.MMDataBase", "vacuum error, t = " + th6.getMessage(), null);
                return false;
            } finally {
                f427806o = false;
            }
        }
    }
}
