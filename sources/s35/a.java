package s35;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.n9;

/* loaded from: classes6.dex */
public abstract class a {
    public static void a(View view, int i16, boolean z16) {
        h hVar;
        if (view != null && m.f351716g) {
            View view2 = view;
            while (!(view2 instanceof h)) {
                Object parent = view2.getParent();
                if (parent == null || !(parent instanceof ViewGroup)) {
                    hVar = null;
                    break;
                }
                view2 = (View) parent;
            }
            hVar = (h) view2;
            if (hVar != null) {
                hVar.E(i16, z16);
                return;
            }
            Activity activityA = mt4.a.a(view.getContext());
            if (activityA == null || activityA.getWindow() == null) {
                return;
            }
            activityA.getWindow().setStatusBarColor(i16);
            n9.c(activityA.getWindow(), z16);
        }
    }
}
