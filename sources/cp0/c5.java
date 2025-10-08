package cp0;

/* loaded from: classes12.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f5 f204755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(f5 f5Var) {
        super(0);
        this.f204755d = f5Var;
    }

    @Override // di5.a
    public Object invoke() {
        f5 f5Var = this.f204755d;
        return Integer.valueOf(((Number) ((oh5.n) f5Var.f204807i).getValue()).intValue() - (((Number) ((oh5.n) f5Var.f204806h).getValue()).intValue() * 2));
    }
}
