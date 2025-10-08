package com.tencent.mm.plugin.report.service;

import android.util.Pair;
import com.tencent.mars.Mars;
import com.tencent.mars.Mars2;
import com.tencent.mars.smc.IDKey;
import com.tencent.mars.smc.SmcLogic;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import rg0.j1;
import tq4.lf;

/* loaded from: classes11.dex */
public enum g0 implements ql3.c {
    INSTANCE;


    /* renamed from: d */
    public int f148842d;

    /* renamed from: e */
    public final boolean f148843e;

    /* renamed from: f */
    public final boolean f148844f;

    /* renamed from: g */
    public final boolean f148845g;

    /* renamed from: h */
    public int f148846h;

    /* renamed from: i */
    public final List f148847i = new LinkedList();

    /* renamed from: m */
    public HashMap f148848m;

    /* renamed from: n */
    public int f148849n;

    /* renamed from: o */
    public int f148850o;

    /* renamed from: p */
    public long f148851p;

    /* renamed from: q */
    public volatile boolean f148852q;

    g0() {
        this.f148843e = false;
        this.f148844f = false;
        this.f148845g = false;
        if (a3.q()) {
            j0 j0Var = new j0(this);
            if (j1.h()) {
                j0Var.u();
            } else {
                m2.j("MicroMsg.MMKernel", "[+] cb %s was added to post initialized callbacks.", j0Var);
                j1.f345512n.x(j0Var);
            }
        }
        if (a3.s()) {
            this.f148843e = pg.a.f(iw1.c0.clicfg_mars2_push_isolated_report_enable, false);
            this.f148845g = pg.a.f(iw1.c0.clicfg_mars2_push_isolated_idkey_report_enable, false);
            this.f148844f = pg.a.f(iw1.c0.clicfg_mars2_push_isolated_report_disable_sos, false);
        }
    }

    public static void r(g0 g0Var) throws Throwable {
        g0Var.getClass();
        try {
            byte[] bArrO = w6.O(r6.j(a3.f181960a.getFileStreamPath("clog-settings")).t(), 0, -1);
            if (bArrO == null) {
                m2.j("MicroMsg.cLog", "Settings local file missing.", null);
                g0Var.f148852q = true;
                return;
            }
            m2.j("MicroMsg.cLog", "Load settings from local file.", null);
            g0Var.f148852q = false;
            wq4.q0 q0Var = new wq4.q0();
            q0Var.parseFrom(bArrO);
            HashMap map = new HashMap();
            Iterator it = q0Var.f407850f.iterator();
            while (it.hasNext()) {
                wq4.o0 o0Var = (wq4.o0) it.next();
                if (o0Var.f406165e != 0) {
                    long j16 = (o0Var.f406167g * KeyboardMap.kValueMask) / 1000000;
                    map.put(o0Var.f406164d, Long.valueOf(j16));
                    m2.j("MicroMsg.cLog", "Update cLog ratio: %s => %d [0x%08x]", o0Var.f406164d, Integer.valueOf(o0Var.f406167g), Long.valueOf(j16));
                }
            }
            g0Var.f148848m = map;
            int i16 = q0Var.f407848d;
            g0Var.f148849n = i16;
            g0Var.f148850o = q0Var.f407851g;
            m2.j("MicroMsg.cLog", "Update cLog version: %d / %d", Integer.valueOf(i16), Integer.valueOf(g0Var.f148850o));
        } catch (Exception e16) {
            m2.n("MicroMsg.cLog", e16, "Failed to update cLog ratio.", new Object[0]);
        }
    }

    public void B(long j16, long j17, long j18) {
        idkeyStat(j16, j17, j18, false);
    }

    public void D(final int i16, List list, final boolean z16, boolean z17) {
        String string;
        final boolean z18 = false;
        if (list == null || list.isEmpty()) {
            m2.s("MicroMsg.ReportManagerKvCheck", "vals is null, use '' as value", null);
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            int size = list.size() - 1;
            for (int i17 = 0; i17 < size; i17++) {
                sb6.append((String) list.get(i17));
                sb6.append(',');
            }
            sb6.append((String) list.get(size));
            string = sb6.toString();
        }
        final String str = string;
        if (a3.q()) {
            J(new Runnable(i16, str, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$z

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148938d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148939e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148940f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.f(this.f148938d, this.f148939e, this.f148940f, false, false);
                }
            });
        } else if (a3.s() && u()) {
            J(new Runnable(i16, str, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$a0

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148855d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148856e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148857f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.g(this.f148855d, this.f148856e, this.f148857f, false, false);
                }
            });
        } else {
            M(i16, str, false, z16, false);
        }
    }

    public void E(int i16, Object... objArr) {
        if (!rl3.a.f346852a) {
            F(i16, false, false, true, objArr);
        } else {
            boolean z16 = rl3.a.f346853b;
            F(i16, z16, z16, true, objArr);
        }
    }

    public void F(final int i16, final boolean z16, boolean z17, final boolean z18, Object... objArr) {
        final boolean z19 = false;
        final String strW = w(objArr);
        vs4.c.a();
        if (a3.q()) {
            final boolean z26 = false;
            J(new Runnable(i16, strW, z16, z26, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$x

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148930d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148931e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148932f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f148933g;

                {
                    this.f148933g = z18;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    x.f(this.f148930d, this.f148931e, this.f148932f, false, this.f148933g);
                }
            });
        } else if (a3.s() && u()) {
            J(new Runnable(i16, strW, z16, z19, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$y

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148934d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148935e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148936f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f148937g;

                {
                    this.f148937g = z18;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    x.g(this.f148934d, this.f148935e, this.f148936f, false, this.f148937g);
                }
            });
        } else {
            M(i16, strW, false, z16, z18);
        }
    }

    public void G(final int i16, final boolean z16, boolean z17, Object... objArr) {
        final String strW = w(objArr);
        vs4.c.a();
        final boolean z18 = false;
        if (a3.q()) {
            J(new Runnable(i16, strW, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$m

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148893d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148894e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148895f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.f(this.f148893d, this.f148894e, this.f148895f, false, false);
                }
            });
        } else if (a3.s()) {
            J(new Runnable(i16, strW, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$n

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148896d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148897e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148898f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.g(this.f148896d, this.f148897e, this.f148898f, false, true);
                }
            });
        } else {
            M(i16, strW, false, z16, false);
        }
    }

    public boolean H(final int i16, com.tencent.mm.protobuf.f fVar, final boolean z16, boolean z17) throws IllegalAccessException, IllegalArgumentException {
        final boolean z18 = false;
        try {
            fVar.getClass().getField("import_ds_").setInt(fVar, Integer.MAX_VALUE);
            boolean z19 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis / 86400 != 0) {
                try {
                    this.f148846h = x8.O(new SimpleDateFormat("yyyyMMdd").format(new Date()), 0);
                } catch (Exception unused) {
                }
            }
            fVar.getClass().getField("ds_").setInt(fVar, this.f148846h);
            fVar.getClass().getField("uin_").setLong(fVar, this.f148842d & KeyboardMap.kValueMask);
            fVar.getClass().getField("device_").setInt(fVar, 2);
            fVar.getClass().getField("clientVersion_").setInt(fVar, lf.f366626g);
            fVar.getClass().getField("time_stamp_").setLong(fVar, jCurrentTimeMillis);
            try {
                final byte[] byteArray = fVar.toByteArray();
                if (a3.q()) {
                    if (rl3.a.f346852a) {
                        J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$o
                            @Override // java.lang.Runnable
                            public final void run() {
                                long j16 = i16;
                                boolean z26 = rl3.a.f346853b;
                                x.d(j16, byteArray, z26, z26);
                            }
                        });
                    } else {
                        J(new Runnable(i16, byteArray, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$p

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ int f148901d;

                            /* renamed from: e, reason: collision with root package name */
                            public final /* synthetic */ byte[] f148902e;

                            /* renamed from: f, reason: collision with root package name */
                            public final /* synthetic */ boolean f148903f;

                            @Override // java.lang.Runnable
                            public final void run() {
                                x.d(this.f148901d, this.f148902e, this.f148903f, false);
                            }
                        });
                    }
                } else if (a3.s() && u()) {
                    J(new Runnable(i16, byteArray, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$q

                        /* renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ int f148904d;

                        /* renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ byte[] f148905e;

                        /* renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ boolean f148906f;

                        @Override // java.lang.Runnable
                        public final void run() {
                            long j16 = this.f148904d;
                            Map map = x.f148988a;
                            ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).writeKvPbData(j16, this.f148905e, this.f148906f);
                        }
                    });
                } else {
                    m2.f("MicroMsg.ReportManagerKvCheck", "not in MM Process", null);
                }
                return true;
            } catch (IOException e16) {
                m2.e("MicroMsg.ReportManagerKvCheck", "pbKVStat LocalReportPb error, %d, %s", Integer.valueOf(i16), e16.toString());
                return false;
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.ReportManagerKvCheck", "pbKVStat  set values error, %d, %s", Integer.valueOf(i16), e17.toString());
            return false;
        }
    }

    public void I(long j16, long j17) {
        synchronized (this.f148847i) {
            ((LinkedList) this.f148847i).add(new Pair(Long.valueOf(j16), Long.valueOf(j17)));
        }
    }

    public final void J(Runnable runnable) {
        if (!j1.h()) {
            m2.n("MicroMsg.ReportManagerKvCheck", new Throwable(), "[-] MMkernel was not initialized.", new Object[0]);
        } else if (SmcLogic.sInitiated || j1.i().f345513a.f345603d) {
            runnable.run();
        } else {
            j1.i().c(new m0(this, runnable));
        }
    }

    public void L(long j16, long j17, long j18, boolean z16) {
        StIDKeyDataInfo stIDKeyDataInfo = new StIDKeyDataInfo();
        stIDKeyDataInfo.f148810d = j16;
        stIDKeyDataInfo.f148811e = j17;
        stIDKeyDataInfo.f148812f = j18;
        stIDKeyDataInfo.f148813g = false;
        q3 q3Var = KVCommCrossProcessReceiver.f148792a;
        if (j.b((int) j16)) {
            Exception exc = new Exception("The IDKey has not applied yet, check your code, IDKey:(" + stIDKeyDataInfo.f148810d + "," + stIDKeyDataInfo.f148811e + ")");
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.KVCommCrossProcessReceiver", "exception:%s", c4.c(exc));
            stIDKeyDataInfo.f148810d = 1566L;
            stIDKeyDataInfo.f148811e = 1L;
            stIDKeyDataInfo.f148812f = 1L;
        }
        synchronized (KVCommCrossProcessReceiver.f148798g) {
            long j19 = 28;
            if (j19 >= 102400) {
                try {
                    m2.n("MicroMsg.KVCommCrossProcessReceiver", new Throwable(), "id-key data too large: %s", Long.valueOf(j19));
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            if (j19 >= 307200) {
                throw new OutOfMemoryError("id-key data too large: 28");
            }
            if (KVCommCrossProcessReceiver.f148794c == 0 || KVCommCrossProcessReceiver.a(j19)) {
                KVCommCrossProcessReceiver.c();
            }
            BroadCastData broadCastData = KVCommCrossProcessReceiver.f148796e;
            broadCastData.f148786e.add(stIDKeyDataInfo);
            broadCastData.a(32);
        }
        KVCommCrossProcessReceiver.b();
    }

    public final void M(int i16, String str, boolean z16, boolean z17, boolean z18) {
        KVReportDataInfo kVReportDataInfo = new KVReportDataInfo();
        kVReportDataInfo.f148799d = i16;
        kVReportDataInfo.f148801f = str;
        kVReportDataInfo.f148800e = 0L;
        kVReportDataInfo.f148803h = false;
        kVReportDataInfo.f148802g = z17;
        kVReportDataInfo.f148804i = z18;
        KVCommCrossProcessReceiver.e(kVReportDataInfo);
    }

    @Override // ql3.c
    public void a(int i16) {
        SmcLogic.setUin(i16);
        this.f148842d = i16;
    }

    @Override // ql3.c
    public void b(ArrayList arrayList, boolean z16) {
        j(arrayList, z16, false);
    }

    @Override // ql3.c
    public void c(int i16, Object... objArr) {
        if (!rl3.a.f346852a) {
            q(i16, false, false, objArr);
        } else {
            boolean z16 = rl3.a.f346853b;
            q(i16, z16, z16, objArr);
        }
    }

    @Override // ql3.c
    public void d(final int i16, final int i17, final String str, final boolean z16, boolean z17, final boolean z18) {
        final boolean z19 = false;
        if (a3.q()) {
            if (rl3.a.f346852a) {
                J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$u
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        boolean z26 = z18;
                        long j16 = i16;
                        long j17 = i17;
                        boolean z27 = rl3.a.f346853b;
                        x.h(j16, j17, str2, z27, z27, z26);
                    }
                });
                return;
            } else {
                final boolean z26 = false;
                J(new Runnable(i16, i17, str, z16, z26, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$v

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ int f148920d;

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ int f148921e;

                    /* renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ String f148922f;

                    /* renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ boolean f148923g;

                    /* renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ boolean f148924h;

                    {
                        this.f148924h = z18;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        x.h(this.f148920d, this.f148921e, this.f148922f, this.f148923g, false, this.f148924h);
                    }
                });
                return;
            }
        }
        if (a3.s() && u()) {
            J(new Runnable(i16, i17, str, z16, z19, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$w

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148925d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f148926e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f148927f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f148928g;

                /* renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f148929h;

                {
                    this.f148929h = z18;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    x.i(this.f148925d, this.f148926e, this.f148927f, this.f148928g, false, this.f148929h);
                }
            });
            return;
        }
        KVReportDataInfo kVReportDataInfo = new KVReportDataInfo();
        kVReportDataInfo.f148799d = i16;
        kVReportDataInfo.f148801f = str;
        kVReportDataInfo.f148800e = i17;
        kVReportDataInfo.f148803h = false;
        kVReportDataInfo.f148802g = z16;
        kVReportDataInfo.f148804i = z18;
        KVCommCrossProcessReceiver.e(kVReportDataInfo);
    }

    @Override // ql3.c
    public void e(final int i16, final String str, final boolean z16, boolean z17) {
        final boolean z18 = false;
        if (a3.q()) {
            if (rl3.a.f346852a) {
                J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        long j16 = i16;
                        boolean z19 = rl3.a.f346853b;
                        x.f(j16, str2, z19, z19, false);
                    }
                });
                return;
            } else {
                J(new Runnable(i16, str, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$l

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ int f148890d;

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ String f148891e;

                    /* renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ boolean f148892f;

                    @Override // java.lang.Runnable
                    public final void run() {
                        x.f(this.f148890d, this.f148891e, this.f148892f, false, false);
                    }
                });
                return;
            }
        }
        if (a3.s() && u()) {
            J(new Runnable(i16, str, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$t

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148913d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148914e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148915f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.g(this.f148913d, this.f148914e, this.f148915f, false, false);
                }
            });
        } else {
            M(i16, str, false, z16, false);
        }
    }

    @Override // ql3.c
    public void g(int i16, boolean z16, boolean z17, boolean z18, Object... objArr) {
        p(i16, w(objArr), z16, z17, z18);
    }

    @Override // ql3.c
    public boolean h(int i16, String str) {
        if (!a3.q()) {
            kvStat(i16, str);
            return true;
        }
        if (this.f148842d == 0) {
            return false;
        }
        kvStat(i16, str);
        return true;
    }

    @Override // ql3.c
    public void i(String str, String str2, Map map) {
        t(str, new n0(this, map, str2));
    }

    @Override // ql3.c
    public void idkeyStat(final long j16, final long j17, final long j18, boolean z16) {
        boolean z17;
        final boolean z18 = false;
        if (j16 < 0 || j17 < 0 || j18 <= 0) {
            m2.e("MicroMsg.ReportManagerKvCheck", "ID %d, key %d, value %d <0", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
            return;
        }
        q qVar = q.INSTANCE;
        qVar.getClass();
        p pVar = qVar.f148970d[(((int) j16) ^ ((int) j17)) % 6];
        if (pVar != null && j16 == pVar.f148962a && j17 == pVar.f148963b) {
            AtomicLong atomicLong = pVar.f148964c;
            if (atomicLong == null) {
                pVar.f148964c = new AtomicLong(j18);
            } else {
                atomicLong.addAndGet(j18);
            }
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17) {
            return;
        }
        if (a3.q()) {
            final boolean z19 = false;
            J(new Runnable(j16, j17, j18, z19) { // from class: com.tencent.mm.plugin.report.service.g0$$h

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f148880d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f148881e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f148882f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.b(this.f148880d, this.f148881e, this.f148882f, false);
                }
            });
        } else if (a3.s() && u() && this.f148845g) {
            J(new Runnable(j16, j17, j18, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$i

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f148883d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f148884e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f148885f;

                @Override // java.lang.Runnable
                public final void run() {
                    x.c(this.f148883d, this.f148884e, this.f148885f, false);
                }
            });
        } else {
            L(j16, j17, j18, false);
        }
    }

    @Override // ql3.c
    public void j(final ArrayList arrayList, boolean z16, final boolean z17) {
        if (arrayList == null) {
            m2.e("MicroMsg.ReportManagerKvCheck", "report idkeyGroupStat lstIdKeyDataInfos == null return", null);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IDKey iDKey = (IDKey) it.next();
            if (iDKey == null) {
                m2.e("MicroMsg.ReportManagerKvCheck", "report idkeyGroupStat info == null return", null);
                return;
            } else if (iDKey.GetID() < 0 || iDKey.GetKey() < 0 || iDKey.GetValue() <= 0) {
                m2.e("MicroMsg.ReportManagerKvCheck", "report idkeyGroupStat ID %d, key %d, value %d <0", Long.valueOf(iDKey.GetID()), Long.valueOf(iDKey.GetKey()), Long.valueOf(iDKey.GetValue()));
                return;
            }
        }
        final boolean z18 = false;
        if (a3.q()) {
            J(new Runnable(arrayList, z18, z17) { // from class: com.tencent.mm.plugin.report.service.g0$$j

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ArrayList f148886d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f148887e;

                {
                    this.f148887e = z17;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    x.a(this.f148886d, false, this.f148887e);
                }
            });
            return;
        }
        if (a3.s() && u() && this.f148845g) {
            J(new Runnable(arrayList, z18, z17) { // from class: com.tencent.mm.plugin.report.service.g0$$k

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ArrayList f148888d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f148889e;

                {
                    this.f148889e = z17;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z19 = this.f148889e;
                    Map map = x.f148988a;
                    ArrayList arrayList2 = this.f148888d;
                    if (arrayList2 != null) {
                        boolean z26 = false;
                        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                            if (j.b((int) ((IDKey) arrayList2.get(i16)).GetID())) {
                                Exception exc = new Exception("The IDKey has not applied yet, check your code. IDKey:(" + ((IDKey) arrayList2.get(i16)).GetID() + "," + ((IDKey) arrayList2.get(i16)).GetKey() + ")");
                                boolean z27 = x8.f182599a;
                                m2.e("MicroMsg.KVEasyReport", "exception:%s", c4.c(exc));
                                x.b(1566L, 1L, 1L, false);
                                z26 = true;
                            }
                        }
                        if (z26) {
                            return;
                        }
                        try {
                            ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).reportListIDKey((IDKey[]) arrayList2.toArray(new IDKey[arrayList2.size()]), false, z19);
                        } catch (Throwable th6) {
                            m2.n("MicroMsg.KVEasyReport", th6, "", new Object[0]);
                            if (!eo.h.a(20)) {
                                throw th6;
                            }
                            ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).reportListIDKey((IDKey[]) arrayList2.toArray(new IDKey[arrayList2.size()]), false, z19);
                        }
                    }
                }
            });
            return;
        }
        q3 q3Var = KVCommCrossProcessReceiver.f148792a;
        arrayList.size();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            if (j.b((int) ((IDKey) arrayList.get(i16)).GetID())) {
                Exception exc = new Exception("The IDKey has not applied yet, check your code. IDKey:(" + ((IDKey) arrayList.get(i16)).GetID() + "," + ((IDKey) arrayList.get(i16)).GetKey() + ")");
                boolean z19 = x8.f182599a;
                m2.e("MicroMsg.KVCommCrossProcessReceiver", "exception:%s", c4.c(exc));
                ((IDKey) arrayList.get(i16)).SetID(1566);
                ((IDKey) arrayList.get(i16)).SetKey(1);
                ((IDKey) arrayList.get(i16)).SetValue(1L);
            }
        }
        synchronized (KVCommCrossProcessReceiver.f148798g) {
            GroupIDKeyDataInfo groupIDKeyDataInfo = new GroupIDKeyDataInfo(arrayList, false, z17);
            long size = (groupIDKeyDataInfo.f148789d.size() * 28) + 4 + 4 + 4;
            if (size >= 102400) {
                m2.n("MicroMsg.KVCommCrossProcessReceiver", new Throwable(), "grouped id-key data too large: %s", Long.valueOf(size));
            }
            if (size >= 307200) {
                throw new OutOfMemoryError("grouped id-key data too large: " + size);
            }
            if (KVCommCrossProcessReceiver.f148794c == 0 || KVCommCrossProcessReceiver.a(size)) {
                KVCommCrossProcessReceiver.c();
            }
            BroadCastData broadCastData = KVCommCrossProcessReceiver.f148796e;
            broadCastData.f148787f.add(groupIDKeyDataInfo);
            broadCastData.a((groupIDKeyDataInfo.f148789d.size() * 28) + 4 + 4 + 4 + 4);
        }
        KVCommCrossProcessReceiver.b();
    }

    @Override // ql3.c
    public void k(int i16, int i17, int i18, int i19, int i26, int i27, boolean z16) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(i16);
        iDKey.SetKey(i18);
        iDKey.SetValue(i26);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(i17);
        iDKey2.SetKey(i19);
        iDKey2.SetValue(i27);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        j(arrayList, z16, false);
    }

    @Override // ql3.c
    public void kvStat(int i16, String str) {
        if (!rl3.a.f346852a) {
            e(i16, str, false, false);
        } else {
            boolean z16 = rl3.a.f346853b;
            e(i16, str, z16, z16);
        }
    }

    @Override // ql3.c
    public void l(int i16, List list) {
        if (!rl3.a.f346852a) {
            D(i16, list, false, false);
        } else {
            boolean z16 = rl3.a.f346853b;
            D(i16, list, z16, z16);
        }
    }

    @Override // ql3.c
    public void m(int i16, int i17, int i18, int i19, boolean z16) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(i16);
        iDKey.SetKey(i17);
        iDKey.SetValue(i19);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(i16);
        iDKey2.SetKey(i18);
        iDKey2.SetValue(1L);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        j(arrayList, false, false);
    }

    @Override // ql3.c
    public void n(final int i16, final int i17, final String str, final boolean z16, boolean z17) {
        final boolean z18 = false;
        if (a3.q()) {
            if (rl3.a.f346852a) {
                J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$e
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        long j16 = i16;
                        long j17 = i17;
                        boolean z19 = rl3.a.f346853b;
                        x.h(j16, j17, str2, z19, z19, false);
                    }
                });
                return;
            } else {
                final boolean z19 = false;
                J(new Runnable(i16, i17, str, z16, z19) { // from class: com.tencent.mm.plugin.report.service.g0$$f

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ int f148872d;

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ int f148873e;

                    /* renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ String f148874f;

                    /* renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ boolean f148875g;

                    @Override // java.lang.Runnable
                    public final void run() {
                        x.h(this.f148872d, this.f148873e, this.f148874f, this.f148875g, false, false);
                    }
                });
                return;
            }
        }
        if (a3.s() && u()) {
            J(new Runnable(i16, i17, str, z16, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$g

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148876d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f148877e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f148878f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f148879g;

                @Override // java.lang.Runnable
                public final void run() {
                    x.i(this.f148876d, this.f148877e, this.f148878f, this.f148879g, false, false);
                }
            });
            return;
        }
        KVReportDataInfo kVReportDataInfo = new KVReportDataInfo();
        kVReportDataInfo.f148799d = i16;
        kVReportDataInfo.f148801f = str;
        kVReportDataInfo.f148800e = i17;
        kVReportDataInfo.f148803h = false;
        kVReportDataInfo.f148802g = z16;
        kVReportDataInfo.f148804i = false;
        KVCommCrossProcessReceiver.e(kVReportDataInfo);
    }

    @Override // ql3.c
    public void o() {
        if (a3.q()) {
            Mars.onSingalCrash(0);
        }
    }

    @Override // ql3.c
    public void p(final int i16, final String str, final boolean z16, boolean z17, final boolean z18) {
        final boolean z19 = false;
        if (a3.q()) {
            if (rl3.a.f346852a) {
                J(new Runnable() { // from class: com.tencent.mm.plugin.report.service.g0$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = str;
                        boolean z26 = z18;
                        long j16 = i16;
                        boolean z27 = rl3.a.f346853b;
                        x.f(j16, str2, z27, z27, z26);
                    }
                });
                return;
            } else {
                final boolean z26 = false;
                J(new Runnable(i16, str, z16, z26, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$c

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ int f148861d;

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ String f148862e;

                    /* renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ boolean f148863f;

                    /* renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ boolean f148864g;

                    {
                        this.f148864g = z18;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        x.f(this.f148861d, this.f148862e, this.f148863f, false, this.f148864g);
                    }
                });
                return;
            }
        }
        if (a3.s() && u()) {
            J(new Runnable(i16, str, z16, z19, z18) { // from class: com.tencent.mm.plugin.report.service.g0$$d

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f148865d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f148866e;

                /* renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f148867f;

                /* renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f148868g;

                {
                    this.f148868g = z18;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    x.g(this.f148865d, this.f148866e, this.f148867f, false, this.f148868g);
                }
            });
        } else {
            M(i16, str, false, z16, z18);
        }
    }

    @Override // ql3.c
    public void q(int i16, boolean z16, boolean z17, Object... objArr) {
        F(i16, z16, z17, false, objArr);
    }

    public void s(String str, String str2) {
        i(str, str2, null);
    }

    public final void t(String str, Callable callable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = true;
        if (!vs4.c.a()) {
            HashMap map = this.f148848m;
            Long l16 = map != null ? (Long) map.get(str) : null;
            if (l16 != null) {
                byte[] bArrH = rj.k.h((str + this.f148842d + jCurrentTimeMillis).getBytes());
                if (bArrH != null && bArrH.length == 16) {
                    if (((((((bArrH[1] + bArrH[5]) + bArrH[9]) + bArrH[13]) & 255) << 8) | ((bArrH[0] + bArrH[4] + bArrH[8] + bArrH[12]) & 255) | (((((bArrH[2] + bArrH[6]) + bArrH[10]) + bArrH[14]) & 255) << 16) | (((((bArrH[3] + bArrH[7]) + bArrH[11]) + bArrH[15]) & 255) << 24)) >= l16.longValue()) {
                        z16 = false;
                    }
                }
            }
        }
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).h(new p0(this, callable, str, jCurrentTimeMillis), "ReportManager_cLog");
        }
    }

    public final boolean u() {
        return !this.f148844f && (this.f148843e || ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).ya());
    }

    public String w(Object... objArr) {
        return ql3.f.INSTANCE.r(objArr);
    }

    public void x(int i16, int i17, int i18, boolean z16) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(i16);
        iDKey.SetKey(i17);
        iDKey.SetValue(1L);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(i16);
        iDKey2.SetKey(i18);
        iDKey2.SetValue(1L);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        j(arrayList, false, false);
    }

    public void y(int i16, int i17) {
        z(i16, i17);
    }

    public void z(long j16, long j17) {
        B(j16, j17, 1L);
    }
}
