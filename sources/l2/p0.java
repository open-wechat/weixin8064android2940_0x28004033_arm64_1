package l2;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f295223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(o0 o0Var) {
        super(1);
        this.f295223d = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        o0 o0Var = this.f295223d;
        kotlinx.coroutines.q qVar = o0Var.f295219f;
        if (qVar != null) {
            ((kotlinx.coroutines.r) qVar).d(th6);
        }
        o0Var.f295219f = null;
        return oh5.f0.f319900a;
    }
}
