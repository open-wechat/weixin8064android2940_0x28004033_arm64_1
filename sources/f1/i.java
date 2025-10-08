package f1;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f225065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f225067f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(di5.l lVar, j1.u2 u2Var, j1.u2 u2Var2) {
        super(1);
        this.f225065d = lVar;
        this.f225066e = u2Var;
        this.f225067f = u2Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c3.e0 newTextFieldValueState = (c3.e0) obj;
        kotlin.jvm.internal.o.g(newTextFieldValueState, "newTextFieldValueState");
        this.f225066e.setValue(newTextFieldValueState);
        j1.u2 u2Var = this.f225067f;
        String str = (String) u2Var.getValue();
        w2.d dVar = newTextFieldValueState.f19282a;
        boolean z16 = !kotlin.jvm.internal.o.b(str, dVar.f388478d);
        String str2 = dVar.f388478d;
        u2Var.setValue(str2);
        if (z16) {
            this.f225065d.invoke(str2);
        }
        return oh5.f0.f319900a;
    }
}
