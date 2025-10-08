package uw0;

import wd1.b2;
import wd1.c2;
import wd1.g2;

/* loaded from: classes6.dex */
public final class b0 implements c2 {

    /* renamed from: a */
    public final /* synthetic */ c0 f376293a;

    public b0(c0 c0Var) {
        this.f376293a = c0Var;
    }

    @Override // wd1.c2
    public void a(b2 b2Var) {
        c0 c0Var = this.f376293a;
        g2 g2Var = c0Var.f376299f;
        if (g2Var != null) {
            g2Var.a(this);
        }
        a0 a0Var = c0Var.f376300g;
        if (a0Var != null) {
            a0Var.onDismiss();
        }
    }
}
