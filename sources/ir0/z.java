package ir0;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f272169d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var) {
        super(0);
        this.f272169d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f272169d;
        synchronized (d0Var) {
            d0Var.f272094m = kotlinx.coroutines.l.d(d0Var.f272088d, null, null, new y(d0Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
