package bk2;

import android.widget.PopupWindow;
import wq4.ku1;
import wq4.ou1;

/* loaded from: classes3.dex */
public final class g implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yj2.x0 f16691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ou1 f16692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ uo.a f16693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f16694g;

    public g(yj2.x0 x0Var, ou1 ou1Var, uo.a aVar, i iVar) {
        this.f16691d = x0Var;
        this.f16692e = ou1Var;
        this.f16693f = aVar;
        this.f16694g = iVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        yj2.x0 x0Var = this.f16691d;
        ku1 ku1Var = (ku1) this.f16692e.getCustom(0);
        if (ku1Var != null) {
            ku1Var.getString(6);
        }
        x0Var.getClass();
        x0Var.f437377d.setBackground(null);
        this.f16693f.f374546x = true;
        yj2.o oVar = this.f16694g.f16719s;
        if (oVar != null) {
            to.p pVarI = ((yj2.o0) oVar).i();
            y1 y1Var = (y1) this.f16694g.W0(y1.class);
            if (y1Var != null) {
                y1Var.f16815r.performClick();
            }
            pVarI.f366092d.L.b(2);
            pVarI.e();
        }
    }
}
