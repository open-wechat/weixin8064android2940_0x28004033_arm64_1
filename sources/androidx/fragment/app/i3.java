package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class i3 extends m3 {

    /* renamed from: h, reason: collision with root package name */
    public final d2 f7036h;

    public i3(l3 l3Var, k3 k3Var, d2 d2Var, c4.h hVar) {
        super(l3Var, k3Var, d2Var.f6980c, hVar);
        this.f7036h = d2Var;
    }

    @Override // androidx.fragment.app.m3
    public void b() {
        if (!this.f7081g) {
            if (FragmentManager.isLoggingEnabled(2)) {
                toString();
            }
            this.f7081g = true;
            Iterator it = ((ArrayList) this.f7078d).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f7036h.j();
    }

    @Override // androidx.fragment.app.m3
    public void d() {
        if (this.f7076b == k3.ADDING) {
            d2 d2Var = this.f7036h;
            Fragment fragment = d2Var.f6980c;
            View viewFindFocus = fragment.mView.findFocus();
            if (viewFindFocus != null) {
                fragment.setFocusedView(viewFindFocus);
                if (FragmentManager.isLoggingEnabled(2)) {
                    viewFindFocus.toString();
                    fragment.toString();
                }
            }
            View viewRequireView = this.f7077c.requireView();
            if (viewRequireView.getParent() == null) {
                d2Var.a();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewRequireView, arrayList.toArray(), "androidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation", "onStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewRequireView.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewRequireView, "androidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation", "onStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(viewRequireView, arrayList2.toArray(), "androidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation", "onStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewRequireView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewRequireView, "androidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation", "onStart", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            float postOnViewCreatedAlpha = fragment.getPostOnViewCreatedAlpha();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(postOnViewCreatedAlpha));
            Collections.reverse(arrayList3);
            ie0.a.d(viewRequireView, arrayList3.toArray(), "androidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation", "onStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewRequireView.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(viewRequireView, "androidx/fragment/app/SpecialEffectsController$FragmentStateManagerOperation", "onStart", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }
}
