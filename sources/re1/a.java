package re1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public abstract class a {
    public static final void a(ViewGroup viewGroup) {
        int childCount;
        if (viewGroup == null || (childCount = viewGroup.getChildCount()) < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof RecyclerView) {
                childAt.setAccessibilityDelegate(null);
            } else if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
            if (i16 == childCount) {
                return;
            } else {
                i16++;
            }
        }
    }
}
