package ba2;

/* loaded from: classes3.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f13797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(q1 q1Var) {
        super(2);
        this.f13797d = q1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String string = (String) obj2;
        kotlin.jvm.internal.o.g(string, "string");
        q1 q1Var = this.f13797d;
        q1Var.D(q1Var.f13848t, false);
        q1Var.f13847s = iIntValue;
        v72.a1 a1Var = q1Var.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var.f379627i.setText(string);
        q1Var.A();
        return oh5.f0.f319900a;
    }
}
