package u0;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b2.d f368659d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b2.d dVar) {
        super(1);
        this.f368659d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.u it = (v0.u) obj;
        kotlin.jvm.internal.o.g(it, "it");
        double d16 = 3.0f;
        float fPow = (float) Math.pow(it.f377621b, d16);
        float fPow2 = (float) Math.pow(it.f377622c, d16);
        float fPow3 = (float) Math.pow(it.f377623d, d16);
        float[] fArr = u.f368661b;
        return new a2.y(a2.y.a(a2.a0.a(ji5.p.e(u.a(0, fPow, fPow2, fPow3, fArr), -2.0f, 2.0f), ji5.p.e(u.a(1, fPow, fPow2, fPow3, fArr), -2.0f, 2.0f), ji5.p.e(u.a(2, fPow, fPow2, fPow3, fArr), -2.0f, 2.0f), ji5.p.e(it.f377620a, 0.0f, 1.0f), b2.h.f11173r), this.f368659d));
    }
}
