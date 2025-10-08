package androidx.fragment.app;

import android.transition.Transition;

/* loaded from: classes3.dex */
public class v2 implements Transition.TransitionListener {

    /* renamed from: a */
    public final /* synthetic */ Runnable f7172a;

    public v2(x2 x2Var, Runnable runnable) {
        this.f7172a = runnable;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        this.f7172a.run();
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
    }
}
