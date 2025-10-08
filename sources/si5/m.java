package si5;

import wi5.x0;

/* loaded from: classes14.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f356717d;

    /* renamed from: e */
    public final /* synthetic */ jk5.c0 f356718e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, jk5.c0 c0Var) {
        super(0);
        this.f356717d = oVar;
        this.f356718e = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f356717d;
        x0 x0VarL = oVar.l();
        kotlin.jvm.internal.o.f(x0VarL, "getBuiltInsModule(...)");
        return new b0(x0VarL, this.f356718e, new l(oVar));
    }
}
