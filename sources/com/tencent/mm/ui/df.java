package com.tencent.mm.ui;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class df implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f195402d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayout f195403e;

    /* renamed from: f */
    public final /* synthetic */ MultiTalkRoomPopupNavV2 f195404f;

    public df(int i16, int i17, LinearLayout linearLayout, float f16, float f17, MultiTalkRoomPopupNavV2 multiTalkRoomPopupNavV2) {
        this.f195402d = i16;
        this.f195403e = linearLayout;
        this.f195404f = multiTalkRoomPopupNavV2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        float f16 = this.f195402d + ((0 - r0) * animatedFraction);
        LinearLayout linearLayout = this.f195403e;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = (int) f16;
        linearLayout.setLayoutParams(layoutParams);
        float f17 = 270.0f + ((-180.0f) * animatedFraction);
        WeImageView weImageView = this.f195404f.f185417e;
        if (weImageView == null) {
            return;
        }
        weImageView.setRotation(f17);
    }
}
