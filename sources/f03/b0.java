package f03;

import android.graphics.Insets;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f224807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var) {
        super(0);
        this.f224807d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        e0 e0Var = this.f224807d;
        x0 x0Var = e0Var.f224817g;
        if (x0Var != null) {
            x0Var.setVisibility(8);
            x0Var.setActivitySecure(false);
        }
        e0Var.f224814d.clearFocus();
        o oVar = (o) e0Var.f224816f;
        oVar.getClass();
        oVar.f224867a.e(Insets.of(0, 0, 0, 0));
        x0 x0Var2 = e0Var.f224817g;
        if (x0Var2 != null) {
            x0Var2.post(new a0(e0Var));
        }
        return oh5.f0.f319900a;
    }
}
