package tw2;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f367491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m0 m0Var) {
        super(0);
        this.f367491d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f367491d;
        m0Var.f367501g.n(true);
        in0.d.h(m0Var.f367502h, false, false, 3, null);
        m0.a(m0Var);
        um0.i.f374260a.s(m0Var.c());
        m0Var.f367499e.removeCallbacksAndMessages(null);
        m0Var.f367498d.quitSafely();
        return oh5.f0.f319900a;
    }
}
