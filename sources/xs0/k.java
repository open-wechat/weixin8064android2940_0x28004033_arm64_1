package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.b7;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f427401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.mj_template.sns.compose.widget.y f427402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b2 b2Var, com.tencent.mm.mj_template.sns.compose.widget.y yVar) {
        super(0);
        this.f427401d = b2Var;
        this.f427402e = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427401d;
        b2Var.T3().dismiss();
        os0.d dVarX3 = b2Var.X3();
        j jVar = new j(b2Var, this.f427402e);
        os0.v vVar = (os0.v) dVarX3;
        kotlinx.coroutines.l.d(vVar.f322060g.getMainScope(), null, null, new os0.n(vVar.f322060g, b2Var.a4(), vVar, jVar, null), 3, null);
        b7 b7VarU3 = b2Var.U3();
        if (b7VarU3 != null) {
            b7VarU3.b(kk3.o0.f290967i);
        }
        return oh5.f0.f319900a;
    }
}
