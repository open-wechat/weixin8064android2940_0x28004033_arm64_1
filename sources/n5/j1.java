package n5;

import androidx.transition.Transition;
import androidx.transition.TransitionSet;

/* loaded from: classes12.dex */
public class j1 extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final TransitionSet f308808d;

    public j1(TransitionSet transitionSet) {
        this.f308808d = transitionSet;
    }

    @Override // n5.d1, n5.b1
    public void b(Transition transition) {
        TransitionSet transitionSet = this.f308808d;
        if (transitionSet.N) {
            return;
        }
        transitionSet.R();
        transitionSet.N = true;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        TransitionSet transitionSet = this.f308808d;
        int i16 = transitionSet.M - 1;
        transitionSet.M = i16;
        if (i16 == 0) {
            transitionSet.N = false;
            transitionSet.r();
        }
        transition.D(this);
    }
}
