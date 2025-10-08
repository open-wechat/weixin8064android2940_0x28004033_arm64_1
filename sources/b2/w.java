package b2;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f11200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar) {
        super(1);
        this.f11200d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        return (Double) this.f11200d.f11212m.invoke(Double.valueOf(ji5.p.d(dDoubleValue, r8.f11204e, r8.f11205f)));
    }
}
