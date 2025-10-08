package g23;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public final class x implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f235222a;

    public x(c0 c0Var) {
        this.f235222a = c0Var;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[openClickLiteApp] OpenLiteApp failed, do open local envelopeLayout", null);
        ((t0) t0.f344539d).B(new v(this.f235222a));
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[openClickLiteApp] OpenLiteApp success", null);
        ((t0) t0.f344539d).B(new w(this.f235222a));
    }
}
