package g4;

import android.view.ViewGroup;

/* loaded from: classes12.dex */
public abstract class t1 {
    public static int a(ViewGroup viewGroup) {
        return viewGroup.getNestedScrollAxes();
    }

    public static boolean b(ViewGroup viewGroup) {
        return viewGroup.isTransitionGroup();
    }

    public static void c(ViewGroup viewGroup, boolean z16) {
        viewGroup.setTransitionGroup(z16);
    }
}
