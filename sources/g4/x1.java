package g4;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class x1 {
    public static final View a(ViewGroup viewGroup, int i16) {
        View childAt = viewGroup.getChildAt(i16);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: " + i16 + ", Size: " + viewGroup.getChildCount());
    }
}
