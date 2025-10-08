package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes3.dex */
public abstract class l3 extends k2 {

    /* renamed from: g */
    public boolean f7827g = true;

    public void A(h3 h3Var) {
    }

    public void B(h3 h3Var) {
    }

    public void C(h3 h3Var) {
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean a(h3 h3Var, j2 j2Var, j2 j2Var2) {
        int i16;
        int i17;
        return (j2Var == null || ((i16 = j2Var.f7793a) == (i17 = j2Var2.f7793a) && j2Var.f7794b == j2Var2.f7794b)) ? t(h3Var) : v(h3Var, i16, j2Var.f7794b, i17, j2Var2.f7794b);
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean b(h3 h3Var, h3 h3Var2, j2 j2Var, j2 j2Var2) {
        int i16;
        int i17;
        int i18 = j2Var.f7793a;
        int i19 = j2Var.f7794b;
        if (h3Var2.shouldIgnore()) {
            int i26 = j2Var.f7793a;
            i17 = j2Var.f7794b;
            i16 = i26;
        } else {
            i16 = j2Var2.f7793a;
            i17 = j2Var2.f7794b;
        }
        return u(h3Var, h3Var2, i18, i19, i16, i17);
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean c(h3 h3Var, j2 j2Var, j2 j2Var2) {
        int i16 = j2Var.f7793a;
        int i17 = j2Var.f7794b;
        View view = h3Var.itemView;
        int left = j2Var2 == null ? view.getLeft() : j2Var2.f7793a;
        int top = j2Var2 == null ? view.getTop() : j2Var2.f7794b;
        if (h3Var.isRemoved() || (i16 == left && i17 == top)) {
            return w(h3Var);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return v(h3Var, i16, i17, left, top);
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean d(h3 h3Var, j2 j2Var, j2 j2Var2) {
        int i16 = j2Var.f7793a;
        int i17 = j2Var2.f7793a;
        if (i16 != i17 || j2Var.f7794b != j2Var2.f7794b) {
            return v(h3Var, i16, j2Var.f7794b, i17, j2Var2.f7794b);
        }
        x(h3Var);
        return false;
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean f(h3 h3Var) {
        return !this.f7827g || h3Var.isInvalid();
    }

    public abstract boolean t(h3 h3Var);

    public abstract boolean u(h3 h3Var, h3 h3Var2, int i16, int i17, int i18, int i19);

    public abstract boolean v(h3 h3Var, int i16, int i17, int i18, int i19);

    public abstract boolean w(h3 h3Var);

    public final void x(h3 h3Var) {
        z(h3Var);
        h(h3Var);
    }

    public final void y(h3 h3Var) {
        B(h3Var);
        h(h3Var);
    }

    public void z(h3 h3Var) {
    }
}
