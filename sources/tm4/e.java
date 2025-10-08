package tm4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public abstract class e {
    public static final View a(ViewGroup viewGroup, int i16, String str, int i17) {
        View viewA;
        if (i17 > 200) {
            m2.s("ViewTookit", "over max recurrence", null);
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = viewGroup.getChildAt(i18);
            if (childAt != null) {
                if (kotlin.jvm.internal.o.b(childAt.getTag(i16), str)) {
                    return childAt;
                }
                if ((childAt instanceof ViewGroup) && (viewA = a((ViewGroup) childAt, i16, str, i17 + 1)) != null) {
                    return viewA;
                }
            }
        }
        return null;
    }
}
