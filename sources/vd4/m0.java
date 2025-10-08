package vd4;

/* loaded from: classes13.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f381051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f381052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, int i16) {
        super(0);
        this.f381051d = n0Var;
        this.f381052e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r1 r1Var;
        n0 n0Var = this.f381051d;
        if (n0Var.f381077r == 1 && (r1Var = n0Var.f381071l) != null) {
            r1Var.D(this.f381052e);
        }
        return oh5.f0.f319900a;
    }
}
