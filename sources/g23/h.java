package g23;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public final class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f235196a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f235197b;

    public h(c0 c0Var, String str) {
        this.f235196a = c0Var;
        this.f235197b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[doRecommendCgi] resp: " + fVar, null);
        ((t0) t0.f344539d).B(new g(fVar, this.f235196a, this.f235197b));
        return null;
    }
}
