package h1;

import j1.d5;

/* loaded from: classes12.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d5 f257433d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(d5 d5Var) {
        super(1);
        this.f257433d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i Canvas = (c2.i) obj;
        kotlin.jvm.internal.o.g(Canvas, "$this$Canvas");
        long j16 = ((a2.y) this.f257433d.getValue()).f779a;
        float fQ = Canvas.Q(i3.f257509a);
        float fQ2 = Canvas.Q(i3.f257510b);
        float f16 = fQ2 / 2;
        long jA = z1.f.a(f16, z1.e.d(Canvas.z()));
        long jA2 = z1.f.a(fQ - f16, z1.e.d(Canvas.z()));
        int i16 = c2.i.f19079i0;
        Canvas.f(j16, jA, jA2, fQ2, 1, null, 1.0f, null, 3);
        return oh5.f0.f319900a;
    }
}
