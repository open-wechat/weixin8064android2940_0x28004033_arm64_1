package vs0;

import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsTemplateShowMusicDrawerV2;
import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f385841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f385842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f385843f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(di5.l lVar, u2 u2Var, u2 u2Var2) {
        super(0);
        this.f385841d = lVar;
        this.f385842e = u2Var;
        this.f385843f = u2Var2;
    }

    @Override // di5.a
    public Object invoke() {
        int iG = v55.c1.f378898a.g(new RepairerConfigSnsTemplateShowMusicDrawerV2());
        boolean zNa = iG != 2 ? iG != 3 ? ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_musicdrawer_v2, true) : false : true;
        m2.j("SnsMaasConfigImpl", "enableUseMusicDrawerV2: " + zNa, null);
        a aVar = zNa ? a.f385694o : a.f385690h;
        int i16 = k1.f385814a;
        u2 u2Var = this.f385842e;
        u2Var.setValue(aVar);
        this.f385843f.setValue(Boolean.TRUE);
        this.f385841d.invoke((a) u2Var.getValue());
        return oh5.f0.f319900a;
    }
}
