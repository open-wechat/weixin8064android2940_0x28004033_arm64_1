package wm2;

/* loaded from: classes2.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n nVar) {
        super(1);
        this.f393572d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        n nVar = this.f393572d;
        if (zBooleanValue) {
            nVar.f393627e.d();
        } else {
            nVar.f393627e.e();
        }
        return oh5.f0.f319900a;
    }
}
