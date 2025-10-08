package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.transition.Visibility;

/* loaded from: classes11.dex */
public class b2 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ r1 f308749d;

    /* renamed from: e */
    public final /* synthetic */ View f308750e;

    public b2(Visibility visibility, r1 r1Var, View view) {
        this.f308749d = r1Var;
        this.f308750e = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f308749d.a(this.f308750e);
    }
}
