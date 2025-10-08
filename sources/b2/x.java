package b2;

/* loaded from: classes12.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f11201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(1);
        this.f11201d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        return Double.valueOf(ji5.p.d(((Number) this.f11201d.f11210k.invoke(Double.valueOf(dDoubleValue))).doubleValue(), r8.f11204e, r8.f11205f));
    }
}
