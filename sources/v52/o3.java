package v52;

/* loaded from: classes4.dex */
public final class o3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b5 f378599a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b5 f378600b;

    public o3(b5 b5Var, b5 b5Var2) {
        this.f378599a = b5Var;
        this.f378600b = b5Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            b5 b5Var = this.f378599a;
            if (b5Var != null) {
                b5Var.a(null);
                return f0Var;
            }
        } else {
            b5 b5Var2 = this.f378600b;
            if (b5Var2 != null) {
                b5Var2.a(Integer.valueOf(fVar.f66521b));
                return f0Var;
            }
        }
        return null;
    }
}
