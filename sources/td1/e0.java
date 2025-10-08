package td1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;

/* loaded from: classes9.dex */
public class e0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DragFeatureView f363639d;

    public e0(DragFeatureView dragFeatureView) {
        this.f363639d = dragFeatureView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        DragFeatureView dragFeatureView = this.f363639d;
        dragFeatureView.removeView(dragFeatureView.f85860o);
        dragFeatureView.i();
        dragFeatureView.setRubbishViewVisible(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
