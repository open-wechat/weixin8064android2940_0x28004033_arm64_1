package dv0;

import android.os.Message;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.BypNewSyncEvent;
import com.tencent.mm.autogen.events.FinderSyncEvent;
import com.tencent.mm.autogen.events.OpenIMSyncEvent;
import com.tencent.mm.autogen.events.SnsSyncEvent;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import tq4.ci;
import tq4.lf;
import tq4.mh;
import tq4.nh;
import wq4.c20;
import wq4.pk4;

/* loaded from: classes11.dex */
public class a1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {
    public static boolean A = false;
    public static int B = 0;

    /* renamed from: z, reason: collision with root package name */
    public static int f216239z = 7;

    /* renamed from: d, reason: collision with root package name */
    public final String f216240d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f216241e;

    /* renamed from: f, reason: collision with root package name */
    public int f216242f;

    /* renamed from: g, reason: collision with root package name */
    public int f216243g;

    /* renamed from: h, reason: collision with root package name */
    public String f216244h;

    /* renamed from: i, reason: collision with root package name */
    public k2 f216245i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f216246m;

    /* renamed from: n, reason: collision with root package name */
    public final int f216247n;

    /* renamed from: o, reason: collision with root package name */
    public e4 f216248o;

    /* renamed from: p, reason: collision with root package name */
    public e4 f216249p;

    /* renamed from: q, reason: collision with root package name */
    public final eo.j f216250q;

    /* renamed from: r, reason: collision with root package name */
    public int f216251r;

    /* renamed from: s, reason: collision with root package name */
    public final long f216252s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f216253t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f216254u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f216255v;

    /* renamed from: w, reason: collision with root package name */
    public final String f216256w;

    /* renamed from: x, reason: collision with root package name */
    public nh f216257x;

    /* renamed from: y, reason: collision with root package name */
    public long f216258y;

    public a1(int i16) throws Throwable {
        this.f216240d = "MicroMsg.NetSceneSync";
        this.f216242f = 0;
        this.f216243g = 0;
        this.f216244h = "";
        this.f216245i = null;
        this.f216246m = false;
        this.f216247n = 0;
        this.f216248o = null;
        this.f216249p = null;
        this.f216252s = -1L;
        this.f216253t = false;
        this.f216254u = false;
        this.f216255v = false;
        this.f216256w = "";
        this.f216257x = null;
        this.f216258y = 0L;
        String str = "MicroMsg.NetSceneSync[" + hashCode() + "]";
        this.f216240d = str;
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "dkpush NetSceneSync scene:%d stack:%s", numValueOf, new c4());
        this.f216256w = c4.a();
        this.f216250q = new eo.j();
        if (this.f216245i == null) {
            this.f216245i = new k2();
        }
        this.f216245i.f216364a = i16;
        rg0.j1.i();
        if (rg0.j1.u() != null && rg0.j1.a()) {
            rg0.j1.i();
            if (rg0.j1.u().d() != null && !rg0.m.s()) {
                rg0.j1.i();
                long jK1 = x8.k1((Long) rg0.j1.u().d().l(8196, null), 0L);
                if (jK1 != 0) {
                    rg0.j1.i();
                    rg0.j1.u().d().w(8196, 0L);
                    f216239z = ((int) (f216239z | jK1)) & 95;
                }
            }
        }
        if (i16 == 1) {
            A = true;
        }
        if (i16 == 1010) {
            f216239z |= 16;
            A = true;
            this.f216251r = 7;
        } else if (i16 == 1011) {
            f216239z |= 64;
            A = true;
            this.f216251r = 7;
        } else if (i16 == 3) {
            f216239z |= 262144;
            A = true;
            this.f216251r = 3;
            com.tencent.mm.sdk.platformtools.m2.j(str, "summerbadcr NetSceneSync aiScene[%d], selector[%d], syncScene[%d]", Integer.valueOf(i16), Integer.valueOf(f216239z), Integer.valueOf(this.f216251r));
        } else {
            this.f216251r = i16;
        }
        if (B == 0) {
            K();
        }
    }

    public final boolean K() throws Throwable {
        PInt pInt = new PInt();
        rg0.j1.i();
        byte[] bArrF = com.tencent.mm.booter.x1.f(pInt, rg0.j1.b().h());
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(pInt.value);
        objArr[1] = Integer.valueOf(hashCode());
        objArr[2] = Integer.valueOf(bArrF != null ? bArrF.length : 0);
        String str = this.f216240d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "dealWithRespData index:%d, hashcode:%d, buf.len:%d", objArr);
        int i16 = pInt.value;
        B = i16;
        if (i16 == 0 || x8.M0(bArrF)) {
            B = 0;
            return false;
        }
        nh nhVar = new nh();
        try {
            nhVar.fromProtoBuf(bArrF);
            this.f216249p = new e4(rg0.j1.e().a(), (d4) new x0(this, new z0(nhVar)), false);
            return true;
        } catch (Error unused) {
            long jFreeMemory = Runtime.getRuntime().freeMemory() / 1000;
            long j16 = Runtime.getRuntime().totalMemory() / 1000;
            com.tencent.mm.sdk.platformtools.m2.j(str, "dealWithRespData memoryInfo avail/total, dalvik[%dk, %dk, user:%dk]", Long.valueOf(jFreeMemory), Long.valueOf(j16), Long.valueOf(j16 - jFreeMemory));
            nh5.a.g("dealWithRespData error", false);
            return false;
        } catch (Exception unused2) {
            ql3.f.INSTANCE.idkeyStat(99L, 226L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e(str, "dealWithRespData SyncResp fromProtoBuf failed", null);
            int i17 = B;
            rg0.j1.i();
            com.tencent.mm.booter.x1.b(i17, rg0.j1.b().h());
            B = 0;
            return false;
        }
    }

    public void L(nh nhVar) {
        d2 d2Var = e2.f216291a;
        d2Var.d(yy0.j1.d(nhVar.f366640a.f408361g), true);
        rg0.j1.i();
        rg0.j1.u().d().w(8196, Long.valueOf(nhVar.f366640a.f408360f));
        boolean z16 = ((nhVar.f366640a.f408360f & f216239z) == 0 || super.securityLimitCountReach()) ? false : true;
        Object[] objArr = {Boolean.valueOf(z16), Integer.valueOf(nhVar.f366640a.f408360f), Integer.valueOf(f216239z), Boolean.valueOf(super.securityLimitCountReach())};
        String str = this.f216240d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "canContinue cont:%b ContinueFlag:%d selector:%d securityLimitCountReach:%b", objArr);
        if (!z16 && (nhVar.f366640a.f408360f & 256) != 0) {
            SnsSyncEvent snsSyncEvent = new SnsSyncEvent();
            snsSyncEvent.f52182g.f214506a = 1;
            snsSyncEvent.e();
        }
        if (!z16 && (nhVar.f366640a.f408360f & 2097152) != 0) {
            new OpenIMSyncEvent().e();
        }
        if (!z16 && (nhVar.f366640a.f408360f & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0) {
            new FinderSyncEvent().e();
        }
        if (!z16 && (nhVar.f366640a.f408360f & 32) != 0) {
            new BypNewSyncEvent().e();
        }
        ql3.f.INSTANCE.idkeyStat(99L, z16 ? 234L : 235L, 1L, false);
        Integer numValueOf = Integer.valueOf(nhVar.f366640a.f408360f);
        Boolean boolValueOf = Boolean.valueOf(this.f216253t);
        Boolean boolValueOf2 = Boolean.valueOf(z16);
        Boolean boolValueOf3 = Boolean.valueOf(A);
        int i16 = this.f216247n;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onRespHandled continueFlag:%d isNotifyData:%b conCont:%b notifyPending:%b pushSyncFlag:%d isContinueScene:%b respHandler:%s ", numValueOf, boolValueOf, boolValueOf2, boolValueOf3, Integer.valueOf(i16), Boolean.valueOf(this.f216254u), this.f216249p);
        if (!this.f216253t && z16) {
            this.f216254u = true;
            doScene(dispatcher(), this.f216241e);
            return;
        }
        if (A) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "dkpush new notify pending, sync now", null);
            int i17 = B;
            if (i17 != 0) {
                rg0.j1.i();
                com.tencent.mm.booter.x1.b(i17, rg0.j1.b().h());
            }
            B = 0;
            this.f216249p = null;
            A = false;
            this.f216254u = true;
            doScene(dispatcher(), this.f216241e);
            return;
        }
        if (this.f216249p == null) {
            if ((i16 & 1) > 0) {
                rg0.j1.d().g(new p0(this.f216252s, d2Var.a()));
            }
            f216239z = 7;
            this.f216241e.onSceneEnd(this.f216242f, this.f216243g, this.f216244h, this);
            return;
        }
        int i18 = B;
        rg0.j1.i();
        com.tencent.mm.booter.x1.b(i18, rg0.j1.b().h());
        this.f216249p = null;
        K();
        doScene(dispatcher(), this.f216241e);
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean accept(com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) n1Var;
        if (a1Var.f216246m || !A) {
            return false;
        }
        Object[] objArr = {Long.valueOf(a1Var.lastdispatch)};
        String str = this.f216240d;
        com.tencent.mm.sdk.platformtools.m2.e(str, "old not busy and notified, maybe cancel old scene, last dispatch=%d", objArr);
        long j16 = a1Var.lastdispatch;
        boolean z16 = x8.f182599a;
        boolean z17 = SystemClock.elapsedRealtime() - j16 > 360000;
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "summerworker NetSceneSync timeout", null);
            Message runningMessage = rg0.j1.e().d().getRunningMessage();
            if ((runningMessage == null ? null : runningMessage.getCallback()) != null) {
                StringBuilder sb6 = new StringBuilder("summerworker worker is just blocked by task: ");
                Message runningMessage2 = rg0.j1.e().d().getRunningMessage();
                sb6.append(runningMessage2 == null ? null : runningMessage2.toString());
                com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
                return false;
            }
        }
        return z17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
        ql3.f.INSTANCE.idkeyStat(99L, 229L, 1L, false);
        this.f216255v = true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        boolean zB = b1.b();
        String str = this.f216240d;
        if (zB) {
            B = 0;
            com.tencent.mm.sdk.platformtools.m2.e(str, "dkinit never do sync before init done", null);
            return -1;
        }
        this.f216241e = u0Var;
        if (this.f216245i == null) {
            this.f216245i = new k2();
        }
        this.f216245i.getClass();
        if (this.f216249p != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "pushSyncRespHandler not null", null);
            prepareDispatcher(sVar);
            this.f216249p.c(0L, 0L);
            return 0;
        }
        int i16 = B;
        if (i16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "other sync is dealing with resp data :%d", Integer.valueOf(i16));
            return -1;
        }
        if (this.f216248o != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "pusher not null", null);
            prepareDispatcher(sVar);
            this.f216248o.c(0L, 0L);
            return 0;
        }
        z0 z0Var = new z0(false);
        pk4 pk4Var = ((mh) z0Var.getReqObj()).f366637a;
        int i17 = this.f216251r;
        if (i17 == 3) {
            pk4Var.f407414i = 1;
        } else {
            pk4Var.f407414i = 0;
        }
        if (this.f216254u) {
            i17 = 6;
        }
        this.f216251r = i17;
        pk4Var.f407410e = f216239z;
        byte[] bArrA = e2.f216291a.a();
        pk4Var.f407411f = yy0.j1.a(bArrA);
        pk4Var.f407412g = this.f216251r;
        pk4Var.f407409d = new c20();
        int i18 = lf.f366620a;
        pk4Var.f407413h = vn.q.f384892a;
        com.tencent.mm.sdk.platformtools.m2.j(str, "doScene Selector:%d Scene:%d key[%s]", Integer.valueOf(pk4Var.f407410e), Integer.valueOf(pk4Var.f407412g), ci.d(bArrA));
        A = false;
        k2 k2Var = this.f216245i;
        int i19 = k2Var != null ? k2Var.f216364a : 0;
        int i26 = f216239z;
        boolean z16 = nl.w.f312609a;
        nl.w.d("MicroMsg.NotifyPowerInspector", "netSync: scene=" + i19 + ", selector=0x" + Integer.toBinaryString(i19));
        if (a3.q() && AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            String str2 = i19 + "-" + Integer.toBinaryString(i26);
            nl.y yVar = nl.w.f312615g;
            if (yVar.b() || !nl.w.f312610b) {
                yVar.c(str2);
            }
        }
        return dispatch(sVar, z0Var, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 138;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01dd  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r26, int r27, int r28, java.lang.String r29, com.tencent.mm.network.v0 r30, byte[] r31) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dv0.a1.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 100;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        boolean zSecurityLimitCountReach = super.securityLimitCountReach();
        if (zSecurityLimitCountReach) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(99L, 228L, 1L, false);
            Object[] objArr = new Object[9];
            objArr[0] = 0;
            objArr[1] = 0;
            objArr[2] = 0;
            objArr[3] = 0;
            objArr[4] = 0;
            objArr[5] = 0;
            objArr[6] = 0;
            objArr[7] = Integer.valueOf(vs4.c.f385905a ? 1 : 2);
            objArr[8] = "9999";
            fVar.c(12063, objArr);
        }
        return zSecurityLimitCountReach;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }

    public a1(nh nhVar, int i16, long j16) throws Throwable {
        this(8);
        this.f216256w = c4.a();
        com.tencent.mm.sdk.platformtools.m2.j(this.f216240d, "dkpush NOTIFYDATA resp size:%d pushSyncFlag:%d  recvTime:%d", Long.valueOf(nhVar.getBufferSize()), Integer.valueOf(i16), Long.valueOf(j16));
        this.f216247n = i16;
        this.f216252s = j16;
        this.f216248o = new e4(rg0.j1.e().a(), (d4) new w0(this, nhVar), false);
        if (B == 0) {
            K();
        }
    }
}
