package y62;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f431663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var) {
        super(2);
        this.f431663d = t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        t0 t0Var = this.f431663d;
        com.tencent.mm.sdk.platformtools.m2.j(t0Var.f431742m, "startChargeLiveCountDown OutAnim " + fFloatValue + ",finish:" + zBooleanValue + '!', null);
        if (zBooleanValue) {
            t0.Q3(t0Var);
        }
        return oh5.f0.f319900a;
    }
}
