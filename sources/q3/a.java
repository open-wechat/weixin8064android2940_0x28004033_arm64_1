package q3;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g4.n0;
import g4.o1;
import g4.v2;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class a implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f332802a;

    public a(CoordinatorLayout coordinatorLayout) {
        this.f332802a = coordinatorLayout;
    }

    @Override // g4.n0
    public v2 a(View view, v2 v2Var) {
        CoordinatorLayout coordinatorLayout = this.f332802a;
        if (!f4.c.a(coordinatorLayout.f6674s, v2Var)) {
            coordinatorLayout.f6674s = v2Var;
            boolean z16 = v2Var != null && v2Var.e() > 0;
            coordinatorLayout.f6675t = z16;
            coordinatorLayout.setWillNotDraw(!z16 && coordinatorLayout.getBackground() == null);
            if (!v2Var.f235962a.n()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = coordinatorLayout.getChildAt(i16);
                    WeakHashMap weakHashMap = o1.f235921a;
                    if (x0.b(childAt) && ((androidx.coordinatorlayout.widget.c) childAt.getLayoutParams()).f6681a != null && v2Var.f235962a.n()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return v2Var;
    }
}
