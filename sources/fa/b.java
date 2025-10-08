package fa;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.ExpandableTransformationBehavior;

/* loaded from: classes12.dex */
public class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ExpandableTransformationBehavior f227575d;

    public b(ExpandableTransformationBehavior expandableTransformationBehavior) {
        this.f227575d = expandableTransformationBehavior;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f227575d.f26259e = null;
    }
}
