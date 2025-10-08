package y62;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import wq4.mm2;

/* loaded from: classes.dex */
public final class m2 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f431232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f431233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.p f431234c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f431235d;

    public m2(q2 q2Var, int i16, di5.p pVar, int i17) {
        this.f431232a = q2Var;
        this.f431233b = i16;
        this.f431234c = pVar;
        this.f431235d = i17;
    }

    @Override // i62.f
    public void a(int i16, int i17, String str, int i18, mm2 mm2Var) {
        q2 q2Var = this.f431232a;
        zd2.v0 v0Var = (zd2.v0) q2Var.business(zd2.v0.class);
        int i19 = this.f431235d;
        v0Var.n5(i19);
        ld2.g2.f297647a.f("commonAnchorFlagClick failed, lastAnchorStateFlag:" + i19, ((zd2.v0) q2Var.business(zd2.v0.class)).f444195p);
        di5.p pVar = this.f431234c;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, mm2Var);
        }
    }

    @Override // i62.f
    public void c(int i16, long j16, mm2 mm2Var) {
        q2 q2Var = this.f431232a;
        ((zd2.v0) q2Var.business(zd2.v0.class)).n5(i16);
        ((zd2.v0) q2Var.business(zd2.v0.class)).Y6(i16);
        ld2.g2 g2Var = ld2.g2.f297647a;
        StringBuilder sb6 = new StringBuilder("commonAnchorFlagClick succ, anchorStateFlag:");
        int i17 = this.f431233b;
        sb6.append(i17);
        g2Var.f(sb6.toString(), ((zd2.v0) q2Var.business(zd2.v0.class)).f444195p);
        di5.p pVar = this.f431234c;
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, mm2Var);
        }
        if (!ah0.v.y(i16, 64) || ah0.v.y(i16, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicSettingModeController", "commonAnchorFlagClick succ,is not enable link mic, anchorStateFlag:" + i17, null);
            d72.b.M3(q2Var, aj0.b.C3, null, 2, null);
        }
    }
}
