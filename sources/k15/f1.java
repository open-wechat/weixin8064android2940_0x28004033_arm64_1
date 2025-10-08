package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.WSHalfScreenDraggableLayout;

/* loaded from: classes9.dex */
public final class f1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WSHalfScreenDraggableLayout f285644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f285645e;

    public f1(WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout, di5.l lVar) {
        this.f285644d = wSHalfScreenDraggableLayout;
        this.f285645e = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        int iIntValue = num != null ? num.intValue() : 0;
        WSHalfScreenDraggableLayout wSHalfScreenDraggableLayout = this.f285644d;
        wSHalfScreenDraggableLayout.f195695o = iIntValue;
        wSHalfScreenDraggableLayout.requestLayout();
        di5.l dragTranslationListener = wSHalfScreenDraggableLayout.getDragTranslationListener();
        if (dragTranslationListener != null) {
            dragTranslationListener.invoke(Float.valueOf((wSHalfScreenDraggableLayout.getMDialogHeight() - iIntValue) / wSHalfScreenDraggableLayout.f195693m));
        }
        di5.p dragStatusBlock = wSHalfScreenDraggableLayout.getDragStatusBlock();
        if (dragStatusBlock != null) {
            dragStatusBlock.invoke("onHalfScreenHeightIsChanging", WSHalfScreenDraggableLayout.a(wSHalfScreenDraggableLayout));
        }
        di5.l lVar = this.f285645e;
        if (lVar != null) {
        }
    }
}
