package j55;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import y45.k3;
import y45.p3;

/* loaded from: classes3.dex */
public final class u implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f277397d;

    public u(j jVar) {
        this.f277397d = jVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("CropLayout", "onAnimationEnd!!", null);
        j jVar = this.f277397d;
        if (jVar != null) {
            TouchMediaPreviewLayout touchMediaPreviewLayout = ((p3) jVar).f429910a;
            touchMediaPreviewLayout.setInScaleAnimation(false);
            touchMediaPreviewLayout.f198064h = true;
            touchMediaPreviewLayout.f198067n = false;
            k3 doubleTapListener = touchMediaPreviewLayout.getDoubleTapListener();
            if (doubleTapListener != null) {
                doubleTapListener.a();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        j jVar = this.f277397d;
        if (jVar != null) {
            ((p3) jVar).f429910a.setInScaleAnimation(true);
        }
    }
}
