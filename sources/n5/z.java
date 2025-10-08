package n5;

import android.view.View;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class z implements b1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f308898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f308899e;

    public z(c0 c0Var, View view, ArrayList arrayList) {
        this.f308898d = view;
        this.f308899e = arrayList;
    }

    @Override // n5.b1
    public void a(Transition transition) {
    }

    @Override // n5.b1
    public void b(Transition transition) {
    }

    @Override // n5.b1
    public void c(Transition transition) {
    }

    @Override // n5.b1
    public void d(Transition transition) {
        transition.D(this);
        View view = this.f308898d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/transition/FragmentTransitionSupport$2", "onTransitionEnd", "(Landroidx/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/transition/FragmentTransitionSupport$2", "onTransitionEnd", "(Landroidx/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = this.f308899e;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view2 = (View) arrayList2.get(i16);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "androidx/transition/FragmentTransitionSupport$2", "onTransitionEnd", "(Landroidx/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "androidx/transition/FragmentTransitionSupport$2", "onTransitionEnd", "(Landroidx/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
