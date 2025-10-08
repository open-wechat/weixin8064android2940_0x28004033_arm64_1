package ei0;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(v0 v0Var) {
        super(2);
        this.f221390d = v0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        v0 v0Var = this.f221390d;
        v0Var.f221499r.k(iIntValue, iIntValue2);
        v0Var.f221499r.c();
        return null;
    }
}
