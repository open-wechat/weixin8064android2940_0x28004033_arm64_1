package b1;

/* loaded from: classes12.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f10662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f10663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f10664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(boolean z16, kotlinx.coroutines.x0 x0Var, r1 r1Var) {
        super(2);
        this.f10662d = z16;
        this.f10663e = x0Var;
        this.f10664f = r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        if (this.f10662d) {
            fFloatValue = fFloatValue2;
        }
        kotlinx.coroutines.l.d(this.f10663e, null, null, new e2(this.f10664f, fFloatValue, null), 3, null);
        return Boolean.TRUE;
    }
}
