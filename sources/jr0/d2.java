package jr0;

/* loaded from: classes6.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f282507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282508e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(di5.l lVar, z7 z7Var) {
        super(2);
        this.f282507d = lVar;
        this.f282508e = z7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws InterruptedException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        this.f282507d.invoke(Boolean.valueOf(zBooleanValue));
        if (zBooleanValue && !zBooleanValue2) {
            this.f282508e.onResume();
        }
        return oh5.f0.f319900a;
    }
}
