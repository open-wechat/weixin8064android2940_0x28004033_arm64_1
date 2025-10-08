package b92;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ka2.w f13327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ka2.w wVar) {
        super(2);
        this.f13327d = wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        m2.j("KTVInteractiveWidget", "getRewardWishList wecoinBalance: " + jLongValue, null);
        ((zd2.v0) this.f13327d.P0(zd2.v0.class)).t5(jLongValue);
        return oh5.f0.f319900a;
    }
}
