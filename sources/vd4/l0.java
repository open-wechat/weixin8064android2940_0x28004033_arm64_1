package vd4;

/* loaded from: classes13.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f381045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381046e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var, int i16) {
        super(0);
        this.f381045d = n0Var;
        this.f381046e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r1 r1Var;
        n0 n0Var = this.f381045d;
        if (n0Var.f381077r == 1 && (r1Var = n0Var.f381071l) != null) {
            r1Var.C(this.f381046e);
        }
        return oh5.f0.f319900a;
    }
}
