package n5;

import androidx.transition.Transition;
import androidx.transition.TransitionSet;

/* loaded from: classes12.dex */
public class i1 extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Transition f308794d;

    public i1(TransitionSet transitionSet, Transition transition) {
        this.f308794d = transition;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        this.f308794d.H();
        transition.D(this);
    }
}
