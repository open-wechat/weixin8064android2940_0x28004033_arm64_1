package h21;

/* loaded from: classes4.dex */
public class c1 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f258130d;

    public c1(e1 e1Var) {
        this.f258130d = e1Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        e1 e1Var = this.f258130d;
        if (e1Var == null) {
            return 0;
        }
        e1Var.a(i16, i17, str, oVar);
        return 0;
    }
}
