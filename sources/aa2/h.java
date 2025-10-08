package aa2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f2021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar) {
        super(2);
        this.f2021d = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        m2.j("FinderLiveMicPayExchang", "getRewardWishList wecoinBalance: " + jLongValue, null);
        ah0.v.V(new g(this.f2021d, jLongValue));
        return oh5.f0.f319900a;
    }
}
