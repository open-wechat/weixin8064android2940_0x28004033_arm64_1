package rc2;

/* loaded from: classes3.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344263d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(e1 e1Var) {
        super(2);
        this.f344263d = e1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        e1 e1Var = this.f344263d;
        com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, "getRewardWishList wecoinBalance: " + jLongValue, null);
        ((zd2.v0) e1Var.f344178f.P0(zd2.v0.class)).t5(jLongValue);
        return oh5.f0.f319900a;
    }
}
