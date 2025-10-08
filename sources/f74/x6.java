package f74;

/* loaded from: classes7.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7 f227101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(u7 u7Var) {
        super(0);
        this.f227101d = u7Var;
    }

    @Override // di5.a
    public Object invoke() {
        v4.g("delayReleaseManager doReleaseCallback", "MicroMsg.TingRouter");
        u7 u7Var = this.f227101d;
        kotlinx.coroutines.l.d(u7Var, null, null, new w6(u7Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
