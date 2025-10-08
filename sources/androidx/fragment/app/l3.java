package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes10.dex */
public enum l3 {
    REMOVED,
    VISIBLE,
    GONE,
    INVISIBLE;

    public static l3 b(int i16) {
        if (i16 == 0) {
            return VISIBLE;
        }
        if (i16 == 4) {
            return INVISIBLE;
        }
        if (i16 == 8) {
            return GONE;
        }
        throw new IllegalArgumentException("Unknown visibility " + i16);
    }

    public static l3 c(View view) {
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
    }

    public void a(View view) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(view);
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "androidx/fragment/app/SpecialEffectsController$Operation$State", "applyState", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "androidx/fragment/app/SpecialEffectsController$Operation$State", "applyState", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iOrdinal == 2) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(view);
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "androidx/fragment/app/SpecialEffectsController$Operation$State", "applyState", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "androidx/fragment/app/SpecialEffectsController$Operation$State", "applyState", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(view);
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "androidx/fragment/app/SpecialEffectsController$Operation$State", "applyState", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "androidx/fragment/app/SpecialEffectsController$Operation$State", "applyState", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
