package ft0;

import kotlin.jvm.internal.e0;
import oh5.f0;
import x0.p2;

/* loaded from: classes12.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f233344d;

    /* renamed from: e */
    public final /* synthetic */ p2 f233345e;

    /* renamed from: f */
    public final /* synthetic */ e0 f233346f;

    /* renamed from: g */
    public final /* synthetic */ n f233347g;

    /* renamed from: h */
    public final /* synthetic */ int f233348h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(e0 e0Var, p2 p2Var, e0 e0Var2, n nVar, int i16) {
        super(1);
        this.f233344d = e0Var;
        this.f233345e = p2Var;
        this.f233346f = e0Var2;
        this.f233347g = nVar;
        this.f233348h = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0.n animateTo = (v0.n) obj;
        kotlin.jvm.internal.o.g(animateTo, "$this$animateTo");
        float fFloatValue = ((Number) animateTo.b()).floatValue();
        e0 e0Var = this.f233344d;
        float f16 = fFloatValue - e0Var.f292774d;
        p2 p2Var = this.f233345e;
        float fA = p2Var.a(f16);
        e0Var.f292774d = ((Number) animateTo.b()).floatValue();
        this.f233346f.f292774d = ((Number) animateTo.c()).floatValue();
        n nVar = this.f233347g;
        s sVarD = nVar.f233349a.d();
        if (sVarD == null) {
            animateTo.a();
        } else {
            if (n.b(nVar, animateTo, sVarD, this.f233348h, new l(p2Var)) || Math.abs(f16 - fA) > 0.5f) {
                animateTo.a();
            }
        }
        return f0.f319900a;
    }
}
