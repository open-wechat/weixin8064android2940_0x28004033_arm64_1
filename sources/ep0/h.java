package ep0;

import android.view.ViewGroup;

/* loaded from: classes6.dex */
public final class h extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f222595a;

    public h(g0 g0Var) {
        this.f222595a = g0Var;
    }

    @Override // mo0.a
    public void a(float f16, float f17) {
        g0 g0Var = this.f222595a;
        if (g0Var.R3()) {
            ViewGroup viewGroupP4 = g0Var.p4();
            viewGroupP4.setTranslationX(viewGroupP4.getTranslationX() - f16);
            ViewGroup viewGroupP42 = g0Var.p4();
            viewGroupP42.setTranslationY(viewGroupP42.getTranslationY() - f17);
            g0Var.s4();
        }
    }

    @Override // mo0.a
    public void b() {
        g0 g0Var = this.f222595a;
        if (g0Var.R3()) {
            if (g0Var.p4().getScaleX() <= g0Var.f222592J || g0Var.p4().getScaleY() <= g0Var.f222592J) {
                g0Var.r4();
            } else {
                g0Var.e4();
            }
        }
    }

    @Override // mo0.a
    public void c(float f16, float f17, boolean z16) {
        g0 g0Var = this.f222595a;
        if (g0Var.R3()) {
            float scaleX = g0Var.p4().getScaleX() * f16;
            if (scaleX > 5.0f) {
                scaleX = 5.0f;
            }
            if (scaleX < 0.2f) {
                scaleX = 0.2f;
            }
            g0Var.p4().setScaleX(scaleX);
            g0Var.p4().setScaleY(scaleX);
            g0Var.s4();
        }
    }

    @Override // mo0.a
    public boolean onDown(float f16, float f17) {
        d dVar = (d) this.f222595a.f65158w;
        return dVar != null && dVar.isShown();
    }
}
