package k15;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class e1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ di5.a f285635d;

    /* renamed from: e */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285636e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f285637f;

    /* renamed from: g */
    public final /* synthetic */ ValueAnimator f285638g;

    /* renamed from: h */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f285639h;

    public e1(di5.a aVar, WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout, di5.a aVar2, ValueAnimator valueAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f285635d = aVar;
        this.f285636e = wSHalfScreenDraggableLayout;
        this.f285637f = aVar2;
        this.f285638g = valueAnimator;
        this.f285639h = animatorUpdateListener;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285636e;
        di5.p dragStatusBlock = wSHalfScreenDraggableLayout.getDragStatusBlock();
        if (dragStatusBlock != null) {
            dragStatusBlock.invoke("onHalfScreenHeightDidChange", WSHalfScreenDraggableLayout.a(wSHalfScreenDraggableLayout));
        }
        di5.a aVar = this.f285637f;
        if (aVar != null) {
        }
        ValueAnimator valueAnimator = this.f285638g;
        valueAnimator.removeListener(this);
        valueAnimator.removeUpdateListener(this.f285639h);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        di5.a aVar = this.f285635d;
        if (aVar != null) {
        }
    }
}
