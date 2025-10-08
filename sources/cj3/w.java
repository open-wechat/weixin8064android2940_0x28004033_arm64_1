package cj3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes3.dex */
public final class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxCropOperationLayout f24233d;

    public w(WxCropOperationLayout wxCropOperationLayout) {
        this.f24233d = wxCropOperationLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        WxCropOperationLayout wxCropOperationLayout = this.f24233d;
        wxCropOperationLayout.setBgColor(iIntValue);
        wxCropOperationLayout.invalidate();
    }
}
