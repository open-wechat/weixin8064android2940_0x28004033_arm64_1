package ag1;

import android.database.Cursor;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BackupResetAccUinEvent;
import com.tencent.mm.autogen.events.CleanWxFileIndexEvent;
import com.tencent.mm.autogen.events.ShouldRescanMessagesEvent;
import com.tencent.mm.autogen.mmdata.rpt.BackupReportErrorStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;
import nt0.n8;
import r53.i3;
import rd5.t0;
import rg0.j1;
import v55.s0;
import wq4.gc;
import wq4.oh5;
import wq4.rt4;

/* loaded from: classes7.dex */
public class x {
    public static boolean B = false;
    public static int C = 8;
    public static final boolean D = qy1.d.g().l("clicfg_backup_recover_merge_optimize", false, true, true);
    public static final boolean E = qy1.d.g().l("clicfg_backup_recover_merge_mem_strictly", false, true, true);
    public static final boolean F = qy1.d.g().l("clicfg_backup_recover_merge_mem_loosely", false, true, true);
    public static final boolean G;
    public int A;

    /* renamed from: a, reason: collision with root package name */
    public boolean f3106a;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f3109d;

    /* renamed from: f, reason: collision with root package name */
    public final int f3111f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3112g;

    /* renamed from: h, reason: collision with root package name */
    public volatile long f3113h;

    /* renamed from: j, reason: collision with root package name */
    public final zf1.f f3115j;

    /* renamed from: k, reason: collision with root package name */
    public final int f3116k;

    /* renamed from: m, reason: collision with root package name */
    public zf1.e f3118m;

    /* renamed from: o, reason: collision with root package name */
    public final r4 f3120o;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f3122q;

    /* renamed from: t, reason: collision with root package name */
    public ExecutorService f3125t;

    /* renamed from: z, reason: collision with root package name */
    public boolean f3131z;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f3107b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3108c = false;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f3110e = new HashSet();

    /* renamed from: i, reason: collision with root package name */
    public final Object f3114i = new Object();

    /* renamed from: l, reason: collision with root package name */
    public long f3117l = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f3119n = 0;

    /* renamed from: p, reason: collision with root package name */
    public final BackupReportErrorStruct f3121p = new BackupReportErrorStruct();

    /* renamed from: r, reason: collision with root package name */
    public long f3123r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final Map f3124s = new ConcurrentHashMap();

    /* renamed from: u, reason: collision with root package name */
    public final ConcurrentSkipListSet f3126u = new ConcurrentSkipListSet();

    /* renamed from: v, reason: collision with root package name */
    public final ConcurrentSkipListSet f3127v = new ConcurrentSkipListSet();

    /* renamed from: w, reason: collision with root package name */
    public final ConcurrentSkipListSet f3128w = new ConcurrentSkipListSet();

    /* renamed from: x, reason: collision with root package name */
    public final ConcurrentHashMap f3129x = new ConcurrentHashMap();

    /* renamed from: y, reason: collision with root package name */
    public long f3130y = 0;

    static {
        qy1.d.g().l("clicfg_backup_recover_merge_complement_media", false, true, true);
        G = qy1.d.g().l("clicfg_backup_recover_avoid_same_message", false, true, true);
    }

    public x(zf1.f fVar, int i16, zf1.e eVar, int i17, boolean z16, LinkedList linkedList, LinkedList linkedList2) {
        com.tencent.mm.storage.o oVarI = n8.b().i();
        oVarI.getClass();
        HashMap map = new HashMap();
        Cursor all = oVarI.getAll();
        if (all == null) {
            m2.e("MicroMsg.BackupRecoverMsgListDataIdStorage", "getAllData failed.", null);
        } else {
            while (all.moveToNext()) {
                com.tencent.mm.storage.n nVar = new com.tencent.mm.storage.n();
                nVar.convertFrom(all);
                map.put(nVar.field_msgListDataId, nVar.field_sessionName);
            }
            all.close();
        }
        this.f3109d = map;
        this.f3115j = fVar;
        this.f3116k = i16;
        this.f3118m = eVar;
        this.f3111f = i17;
        B = z16;
        this.f3112g = DatabaseUtils.longForQuery(n8.b().i().f183655d.r(), "SELECT COUNT(*) FROM BackupRecoverMsgListDataId", null);
        HashMap map2 = new HashMap();
        Iterator it = linkedList2.iterator();
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            String str = (String) it5.next();
            if (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                jLongValue = jLongValue == 0 ? Long.MIN_VALUE : jLongValue;
                if (!it.hasNext()) {
                    break;
                }
                long jLongValue2 = ((Long) it.next()).longValue();
                map2.put(str, new Pair(Long.valueOf(jLongValue), Long.valueOf(jLongValue2 == 0 ? Database.DictDefaultMatchValue : jLongValue2)));
            }
        }
        this.f3122q = map2;
        this.f3110e.clear();
        this.f3113h = 0L;
        this.f3120o = r4.H("MMKV_BACKUP");
        m2.j("MicroMsg.BackupRecoverMerger", "BackupRecoverMerger, msgListDataIdHashMap[%d], backupMode[%d], totalMsgList[%d], totalSession[%d], isQuickBackup[%b]", Integer.valueOf(this.f3109d.size()), Integer.valueOf(i16), Long.valueOf(this.f3112g), Integer.valueOf(i17), Boolean.valueOf(z16));
    }

    public static void a(x xVar, boolean z16, int i16) {
        int i17 = xVar.f3119n;
        if (i17 == 1 || i17 == 0) {
            if (i17 == 1) {
                xVar.c();
            }
            xVar.f3119n = 2;
            if (z16) {
                int i18 = xVar.f3116k;
                if (i18 == 1) {
                    n8.b().q().x(y2.USERINFO_BACKUP_PC_MERGERING_BOOLEAN, Boolean.FALSE);
                } else if (i18 == 2) {
                    n8.b().q().x(y2.USERINFO_BACKUP_MOVE_MERGERING_BOOLEAN, Boolean.FALSE);
                }
                ((t0) t0.f344539d).g(new w(xVar));
            }
            m2.j("MicroMsg.BackupRecoverMerger", "cancel and restart sync", null);
            if (i16 != 0) {
                xVar.f3115j.e().f444539a = i16;
                boolean z17 = x8.f182599a;
                xVar.i(i16);
            }
            xVar.f3119n = 0;
            synchronized (xVar) {
                xVar.f3108c = false;
            }
            int i19 = xVar.f3120o.getInt("MMKV_BACKUP_TRY_TIME", 0);
            xVar.f3120o.x("MMKV_BACKUP_TRY_TIME", i19 > 0 ? i19 - 1 : 0);
            xVar.f3120o.C("MMKV_BACKUP_NEED_REPORT", false);
            xVar.f3120o.A("MMKV_BACKUP_ERROR_CACHE", "");
            xVar.f3115j.g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fb A[PHI: r13 r15 r21 r32
  0x01fb: PHI (r13v5 java.util.ArrayList) = (r13v4 java.util.ArrayList), (r13v9 java.util.ArrayList), (r13v9 java.util.ArrayList), (r13v9 java.util.ArrayList) binds: [B:108:0x01f0, B:90:0x019e, B:97:0x01d1, B:98:0x01d3] A[DONT_GENERATE, DONT_INLINE]
  0x01fb: PHI (r15v3 wq4.gc) = (r15v2 wq4.gc), (r15v6 wq4.gc), (r15v6 wq4.gc), (r15v6 wq4.gc) binds: [B:108:0x01f0, B:90:0x019e, B:97:0x01d1, B:98:0x01d3] A[DONT_GENERATE, DONT_INLINE]
  0x01fb: PHI (r21v4 wq4.hc) = (r21v3 wq4.hc), (r21v7 wq4.hc), (r21v7 wq4.hc), (r21v7 wq4.hc) binds: [B:108:0x01f0, B:90:0x019e, B:97:0x01d1, B:98:0x01d3] A[DONT_GENERATE, DONT_INLINE]
  0x01fb: PHI (r32v5 java.lang.String) = (r32v4 java.lang.String), (r32v7 java.lang.String), (r32v7 java.lang.String), (r32v7 java.lang.String) binds: [B:108:0x01f0, B:90:0x019e, B:97:0x01d1, B:98:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02cf A[Catch: all -> 0x02d5, TryCatch #4 {all -> 0x02d5, blocks: (B:116:0x0218, B:117:0x0230, B:119:0x0236, B:121:0x0248, B:123:0x0258, B:124:0x0260, B:150:0x02c8, B:152:0x02cf, B:157:0x02dd, B:159:0x02e7, B:161:0x02eb, B:163:0x02f1, B:167:0x0317, B:170:0x0335, B:172:0x034d, B:174:0x036d, B:207:0x043f, B:209:0x0466, B:185:0x03a3, B:187:0x03b7, B:189:0x03c3, B:190:0x03c8, B:191:0x03c9, B:193:0x03d1, B:195:0x03df, B:197:0x03ed, B:199:0x03f9, B:201:0x0401, B:202:0x041a, B:203:0x042f, B:204:0x0434, B:205:0x0435, B:125:0x026e, B:133:0x0284, B:135:0x0290, B:138:0x0299, B:139:0x029f, B:144:0x02ad, B:146:0x02b9, B:149:0x02c3, B:211:0x047a, B:164:0x02f7), top: B:246:0x0218, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(ag1.x r31, java.lang.String r32, java.util.Map r33, android.util.Pair r34, java.lang.String r35, com.tencent.mm.pointers.PString r36, com.tencent.mm.pointers.PBool r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ag1.x.b(ag1.x, java.lang.String, java.util.Map, android.util.Pair, java.lang.String, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PBool):int");
    }

    public void c() {
        m2.j("MicroMsg.BackupRecoverMerger", "backupFinishMerge", null);
        new CleanWxFileIndexEvent().e();
        new BackupResetAccUinEvent().e();
        ig1.c cVarD = ig1.f.f().d();
        cVarD.f269887b.post(new ig1.a(cVarD));
        ((k8) n8.b().v()).Hb();
        new ShouldRescanMessagesEvent().e();
        vs4.c.f385908d = false;
        x8.f182599a = false;
        we3.n nVar = (we3.n) ((xe3.e) n0.c(xe3.e.class));
        nVar.getClass();
        ((u1) ((i3) j1.s(i3.class))).Ka().s0(nVar.C, null);
        com.tencent.mm.plugin.wear.model.u uVarGa = com.tencent.mm.plugin.wear.model.g.ga();
        uVarGa.getClass();
        ((k8) n8.b().v()).s0(uVarGa.f171428l, null);
        dg1.c.f211102d.clear();
        this.f3126u.clear();
        this.f3127v.clear();
        this.f3128w.clear();
        this.f3129x.clear();
        if (G && this.f3130y > 0) {
            ql3.f.INSTANCE.c(21019, 0, Long.valueOf(this.f3130y), Integer.valueOf(TAVPlayer.VIDEO_PLAYER_HEIGHT), "existMsgSvrIdSet_finish");
        }
        ExecutorService executorService = this.f3125t;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    public void d(boolean z16, int i16) {
        synchronized (this.f3114i) {
            m2.j("MicroMsg.BackupRecoverMerger", "cancel, needClearContinueRecoverData[%b], mergeState[%d], updateState[%d]", Boolean.valueOf(z16), Integer.valueOf(this.f3119n), Integer.valueOf(i16));
            this.f3106a = true;
        }
        if (G && this.f3130y > 0) {
            ql3.f.INSTANCE.c(21019, 0, Long.valueOf(this.f3130y), Integer.valueOf(TAVPlayer.VIDEO_PLAYER_HEIGHT), "existMsgSvrIdSet_cancel");
        }
        this.f3131z = z16;
        this.A = i16;
        ((com.tencent.mm.booter.notification.x) n8.f()).j(false);
        this.f3115j.g();
        this.f3118m = null;
        ExecutorService executorService = this.f3125t;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    public final gc e(String str, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        gc gcVar = (gc) list.get(0);
        rt4 rt4Var = new rt4();
        rt4Var.f409276d = str;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rt4Var.f409277e.addAll(s0.e(((gc) it.next()).f399771h.f406577d).f409277e);
        }
        rn0.q qVar = new rn0.q();
        de3.a aVar = new de3.a();
        aVar.f210580b = rt4Var;
        qVar.f(aVar);
        qVar.f347435i = 62;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        oh5 oh5Var = new oh5();
        String strT = rn0.q.t(qVar, "", null);
        oh5Var.c(strT != null ? strT : "");
        gcVar.f399771h = oh5Var;
        return gcVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f(wq4.gc r3, java.lang.String r4) {
        /*
            r2 = this;
            wq4.oh5 r0 = r3.f399769f
            java.lang.String r0 = r0.f406577d
            wq4.oh5 r3 = r3.f399770g
            java.lang.String r3 = r3.f406577d
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L2d
            ig1.f r4 = ig1.f.f()
            ig1.d r4 = r4.e()
            int r1 = r4.f269902o
            if (r1 == 0) goto L27
            s53.j0 r4 = r4.f269894g
            com.tencent.mm.storage.h9 r4 = (com.tencent.mm.storage.h9) r4
            boolean r4 = r4.s0(r0)
            if (r4 == 0) goto L25
            goto L2d
        L25:
            r4 = 0
            goto L2e
        L27:
            nt0.c r3 = new nt0.c
            r3.<init>()
            throw r3
        L2d:
            r4 = 1
        L2e:
            if (r4 == 0) goto L31
            r0 = r3
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ag1.x.f(wq4.gc, java.lang.String):java.lang.String");
    }

    public void g(boolean z16) {
        boolean z17;
        int iMin;
        synchronized (this) {
            if (this.f3108c) {
                z17 = true;
            } else {
                this.f3108c = true;
                z17 = false;
            }
        }
        if (z17) {
            m2.e("MicroMsg.BackupRecoverMerger", "Already start merge, return.", null);
            return;
        }
        m2.j("MicroMsg.BackupRecoverMerger", "startMerge", null);
        this.f3117l = 0L;
        vs4.c.f385908d = true;
        x8.f182599a = true;
        this.f3115j.f();
        ((com.tencent.mm.booter.notification.x) n8.f()).j(true);
        we3.n nVar = (we3.n) ((xe3.e) n0.c(xe3.e.class));
        nVar.getClass();
        ((u1) ((i3) j1.s(i3.class))).Ka().cb(nVar.C);
        com.tencent.mm.plugin.wear.model.u uVarGa = com.tencent.mm.plugin.wear.model.g.ga();
        uVarGa.getClass();
        ((k8) n8.b().v()).cb(uVarGa.f171428l);
        boolean z18 = D;
        HashMap map = this.f3109d;
        if (E) {
            Iterator it = map.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                String str2 = zf1.l.n(str) + str;
                long jL = w6.l(str2);
                m2.j("MicroMsg.BackupRecoverMerger", "itemPath = " + str2 + ", fileSize = " + jL, null);
                if (jL > 10485760) {
                    C = 1;
                    break;
                }
            }
            m2.j("MicroMsg.BackupRecoverMerger", "chooseRecoverMode, INSERT_THREAD_POOL_SIZE = " + C + ", duration" + (System.currentTimeMillis() - 0) + ", sOptimizeExpt = " + z18, null);
        } else if (F) {
            long jMax = 0;
            for (String str3 : map.keySet()) {
                String str4 = zf1.l.n(str3) + str3;
                long jL2 = w6.l(str4);
                m2.j("MicroMsg.BackupRecoverMerger", "itemPath = " + str4 + ", fileSize = " + jL2, null);
                jMax = Math.max(jL2, jMax);
            }
            int i16 = C;
            if (jMax > 10485760) {
                int i17 = (int) ((157286400 / jMax) / 2);
                iMin = i17 == 0 ? 1 : Math.min(i17, i16);
            } else {
                iMin = i16;
            }
            C = iMin;
            long jCurrentTimeMillis = System.currentTimeMillis() - 0;
            ql3.f.INSTANCE.c(21019, Integer.valueOf(C), Long.valueOf(jMax), 261, "maxFileSize", "", Long.valueOf(jCurrentTimeMillis));
            m2.j("MicroMsg.BackupRecoverMerger", "chooseRecoverMode, maxFileSize = " + jMax + ", duration = " + jCurrentTimeMillis + ", INSERT_THREAD_POOL_SIZE = " + C + ", sOptimizeExpt = " + z18, null);
        }
        m2.j("MicroMsg.BackupRecoverMerger", "startMerge optimize open", null);
        ((t0) t0.f344539d).h(new u(this, z16), "startMergeImplOptimize");
    }

    public final void h() {
        m2.j("MicroMsg.BackupRecoverMerger", "startMergeImplOptimizeDone", null);
        this.f3115j.e().f444550l = this.f3117l;
        this.f3115j.e().f444540b = Math.min(this.f3110e.size(), this.f3111f);
        this.f3115j.e().f444541c = this.f3111f;
        this.f3115j.e().f444542d = (int) (this.f3113h <= this.f3112g ? (this.f3113h * 100) / this.f3112g : 100L);
        i(30);
        ig1.e.a(this.f3124s, true);
        m2.j("MicroMsg.BackupRecoverMerger", "startMergeImpl buildConversation finish! transferMsgList[%d], totalMsgList[%d], transferSession[%d], totalSession[%d]", Long.valueOf(this.f3113h), Long.valueOf(this.f3112g), Integer.valueOf(this.f3110e.size()), Integer.valueOf(this.f3111f));
        if (this.f3119n != 2) {
            this.f3119n = 2;
            c();
            int i16 = this.f3116k;
            if (i16 == 1) {
                n8.b().q().x(y2.USERINFO_BACKUP_PC_MERGERING_BOOLEAN, Boolean.FALSE);
            } else if (i16 == 2) {
                n8.b().q().x(y2.USERINFO_BACKUP_MOVE_MERGERING_BOOLEAN, Boolean.FALSE);
            }
            this.f3120o.x("MMKV_BACKUP_TRY_TIME", 0);
            this.f3120o.C("MMKV_BACKUP_NEED_REPORT", false);
            this.f3120o.A("MMKV_BACKUP_ERROR_CACHE", "");
            zf1.e eVar = this.f3118m;
            if (eVar != null) {
                eVar.H();
            }
            zf1.g gVarE = this.f3115j.e();
            int size = this.f3110e.size();
            int size2 = this.f3111f;
            if (size <= size2) {
                size2 = this.f3110e.size();
            }
            gVarE.b(27, size2, this.f3111f);
            i(27);
            zf1.l.j();
            if (!zf1.l.f444561a) {
                zf1.l.l(zf1.l.p());
                zf1.l.i();
            }
            this.f3119n = 0;
            synchronized (this) {
                this.f3108c = false;
            }
            ((com.tencent.mm.booter.notification.x) n8.f()).j(false);
            this.f3115j.g();
        }
    }

    public void i(int i16) {
        zf1.e eVar = this.f3118m;
        if (eVar != null) {
            eVar.D(i16);
        }
    }
}
