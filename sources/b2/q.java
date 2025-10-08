package b2;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f11195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar) {
        super(1);
        this.f11195d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        z zVar = this.f11195d;
        return Double.valueOf(dDoubleValue >= zVar.f11219e ? Math.pow((zVar.f11216b * dDoubleValue) + zVar.f11217c, zVar.f11215a) : dDoubleValue * zVar.f11218d);
    }
}
