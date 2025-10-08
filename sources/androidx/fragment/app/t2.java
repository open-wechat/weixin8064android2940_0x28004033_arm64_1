package androidx.fragment.app;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class t2 implements Transition.TransitionListener {

    /* renamed from: a */
    public final /* synthetic */ View f7155a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f7156b;

    public t2(x2 x2Var, View view, ArrayList arrayList) {
        this.f7155a = view;
        this.f7156b = arrayList;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        View view = this.f7155a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/fragment/app/FragmentTransitionCompat21$2", "onTransitionEnd", "(Landroid/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/fragment/app/FragmentTransitionCompat21$2", "onTransitionEnd", "(Landroid/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = this.f7156b;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view2 = (View) arrayList2.get(i16);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "androidx/fragment/app/FragmentTransitionCompat21$2", "onTransitionEnd", "(Landroid/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "androidx/fragment/app/FragmentTransitionCompat21$2", "onTransitionEnd", "(Landroid/transition/Transition;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        transition.removeListener(this);
        transition.addListener(this);
    }
}
