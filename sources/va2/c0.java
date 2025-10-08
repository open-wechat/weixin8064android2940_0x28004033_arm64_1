package va2;

/* loaded from: classes14.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f380549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f380550e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z16, d0 d0Var) {
        super(0);
        this.f380549d = z16;
        this.f380550e = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f380549d;
        d0 d0Var = this.f380550e;
        if (z16) {
            ((b0) d0Var.f380557v).a();
        } else {
            ((b0) d0Var.f380557v).b();
        }
        return oh5.f0.f319900a;
    }
}
