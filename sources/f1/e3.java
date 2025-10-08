package f1;

/* loaded from: classes12.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j3 f225011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(j3 j3Var) {
        super(1);
        this.f225011d = j3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i drawBehind = (c2.i) obj;
        kotlin.jvm.internal.o.g(drawBehind, "$this$drawBehind");
        w2.k1 k1Var = this.f225011d.f225122d.f225032e;
        if (k1Var != null) {
            a2.u canvas = ((c2.b) drawBehind.u()).a();
            kotlin.jvm.internal.o.g(canvas, "canvas");
            w2.l1.f388569a.a(canvas, k1Var);
        }
        return oh5.f0.f319900a;
    }
}
