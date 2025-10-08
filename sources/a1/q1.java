package a1;

/* loaded from: classes12.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f309f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(boolean z16, kotlinx.coroutines.x0 x0Var, f1 f1Var) {
        super(2);
        this.f307d = z16;
        this.f308e = x0Var;
        this.f309f = f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        if (this.f307d) {
            fFloatValue = fFloatValue2;
        }
        kotlinx.coroutines.l.d(this.f308e, null, null, new p1(this.f309f, fFloatValue, null), 3, null);
        return Boolean.TRUE;
    }
}
