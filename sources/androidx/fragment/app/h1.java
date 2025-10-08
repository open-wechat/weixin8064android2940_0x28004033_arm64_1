package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class h1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f7001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f7002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Fragment f7003f;

    public h1(FragmentManager fragmentManager, ViewGroup viewGroup, View view, Fragment fragment) {
        this.f7001d = viewGroup;
        this.f7002e = view;
        this.f7003f = fragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f7001d.endViewTransition(this.f7002e);
        animator.removeListener(this);
        Fragment fragment = this.f7003f;
        View view = fragment.mView;
        if (view == null || !fragment.mHidden) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/fragment/app/FragmentManager$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/fragment/app/FragmentManager$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
