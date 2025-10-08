package b2;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f11193d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z zVar) {
        super(1);
        this.f11193d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        z zVar = this.f11193d;
        double d16 = zVar.f11216b;
        double d17 = zVar.f11219e;
        double d18 = zVar.f11218d;
        return Double.valueOf(dDoubleValue >= d17 * d18 ? (Math.pow(dDoubleValue, 1.0d / zVar.f11215a) - zVar.f11217c) / d16 : dDoubleValue / d18);
    }
}
