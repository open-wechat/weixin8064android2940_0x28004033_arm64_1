package b1;

/* loaded from: classes6.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f10698d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f10699e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(r1 r1Var, kotlinx.coroutines.x0 x0Var) {
        super(1);
        this.f10698d = r1Var;
        this.f10699e = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        r1 r1Var = this.f10698d;
        if (iIntValue >= 0 && iIntValue < r1Var.f().a()) {
            kotlinx.coroutines.l.d(this.f10699e, null, null, new g2(r1Var, iIntValue, null), 3, null);
            return Boolean.TRUE;
        }
        throw new IllegalArgumentException(("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + r1Var.f().a() + ')').toString());
    }
}
