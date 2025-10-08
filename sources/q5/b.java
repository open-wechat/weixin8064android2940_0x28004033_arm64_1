package q5;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class b {
    public static View a(View view, int i16) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View viewFindViewById = viewGroup.getChildAt(i17).findViewById(i16);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }
}
