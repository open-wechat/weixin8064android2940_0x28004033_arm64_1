package aw0;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import wq4.xb0;

/* loaded from: classes7.dex */
public class p0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f9864d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f9865e;

    /* renamed from: f */
    public final String f9866f;

    /* renamed from: g */
    public String f9867g;

    /* renamed from: h */
    public boolean f9868h;

    /* renamed from: i */
    public boolean f9869i;

    /* renamed from: n */
    public dm.n f9871n;

    /* renamed from: m */
    public t2 f9870m = null;

    /* renamed from: o */
    public String f9872o = "";

    /* renamed from: p */
    public long f9873p = 0;

    /* renamed from: q */
    public int f9874q = 0;

    /* renamed from: r */
    public int f9875r = 0;

    /* renamed from: s */
    public boolean f9876s = false;

    /* renamed from: t */
    public boolean f9877t = true;

    /* renamed from: u */
    public String f9878u = null;

    /* renamed from: v */
    public int f9879v = 0;

    /* renamed from: w */
    public long f9880w = 0;

    /* renamed from: x */
    public final dm.j f9881x = new m0(this);

    /* renamed from: y */
    public final e4 f9882y = new e4(new o0(this), false);

    public p0(String str, boolean z16) {
        nh5.a.g(null, str != null);
        this.f9866f = str;
        this.f9868h = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s NetSceneDownloadVideo:  file [%s] isCompleteOnlineVideo [%b]", M(), str, Boolean.valueOf(z16));
    }

    public final void K(int i16) {
        boolean zY;
        t2 t2VarG;
        boolean z16 = this.f9877t;
        String str = this.f9866f;
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
            v55.w wVar = v55.w.f378991s;
            sb6.append(((y40.b) t0Var).cb(null, wVar, str, false));
            sb6.append(".tmp");
            zY = w6.y(sb6.toString(), ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, wVar, str, true), true);
        } else {
            w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false) + ".tmp");
            zY = true;
        }
        if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_c2c_video_retransmit_use_link_enable, v55.y.RepairerConfig_Media_C2CVideoReTransmitUseLink_Int, 0) == 1) && (t2VarG = b3.g(str)) != null) {
            i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(t2VarG.h(), t2VarG.f9965c);
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarH2, v55.w.f378991s, t2VarG.d(), false);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8VarH2, t2VarG.d(), false);
            if (w6.k(strCb)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "check c2c video recv dup, ret = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strCb, i8VarH2.getType(), w6.q(strCb), null).f301238a, null);
            }
            if (w6.k(strLb)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "check c2c video thumb recv dup, ret = " + ((at1.a) ((mx.e) bv4.n0.c(mx.e.class))).Ia(strLb, i8VarH2.getType(), w6.q(strLb), null).f301238a, null);
            }
        }
        rg0.j1.e().j(new n0(this, zY, i16));
    }

    public final boolean L() {
        boolean z16;
        if (x8.K0(this.f9867g)) {
            z16 = false;
        } else {
            if (this.f9868h) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s cancel online video task.", M());
                m2.ga().f(this.f9867g, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s cancel offline video task.", M());
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(this.f9867g);
            }
            z16 = true;
        }
        this.f9876s = true;
        return z16;
    }

    public final String M() {
        return this.f9866f + "_" + hashCode();
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        L();
        super.cancel();
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0616 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0618  */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r36, com.tencent.mm.modelbase.u0 r37) {
        /*
            Method dump skipped, instructions count: 2025
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.p0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 150;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04c4  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r25, int r26, int r27, java.lang.String r28, com.tencent.mm.network.v0 r29, byte[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.p0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 2500;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean securityLimitCountReach() {
        boolean zSecurityLimitCountReach = super.securityLimitCountReach();
        if (zSecurityLimitCountReach) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 210L, 1L, false);
        }
        return zSecurityLimitCountReach;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        int i16;
        int i17;
        xb0 xb0Var = (xb0) ((com.tencent.mm.modelbase.o) v0Var).f66620a.f66594a;
        if (xb0Var.f414185i > 0 && (i16 = xb0Var.f414182f) >= 0 && (i17 = xb0Var.f414181e) > 0 && i17 > i16) {
            return com.tencent.mm.modelbase.p1.EOk;
        }
        StringBuilder sb6 = new StringBuilder("ERR: SECURITY CHECK FAILED [");
        String str = this.f9866f;
        sb6.append(str);
        sb6.append(",");
        sb6.append(this.f9870m.f9965c);
        sb6.append(",");
        sb6.append(this.f9870m.e());
        sb6.append(",");
        sb6.append(this.f9870m.h());
        sb6.append("] ");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneDownloadVideo", sb6.toString(), null);
        b3.H(str);
        return com.tencent.mm.modelbase.p1.EFailed;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(111L, 211L, 1L, false);
        b3.H(this.f9866f);
    }
}
