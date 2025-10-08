package bf;

/* loaded from: classes8.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f14859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(o0 o0Var, int i16) {
        super(0);
        this.f14859d = o0Var;
        this.f14860e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String strA = c.a(this.f14860e);
        o0 o0Var = this.f14859d;
        o0Var.getClass();
        t21.h hVarC = o0Var.f14945e.c();
        j0 j0Var = new j0(strA);
        t21.l lVar = hVarC.f360319c;
        if (lVar != null) {
            hVarC.f360318b.g(new s21.j(hVarC.a(lVar), hVarC.f360319c.f360334a, strA), j0Var);
        }
        return oh5.f0.f319900a;
    }
}
