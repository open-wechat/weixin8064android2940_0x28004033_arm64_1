package uk2;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h1 h1Var) {
        super(2);
        this.f373651d = h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        j11.w0 w0Var = (j11.w0) obj2;
        if (w0Var != null) {
            b2.f373613a.k(w0Var);
            h1.c(this.f373651d, w0Var);
        }
        return oh5.f0.f319900a;
    }
}
