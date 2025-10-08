package y62;

/* loaded from: classes3.dex */
public final class q6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f431520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(j7 j7Var) {
        super(2);
        this.f431520d = j7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        j7 j7Var = this.f431520d;
        com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "getRewardWishList wecoinBalance: " + jLongValue, null);
        ((zd2.v0) j7Var.business(zd2.v0.class)).t5(jLongValue);
        return oh5.f0.f319900a;
    }
}
