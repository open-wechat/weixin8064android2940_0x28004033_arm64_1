package androidx.appcompat.app;

import android.view.View;
import android.widget.PopupWindow;
import g4.b1;
import g4.f2;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class x extends f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f5082a;

    public x(y yVar) {
        this.f5082a = yVar;
    }

    @Override // g4.e2
    public void b(View view) {
        y yVar = this.f5082a;
        yVar.f5089b.f4974t.setVisibility(8);
        g0 g0Var = yVar.f5089b;
        PopupWindow popupWindow = g0Var.f4975u;
        if (popupWindow != null) {
            popupWindow.dismiss();
        } else if (g0Var.f4974t.getParent() instanceof View) {
            View view2 = (View) yVar.f5089b.f4974t.getParent();
            WeakHashMap weakHashMap = o1.f235921a;
            b1.c(view2);
        }
        yVar.f5089b.f4974t.removeAllViews();
        yVar.f5089b.f4977w.d(null);
        yVar.f5089b.f4977w = null;
    }
}
