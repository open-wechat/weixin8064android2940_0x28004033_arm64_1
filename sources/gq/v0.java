package gq;

/* loaded from: classes10.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f255273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f255274e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(int i16, x0 x0Var) {
        super(0);
        this.f255273d = i16;
        this.f255274e = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f255273d;
        x0 x0Var = this.f255274e;
        if (i16 == 0) {
            x0Var.f255289h.setVisibility(0);
        } else {
            x0Var.f255289h.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
