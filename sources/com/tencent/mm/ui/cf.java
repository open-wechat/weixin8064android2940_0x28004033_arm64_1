package com.tencent.mm.ui;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class cf implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f186462d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayout f186463e;

    /* renamed from: f */
    public final /* synthetic */ MultiTalkRoomPopupNavV2 f186464f;

    public cf(int i16, LinearLayout linearLayout, float f16, float f17, MultiTalkRoomPopupNavV2 multiTalkRoomPopupNavV2) {
        this.f186462d = i16;
        this.f186463e = linearLayout;
        this.f186464f = multiTalkRoomPopupNavV2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        LinearLayout linearLayout = this.f186463e;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = (int) (this.f186462d * animatedFraction);
        linearLayout.setLayoutParams(layoutParams);
        float f16 = 90.0f + (180.0f * animatedFraction);
        WeImageView weImageView = this.f186464f.f185417e;
        if (weImageView == null) {
            return;
        }
        weImageView.setRotation(f16);
    }
}
