package cn2;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f25421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(0);
        this.f25421d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f25421d;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(b0Var.f25425f);
        f0Var.d(R.string.csy);
        f0Var.f(R.string.zu);
        f0Var.e(R.string.wx);
        x xVar = new x(b0Var);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.F = xVar;
        aVar.E = new y(b0Var);
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        g0VarA.setOnDismissListener(new z(b0Var));
        return g0VarA;
    }
}
