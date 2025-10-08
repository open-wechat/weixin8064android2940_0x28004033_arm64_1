package a1;

/* loaded from: classes6.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f316e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(f1 f1Var, kotlinx.coroutines.x0 x0Var) {
        super(1);
        this.f315d = f1Var;
        this.f316e = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        f1 f1Var = this.f315d;
        if (iIntValue >= 0 && iIntValue < f1Var.f().a()) {
            kotlinx.coroutines.l.d(this.f316e, null, null, new r1(f1Var, iIntValue, null), 3, null);
            return Boolean.TRUE;
        }
        throw new IllegalArgumentException(("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + f1Var.f().a() + ')').toString());
    }
}
