package androidx.appcompat.app;

import android.view.View;
import g4.b1;
import g4.f2;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class u extends f2 {

    /* renamed from: a */
    public final /* synthetic */ g0 f5077a;

    public u(g0 g0Var) {
        this.f5077a = g0Var;
    }

    @Override // g4.e2
    public void b(View view) {
        g0 g0Var = this.f5077a;
        g0Var.f4974t.setAlpha(1.0f);
        g0Var.f4977w.d(null);
        g0Var.f4977w = null;
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        g0 g0Var = this.f5077a;
        g0Var.f4974t.setVisibility(0);
        g0Var.f4974t.sendAccessibilityEvent(32);
        if (g0Var.f4974t.getParent() instanceof View) {
            View view2 = (View) g0Var.f4974t.getParent();
            WeakHashMap weakHashMap = o1.f235921a;
            b1.c(view2);
        }
    }
}
