package dv0;

import com.tencent.mm.network.u2;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.mh;
import tq4.nh;
import wq4.c20;
import wq4.pk4;

/* loaded from: classes11.dex */
public class i0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f216333d;

    /* renamed from: e, reason: collision with root package name */
    public final String f216334e;

    /* renamed from: f, reason: collision with root package name */
    public final int f216335f;

    /* renamed from: g, reason: collision with root package name */
    public e4 f216336g;

    /* renamed from: h, reason: collision with root package name */
    public final eo.j f216337h;

    /* renamed from: i, reason: collision with root package name */
    public final StringBuilder f216338i;

    /* renamed from: m, reason: collision with root package name */
    public final long f216339m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f216340n;

    public i0() {
        this.f216334e = "";
        this.f216335f = 0;
        StringBuilder sb6 = new StringBuilder();
        this.f216338i = sb6;
        this.f216339m = -1L;
        this.f216340n = false;
        boolean z16 = x8.f182599a;
        this.f216337h = new eo.j();
        sb6.append("stack:" + new c4() + " time:" + x8.i1());
    }

    public final boolean K(int i16, String str, String str2, PString pString) {
        if (i16 == 50) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetPushSync", "hit voip", null);
            pString.value = "abort-by-voip";
            return true;
        }
        if (x8.K0(str2) || x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetPushSync", "check should launch to mm ,content or from username is null.", null);
            pString.value = "abort-by-content-nil";
            return false;
        }
        if (i16 == 9998 && str.equalsIgnoreCase("weixin")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetPushSync", "hit ipxx", null);
            pString.value = "abort-by-ipxx";
            return true;
        }
        if (i16 == 10002 && str2.contains("revokemsg")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetPushSync", "hit MM_DATA_SYSCMD_NEWXML_SUBTYPE_REVOKE", null);
            pString.value = "abort-by-revoke";
            return true;
        }
        if (i16 < 9998) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetPushSync", "hit notifyMsgType: " + i16, null);
        pString.value = "abort-by-unknown-msg";
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(long r12, java.lang.String r14, java.lang.String r15, java.util.Map r16, wq4.b4 r17) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dv0.i0.L(long, java.lang.String, java.lang.String, java.util.Map, wq4.b4):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f216333d = u0Var;
        this.f216338i.append(" lastd:" + this.lastdispatch + " dotime:" + x8.i1() + " net:" + w4.i(a3.f181960a));
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(hashCode());
        objArr[1] = 7;
        objArr[2] = Boolean.valueOf(this.f216336g != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetPushSync", "doScene[%d] selector:%d pusher:%b ", objArr);
        if (this.f216336g != null) {
            prepareDispatcher(sVar);
            this.f216336g.c(0L, 0L);
            this.f216336g = null;
            return -1;
        }
        g0 g0Var = new g0(false);
        g0Var.f216323c = u2.c().f67861n.f67779n;
        pk4 pk4Var = ((mh) g0Var.getReqObj()).f366637a;
        pk4Var.f407410e = 7;
        pk4Var.f407411f = yy0.j1.a(e2.f216291a.a());
        pk4Var.f407412g = 1;
        pk4Var.f407409d = new c20();
        pk4Var.f407413h = vn.q.f384892a;
        return dispatch(sVar, g0Var, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public String getInfo() {
        return this.f216338i.toString();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 138;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x02be  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r19, int r20, int r21, java.lang.String r22, com.tencent.mm.network.v0 r23, byte[] r24) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dv0.i0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 500;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        return super.securityLimitCountReach();
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    public i0(nh nhVar, int i16, long j16) {
        this();
        this.f216335f = i16;
        this.f216339m = j16;
        this.f216336g = new e4(ee5.b.a("MMPushCore"), (d4) new e0(this, nhVar), false);
    }
}
