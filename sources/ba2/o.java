package ba2;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13829d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar) {
        super(2);
        this.f13829d = vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String string = (String) obj2;
        kotlin.jvm.internal.o.g(string, "string");
        v vVar = this.f13829d;
        vVar.G(vVar.f13873u, false);
        vVar.f13871s = iIntValue;
        v72.a0 a0Var = vVar.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var.f379603i.setText(string);
        vVar.C();
        return oh5.f0.f319900a;
    }
}
