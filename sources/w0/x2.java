package w0;

/* loaded from: classes12.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f388088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ji5.f f388089e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f388090f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(float f16, ji5.f fVar, int i16) {
        super(1);
        this.f388088d = f16;
        this.f388089e = fVar;
        this.f388090f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u2.o0 semantics = (u2.o0) obj;
        kotlin.jvm.internal.o.g(semantics, "$this$semantics");
        Float fValueOf = Float.valueOf(this.f388088d);
        ji5.f fVar = this.f388089e;
        u2.g gVar = new u2.g(((Number) ji5.p.h(fValueOf, fVar)).floatValue(), fVar, this.f388090f);
        ki5.v[] vVarArr = u2.l0.f369072a;
        u2.l0.f369074c.a(semantics, u2.l0.f369072a[1], gVar);
        return oh5.f0.f319900a;
    }
}
