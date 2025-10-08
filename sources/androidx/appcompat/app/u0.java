package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import g4.b1;
import g4.f2;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class u0 extends f2 {

    /* renamed from: a */
    public final /* synthetic */ y0 f5078a;

    public u0(y0 y0Var) {
        this.f5078a = y0Var;
    }

    @Override // g4.e2
    public void b(View view) {
        View view2;
        y0 y0Var = this.f5078a;
        if (y0Var.f5105p && (view2 = y0Var.f5097h) != null) {
            view2.setTranslationY(0.0f);
            y0Var.f5094e.setTranslationY(0.0f);
        }
        y0Var.f5094e.setVisibility(8);
        y0Var.f5094e.setTransitioning(false);
        y0Var.f5110u = null;
        k0.a aVar = y0Var.f5101l;
        if (aVar != null) {
            aVar.d(y0Var.f5100k);
            y0Var.f5100k = null;
            y0Var.f5101l = null;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = y0Var.f5093d;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            b1.c(actionBarOverlayLayout);
        }
    }
}
