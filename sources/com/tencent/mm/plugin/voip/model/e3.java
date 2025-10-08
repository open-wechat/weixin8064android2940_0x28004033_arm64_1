package com.tencent.mm.plugin.voip.model;

import android.os.Looper;
import com.tencent.mm.autogen.events.CheckF2FCameraIsOpenEvent;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i9;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.hp6;
import wq4.op6;
import wq4.vj6;

/* loaded from: classes13.dex */
public class e3 implements c1 {
    public static int E = -1;
    public static int F = 20;
    public static int G;
    public static int H;
    public static int I;

    /* renamed from: a */
    public final g1 f166394a;

    /* renamed from: d */
    public de5.c f166397d;

    /* renamed from: e */
    public de5.c f166398e;

    /* renamed from: f */
    public de5.c f166399f;

    /* renamed from: g */
    public boolean f166400g;

    /* renamed from: h */
    public int f166401h;

    /* renamed from: i */
    public int f166402i;

    /* renamed from: j */
    public final b3 f166403j;

    /* renamed from: k */
    public final b3 f166404k;

    /* renamed from: l */
    public a3 f166405l;

    /* renamed from: m */
    public z2 f166406m;

    /* renamed from: n */
    public y2 f166407n;

    /* renamed from: o */
    public d3 f166408o;

    /* renamed from: p */
    public final yg.c1 f166409p;

    /* renamed from: r */
    public final wg.u f166411r;

    /* renamed from: s */
    public int f166412s;

    /* renamed from: t */
    public int f166413t;

    /* renamed from: x */
    public int f166417x;

    /* renamed from: b */
    public final Object f166395b = new Object();

    /* renamed from: c */
    public int f166396c = 0;

    /* renamed from: q */
    public final Object f166410q = new Object();

    /* renamed from: u */
    public String f166414u = null;

    /* renamed from: v */
    public boolean f166415v = false;

    /* renamed from: w */
    public boolean f166416w = false;

    /* renamed from: y */
    public final e4 f166418y = new e4(Looper.getMainLooper(), (d4) new t2(this), false);

    /* renamed from: z */
    public final e4 f166419z = new e4(Looper.getMainLooper(), (d4) new u2(this), false);
    public final byte[] A = new byte[500];
    public final e4 B = new e4(Looper.getMainLooper(), (d4) new v2(this), true);
    public final e4 C = new e4(Looper.getMainLooper(), (d4) new w2(this), true);
    public final e4 D = new e4(Looper.getMainLooper(), (d4) new x2(this), true);

    public e3() {
        this.f166394a = null;
        this.f166400g = false;
        this.f166401h = 0;
        this.f166402i = 0;
        this.f166412s = 0;
        this.f166413t = 0;
        g1 g1VarA = h1.a();
        this.f166394a = g1VarA;
        g1VarA.f166455a0 = this;
        this.f166400g = false;
        this.f166402i = 0;
        this.f166401h = 0;
        this.f166404k = new b3(this);
        this.f166403j = new b3(this);
        this.f166412s = 0;
        this.f166413t = 0;
        if (pg.d.c()) {
            wg.u uVar = (wg.u) pg.d.d().a(wg.u.class);
            this.f166411r = uVar;
            if (uVar != null) {
                this.f166409p = new nh.w0(uVar.f391888h, "voIpSrv");
            }
        }
    }

    public int a(String str, int i16, int i17) {
        long j16;
        long j17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "call username:%s, callType:%d, inviteType:%d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        if (x8.K0(str)) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed call without valid username.");
            return -1;
        }
        if (this.f166394a.p()) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed call withing calling.");
            return -1;
        }
        v2protocal v2protocalVar = this.f166394a.f166478x;
        v2protocalVar.f166829p = 1;
        v2protocalVar.f166808i = str;
        nd4.d0.a("MicroMsg.Voip.VoipServiceEx", eo.k.c() + "call username:" + str);
        if (this.f166394a.f166478x.U1) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", eo.k.c() + "v2protocal already init.");
            this.f166394a.f166478x.C(false);
            this.f166394a.f166478x.D();
        }
        if (this.f166394a.f166478x.B() < 0) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to init v2protocol.");
            return -1;
        }
        if (this.f166394a.f166478x.V1 != null) {
            this.f166394a.f166478x.V1.f166533t = this.f166394a;
        }
        g1 g1Var = this.f166394a;
        v2protocal v2protocalVar2 = g1Var.f166478x;
        f fVar = v2protocal.f166778o2;
        if (fVar != null) {
            fVar.f166435s = g1Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcDecoder", "setStrategyCaller", null);
        }
        this.C.c(50000L, 50000L);
        this.f166394a.f166478x.f166844u = (int) (System.currentTimeMillis() / 1000);
        LinkedList linkedList = new LinkedList();
        this.f166394a.f(linkedList);
        this.f166394a.f166478x.f166842t0 = "invite:" + this.f166394a.f166478x.f166827o0 + ":" + this.f166394a.f166478x.f166830p0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        v2protocal v2protocalVar3 = this.f166394a.f166478x;
        nd4.a aVar = v2protocalVar3.f166820m;
        if (aVar != null) {
            j16 = aVar.f310375c;
            j17 = aVar.f310376d;
        } else {
            j16 = 0;
            j17 = 0;
        }
        new ed4.q(arrayList, v2protocalVar3.field_peerId, v2protocalVar3.field_capInfo, v2protocalVar3.f166802g, i16, i17, v2protocalVar3.f166844u, linkedList, j16, j17).O();
        this.f166394a.D(2);
        g1 g1Var2 = this.f166394a;
        if (3 != g1Var2.f166456b) {
            g1Var2.f166456b = 3;
        }
        g1Var2.A.f166546c = 1;
        this.f166418y.c(60000L, 60000L);
        l1 l1Var = this.f166394a.f166478x.Q1;
        l1Var.getClass();
        l1Var.H = System.currentTimeMillis();
        l1 l1Var2 = this.f166394a.f166478x.Q1;
        l1Var2.getClass();
        l1Var2.f166675l = System.currentTimeMillis();
        g1 g1Var3 = this.f166394a;
        g1Var3.f166478x.Q1.f166674k = i17;
        g1Var3.E = true;
        if (yc4.v.ma()) {
            this.f166394a.u();
        }
        return 0;
    }

    public int b(int i16) {
        if (!this.f166394a.p()) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to cancel call ,as not in calling.");
            return -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "cancelCallEx, roomId:%d, inviteId:%d, cancelType:%d", Integer.valueOf(this.f166394a.f166478x.f166832q), Integer.valueOf(this.f166394a.f166478x.f166844u), Integer.valueOf(i16));
        synchronized (this.f166395b) {
            v2protocal v2protocalVar = this.f166394a.f166478x;
            if (v2protocalVar.f166832q == 0 && v2protocalVar.f166844u == 0) {
                nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to cancel call with roomid = 0 and inviteId = 0 ");
                return -1;
            }
            if (v2protocalVar.U1) {
                v2protocalVar.C(true);
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j0.h(this.f166394a.f166478x.f166832q));
                v2protocal v2protocalVar2 = this.f166394a.f166478x;
                new ed4.i(v2protocalVar2.f166832q, v2protocalVar2.f166841t, v2protocalVar2.f166808i, "", v2protocalVar2.f166844u, i16, iCurrentTimeMillis, v2protocalVar2.K).O();
            }
            l1 l1Var = this.f166394a.f166478x.Q1;
            l1Var.getClass();
            l1Var.f166685v = (int) (System.currentTimeMillis() - l1Var.H);
            nd4.d0.a("MicroMsg.VoipDailReport", "devin:cancelInvite:" + l1Var.f166685v);
            g1 g1Var = this.f166394a;
            v2protocal v2protocalVar3 = g1Var.f166478x;
            if (v2protocalVar3.N == 0 && v2protocalVar3.O == 0) {
                i1 i1Var = g1Var.A;
                v2protocalVar3.N = i1Var.d();
                v2protocalVar3.O = i1Var.c();
            }
            g1 g1Var2 = this.f166394a;
            g1Var2.f166478x.Q1.W = g1Var2.f166480z.H();
            if (yc4.v.fa().f166575b != null) {
                this.f166394a.f166478x.Q1.Z = ((d0) yc4.v.fa().f166575b).P;
                this.f166394a.f166478x.Q1.X = ((d0) yc4.v.fa().f166575b).M / 1000;
                this.f166394a.f166478x.Q1.Y = ((d0) yc4.v.fa().f166575b).N / 1000;
            }
            this.f166394a.f166478x.getClass();
            String strS = this.f166394a.f166478x.s();
            String strT = this.f166394a.f166478x.t();
            String strR = this.f166394a.f166478x.r();
            String strK = this.f166394a.f166478x.k();
            String[] strArrQ = this.f166394a.f166478x.q();
            String[] strArrN = this.f166394a.f166478x.n();
            String[] strArrP = this.f166394a.f166478x.p();
            String[] strArrO = this.f166394a.f166478x.o();
            if (strS.length() > 0) {
                v2protocal v2protocalVar4 = this.f166394a.f166478x;
                new ed4.a0(v2protocalVar4.f166832q, v2protocalVar4.f166841t, v2protocalVar4.f166808i, "\u0000", strS, strR, strT, strK, strArrQ, strArrN, strArrP, strArrO).O();
            }
            this.f166394a.g();
            this.f166417x = e();
            n();
            v2protocal v2protocalVar5 = this.f166394a.f166478x;
            v2protocalVar5.f166832q = 0;
            v2protocalVar5.f166844u = 0;
            return 0;
        }
    }

    public void c() {
        g1 g1Var = this.f166394a;
        if (g1Var.p()) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "checkStartup failed, stauts = " + g1Var.f166454a);
        }
        nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "checkStartup...devicekey = " + i9.e0());
        g1Var.h();
        this.C.d();
        this.f166419z.d();
        this.f166418y.d();
        this.B.d();
        this.D.d();
        this.f166396c = 0;
        vn.v1.a(rg0.j1.u().j().q0(77825));
    }

    public void d(int i16, long j16, int i17, byte[] bArr, byte[] bArr2, String str) {
        nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "doAck roomId:" + i16 + ", roomKey:" + j16 + ", ackstatus:" + i17);
        g1 g1Var = this.f166394a;
        if (i16 != 0 && j16 != 0) {
            LinkedList linkedList = new LinkedList();
            g1Var.f(linkedList);
            g1Var.f166478x.f166842t0 = "ack:" + g1Var.f166478x.f166827o0 + ":" + g1Var.f166478x.f166830p0;
            ed4.c cVar = new ed4.c(i16, j16, i17, bArr, bArr2, str, linkedList);
            l1 l1Var = g1Var.f166478x.Q1;
            l1Var.getClass();
            l1Var.K = System.currentTimeMillis();
            cVar.O();
        }
        jd4.q.f279496a.a(Integer.valueOf(i16), Long.valueOf(j16), str, Boolean.valueOf(this.f166416w));
        jd4.u uVar = jd4.u.f279538a;
        long jM = yc4.v.fa().m();
        long jN = yc4.v.fa().n();
        jd4.u.f279539b = jM;
        jd4.u.f279540c = jN;
        if (yc4.v.ma()) {
            g1Var.u();
        }
    }

    public int e() {
        return this.f166394a.f166478x.f166832q;
    }

    public long f() {
        return this.f166394a.f166478x.f166841t;
    }

    public void finalize() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "stop", null);
        n();
        this.f166394a.getClass();
        super.finalize();
    }

    public int g(int i16) {
        int iCurrentTimeMillis;
        fd4.f.f227957a.d();
        nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "hangUp,status:" + this.f166394a.f166454a + " roomid:" + this.f166394a.f166478x.f166832q + ",reason=" + i16 + ",threadid = " + Thread.currentThread().getId());
        i1 i1Var = this.f166394a.A;
        if (i1Var != null) {
            i1Var.j();
        }
        this.f166394a.i();
        l1 l1Var = this.f166394a.f166478x.Q1;
        if (l1Var.f166673j == 1) {
            if (l1Var.B == 0) {
                l1Var.f166684u = 0;
            } else {
                l1Var.f166684u = (int) ((System.currentTimeMillis() - l1Var.B) / 1000);
            }
            if (l1Var.f166684u < 0) {
                l1Var.f166684u = 0;
                nd4.d0.b("MicroMsg.VoipDailReport", "devin:endTalk, iCallTime Err, rest 0");
            }
            nd4.d0.c("MicroMsg.VoipDailReport", "devin:endTalk:" + l1Var.f166684u);
        }
        this.f166417x = e();
        synchronized (this.f166395b) {
            v2protocal v2protocalVar = this.f166394a.f166478x;
            int i17 = v2protocalVar.Q1.f166676m;
            if (v2protocalVar.f166832q != 0 || 8 == i17 || 9 == i17 || 10 == i17 || 11 == i17 || 12 == i17 || 99 == i17) {
                nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "steve:hangUp, uninitGLRender before protocalUninit first!!");
                g1 g1Var = this.f166394a;
                if (((g1Var.f166478x.F & 8388608) != 0) && i16 != 2 && g1Var.f166462h) {
                    g1Var.y(3);
                }
                v2protocal v2protocalVar2 = this.f166394a.f166478x;
                if (v2protocalVar2.U1) {
                    v2protocalVar2.C(true);
                    l1 l1Var2 = this.f166394a.f166478x.Q1;
                    l1Var2.getClass();
                    l1Var2.R = System.currentTimeMillis();
                    oh5.l lVarG = j0.g(this.f166394a.f166478x.f166832q);
                    int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - ((Long) lVarG.f319907d).longValue());
                    if (((Long) lVarG.f319908e).longValue() != 0) {
                        iCurrentTimeMillis = ((int) (System.currentTimeMillis() - ((Long) lVarG.f319908e).longValue())) / 1000;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Voip.VoipServiceEx", "hangUpEx: may be not connected, hangUpReason %d", Integer.valueOf(i16));
                        iCurrentTimeMillis = 0;
                    }
                    v2protocal v2protocalVar3 = this.f166394a.f166478x;
                    new ed4.u(v2protocalVar3.f166832q, v2protocalVar3.f166841t, "", i16, iCurrentTimeMillis2, iCurrentTimeMillis).O();
                    nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "devin: shutdown cgi ");
                }
                g1 g1Var2 = this.f166394a;
                g1Var2.f166478x.Q1.W = g1Var2.f166480z.H();
                if (yc4.v.fa().f166575b != null) {
                    this.f166394a.f166478x.Q1.Z = ((d0) yc4.v.fa().f166575b).P;
                    this.f166394a.f166478x.Q1.X = ((d0) yc4.v.fa().f166575b).M / 1000;
                    this.f166394a.f166478x.Q1.Y = ((d0) yc4.v.fa().f166575b).N / 1000;
                }
                this.f166394a.f166478x.getClass();
                String strS = this.f166394a.f166478x.s();
                String strT = this.f166394a.f166478x.t();
                String strR = this.f166394a.f166478x.r();
                String strK = this.f166394a.f166478x.k();
                String[] strArrQ = this.f166394a.f166478x.q();
                String[] strArrN = this.f166394a.f166478x.n();
                String[] strArrP = this.f166394a.f166478x.p();
                String[] strArrO = this.f166394a.f166478x.o();
                if (strS.length() > 0) {
                    v2protocal v2protocalVar4 = this.f166394a.f166478x;
                    new ed4.a0(v2protocalVar4.f166832q, v2protocalVar4.f166841t, v2protocalVar4.f166808i, "\u0000", strS, strR, strT, strK, strArrQ, strArrN, strArrP, strArrO).O();
                    nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "devin: statreport cgi ");
                }
            } else {
                nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "call hangUp roomId == 0 ");
            }
            this.f166394a.g();
            n();
            this.f166394a.f166478x.f166832q = 0;
            nd4.d0.a("MicroMsg.Voip.VoipServiceEx", "hangUp over");
        }
        return 0;
    }

    public boolean h() {
        boolean zA;
        boolean zXd = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd();
        if (bv4.n0.h(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class)) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.b1) ((com.tencent.mm.plugin.appbrand.backgroundrunning.x0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.x0.class))).getClass();
            com.tencent.mm.plugin.appbrand.av_device_usage.q qVar = com.tencent.mm.plugin.appbrand.av_device_usage.q.f72322d;
            zA = com.tencent.mm.plugin.appbrand.av_device_usage.o.f72305a.a(b41.d.f11851h).a();
        } else {
            zA = false;
        }
        if (!nd4.p0.d() && !gp.b.H()) {
            CheckF2FCameraIsOpenEvent checkF2FCameraIsOpenEvent = new CheckF2FCameraIsOpenEvent();
            checkF2FCameraIsOpenEvent.e();
            checkF2FCameraIsOpenEvent.f51395g.getClass();
            gp.b.r();
            if (!zXd && !zA && !p5.fa()) {
                return false;
            }
        }
        return true;
    }

    public boolean i() {
        StringBuilder sb6 = new StringBuilder("isRoomReady, roomId: ");
        g1 g1Var = this.f166394a;
        sb6.append(g1Var.f166478x.f166832q);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", sb6.toString(), null);
        if (g1Var.f166478x.f166832q == 0) {
            return false;
        }
        int i16 = g1Var.f166454a;
        return !(i16 == 2 || i16 == 4);
    }

    public void j(op6 op6Var) {
        if (op6Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "onAnswerNotify, roomId: %s", Integer.valueOf(op6Var.f406720d));
        g1 g1Var = this.f166394a;
        op6 op6Var2 = g1Var.D;
        if (op6Var2 == null || op6Var.f406720d != op6Var2.f406720d) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipServiceEx", "onAnswerNotify, mInviteRoomInfo is null or the roomid is not equal", null);
            return;
        }
        if (g1Var.f166461g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "onAnswerNotify, already accept, ignore it", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "onAnswerNotify, not accept, hangout", null);
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279488f;
        g(2);
        g1Var.H();
        g1Var.U.post(new r0(g1Var));
    }

    public boolean k(op6 op6Var) {
        if (op6Var == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "onCancelInviteNotify, roomId: %s", Integer.valueOf(op6Var.f406720d));
        g1 g1Var = this.f166394a;
        op6 op6Var2 = g1Var.D;
        if (op6Var2 == null || op6Var.f406720d != op6Var2.f406720d) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipServiceEx", "onCancelInviteNotify, mInviteRoomInfo is null or the roomid is not equal", null);
            return false;
        }
        jd4.q qVar = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279488f;
        g(2);
        g1Var.H();
        g1Var.U.post(new r0(g1Var));
        return true;
    }

    public void l(int i16, int i17, String str, int i18, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "onFinishVoIP finishType: " + i16, null);
        g1 g1Var = this.f166394a;
        if (i16 == 1) {
            g1Var.f166480z.F(i17, str, i18, str2);
            jd4.q qVar = jd4.q.f279496a;
            jd4.q.f279499d = jd4.o.f279490h;
            g(4);
            return;
        }
        if (i16 == 4) {
            g1Var.f166480z.X();
            jd4.q qVar2 = jd4.q.f279496a;
            jd4.q.f279499d = jd4.o.f279493n;
            g(2);
            return;
        }
        if (i16 == 5) {
            g1Var.f166480z.K();
            jd4.q qVar3 = jd4.q.f279496a;
            jd4.q.f279499d = jd4.o.f279492m;
            g(3);
            return;
        }
        if (i16 != 6) {
            return;
        }
        g1Var.f166480z.I(true);
        jd4.q qVar4 = jd4.q.f279496a;
        jd4.q.f279499d = jd4.o.f279489g;
        g(2);
    }

    public int m() {
        fd4.f.f227957a.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "reject", null);
        if (!(this.f166394a.f166454a == 3)) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to reject with calling, status =" + this.f166394a.f166454a);
            return -1;
        }
        synchronized (this.f166395b) {
            v2protocal v2protocalVar = this.f166394a.f166478x;
            if (v2protocalVar.f166832q == 0) {
                nd4.d0.b("MicroMsg.Voip.VoipServiceEx", "Failed to reject with roomid = 0. ");
                return -1;
            }
            v2protocalVar.Q1.a();
            nd4.d0.a("MicroMsg.Voip.VoipServiceEx", " reject, status:" + this.f166394a.f166454a + " roomid:" + this.f166394a.f166478x.f166832q);
            v2protocal v2protocalVar2 = this.f166394a.f166478x;
            ed4.g gVar = new ed4.g(2, v2protocalVar2.f166802g, v2protocalVar2.f166832q, new byte[0], new byte[0], v2protocalVar2.f166841t, false, false, null);
            l1 l1Var = this.f166394a.f166478x.Q1;
            l1Var.getClass();
            l1Var.M = System.currentTimeMillis();
            gVar.O();
            g1 g1Var = this.f166394a;
            v2protocal v2protocalVar3 = g1Var.f166478x;
            if (v2protocalVar3.N == 0 && v2protocalVar3.O == 0) {
                i1 i1Var = g1Var.A;
                v2protocalVar3.N = i1Var.d();
                v2protocalVar3.O = i1Var.c();
            }
            g1 g1Var2 = this.f166394a;
            g1Var2.f166478x.Q1.W = g1Var2.f166480z.H();
            if (yc4.v.fa().f166575b != null) {
                this.f166394a.f166478x.Q1.Z = ((d0) yc4.v.fa().f166575b).P;
                this.f166394a.f166478x.Q1.X = ((d0) yc4.v.fa().f166575b).M / 1000;
                this.f166394a.f166478x.Q1.Y = ((d0) yc4.v.fa().f166575b).N / 1000;
            }
            v2protocal v2protocalVar4 = this.f166394a.f166478x;
            if (v2protocalVar4.U1) {
                v2protocalVar4.C(true);
            }
            this.f166394a.f166478x.getClass();
            String strS = this.f166394a.f166478x.s();
            String strT = this.f166394a.f166478x.t();
            String strR = this.f166394a.f166478x.r();
            String strK = this.f166394a.f166478x.k();
            String[] strArrQ = this.f166394a.f166478x.q();
            String[] strArrN = this.f166394a.f166478x.n();
            String[] strArrP = this.f166394a.f166478x.p();
            String[] strArrO = this.f166394a.f166478x.o();
            nd4.d0.a("MicroMsg.Voip.VoipServiceEx", "devin: statreport");
            if (strS.length() > 0) {
                nd4.d0.a("MicroMsg.Voip.VoipServiceEx", "devin: reject() newdialInfo.length() > 0");
                v2protocal v2protocalVar5 = this.f166394a.f166478x;
                new ed4.a0(v2protocalVar5.f166832q, v2protocalVar5.f166841t, v2protocalVar5.f166808i, "\u0000", strS, strR, strT, strK, strArrQ, strArrN, strArrP, strArrO).O();
            } else {
                nd4.d0.a("MicroMsg.Voip.VoipServiceEx", "devin: reject() newdialInfo.length() <= 0");
            }
            this.f166394a.g();
            this.f166417x = e();
            n();
            this.f166394a.f166478x.f166832q = 0;
            return 0;
        }
    }

    public void n() {
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).ya(String.valueOf(this.f166394a.f166478x.f166832q));
        this.f166414u = null;
        this.f166415v = false;
        this.f166416w = false;
        g1 g1Var = this.f166394a;
        g1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "reset", null);
        g1Var.A.j();
        v2protocal v2protocalVar = g1Var.f166478x;
        if (v2protocalVar.U1) {
            v2protocalVar.C(false);
        } else {
            nd4.b0 b0Var = nd4.b0.f310384a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_fix_v2protocal_leak_t2, false)) {
                if (yc4.v.fa().l("ENCODE") != null) {
                    yc4.v.fa().l("ENCODE").c(new n3(v2protocalVar));
                } else {
                    v2protocalVar.G();
                }
            }
        }
        v2protocalVar.D();
        g1Var.Y = 0.0d;
        g1Var.X = false;
        g1Var.f166473s = -1;
        g1Var.f166474t = -1;
        g1Var.f166475u = -1;
        v2protocalVar.R = 0;
        g1Var.Z.d();
        j3 j3Var = g1Var.B;
        hp6 hp6Var = j3Var.f166640c;
        if (hp6Var != null) {
            hp6Var.f400955e.clear();
            j3Var.f166640c.f400954d = 0;
            j3Var.f166640c = null;
            j3Var.f166641d = 0;
        }
        g1Var.T.d();
        g1Var.f166459e = false;
        g1Var.f166458d = false;
        g1Var.f166460f = false;
        g1Var.f166461g = false;
        g1Var.C = null;
        g1Var.D = null;
        g1Var.E = false;
        g1Var.G = 0;
        g1Var.F = false;
        g1Var.f166476v = -1;
        g1Var.f166477w = -1;
        g1Var.f166463i = false;
        g1Var.f166464j = false;
        g1Var.f166462h = false;
        g1Var.f166457c = false;
        g1Var.f166465k = false;
        g1Var.f166472r = 10;
        g1Var.f166454a = 1;
        g1Var.f166456b = 1;
        g1Var.L = 0;
        g1Var.S = 0;
        g1Var.M = false;
        g1Var.K = 0;
        g1Var.P = null;
        g1Var.R.clear();
        this.C.d();
        this.f166418y.d();
        this.f166419z.d();
        this.B.d();
        this.D.d();
        this.f166412s = 0;
        this.f166413t = 0;
        de5.c cVar = this.f166397d;
        if (cVar != null) {
            cVar.cancel(false);
            this.f166397d = null;
        }
        de5.c cVar2 = this.f166398e;
        if (cVar2 != null) {
            cVar2.cancel(false);
            this.f166398e = null;
        }
        de5.c cVar3 = this.f166399f;
        if (cVar3 != null) {
            cVar3.cancel(false);
            this.f166399f = null;
        }
        d3 d3Var = this.f166408o;
        if (d3Var != null) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(d3Var);
            this.f166408o = null;
        }
        nd4.c cVar4 = nd4.d.f310398a;
        if (cVar4 != null) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(cVar4);
        }
        nd4.d.f310398a = null;
        this.f166396c = 0;
        yc4.v.fa().R();
        yc4.v.fa().getClass();
        this.f166400g = false;
        this.f166402i = 0;
        this.f166401h = 0;
        this.f166404k.a();
        this.f166403j.a();
        if (this.f166409p != null) {
            synchronized (this.f166410q) {
                if (this.f166409p.E()) {
                    this.f166409p.a();
                }
                this.f166409p.b();
            }
        }
    }

    public void o(boolean z16) {
        v2protocal v2protocalVar = this.f166394a.f166478x;
        if (v2protocalVar != null) {
            try {
                vj6 vj6Var = new vj6();
                if (z16) {
                    vj6Var.f412584d = 24;
                } else {
                    vj6Var.f412584d = 23;
                }
                long jDoubleToLongBits = Double.doubleToLongBits(System.currentTimeMillis() / 1000);
                byte[] bArr = new byte[8];
                for (int i16 = 0; i16 < 8; i16++) {
                    bArr[i16] = (byte) ((jDoubleToLongBits >> (i16 * 8)) & 255);
                }
                vj6Var.f412585e = new com.tencent.mm.protobuf.g(bArr, 0, 8);
                nd4.d0.c("MicroMsg.Voip.VoipContext", "send camera capture pause " + z16);
                v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
            } catch (Exception unused) {
                nd4.d0.b("MicroMsg.Voip.VoipContext", "send camera capture pause error " + z16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean p(wq4.op6 r19) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.e3.p(wq4.op6):boolean");
    }
}
