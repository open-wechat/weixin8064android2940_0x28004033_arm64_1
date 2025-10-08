package b2;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f11196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z zVar) {
        super(1);
        this.f11196d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dPow;
        double dDoubleValue = ((Number) obj).doubleValue();
        z zVar = this.f11196d;
        double d16 = zVar.f11216b;
        if (dDoubleValue >= zVar.f11219e) {
            dPow = Math.pow((d16 * dDoubleValue) + zVar.f11217c, zVar.f11215a) + zVar.f11220f;
        } else {
            dPow = zVar.f11221g + (zVar.f11218d * dDoubleValue);
        }
        return Double.valueOf(dPow);
    }
}
