package fa;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.FabTransformationBehavior;
import s9.i;
import s9.j;

/* loaded from: classes12.dex */
public class f extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ j f227582d;

    public f(FabTransformationBehavior fabTransformationBehavior, j jVar) {
        this.f227582d = jVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        j jVar = this.f227582d;
        i revealInfo = jVar.getRevealInfo();
        revealInfo.f354042c = Float.MAX_VALUE;
        jVar.setRevealInfo(revealInfo);
    }
}
