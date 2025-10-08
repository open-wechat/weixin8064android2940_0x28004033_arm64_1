package com.tencent.mm.plugin.sns.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ys implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsTimelineImgBottomBar f161753d;

    /* renamed from: e */
    public final /* synthetic */ View.OnClickListener f161754e;

    public ys(SnsTimelineImgBottomBar snsTimelineImgBottomBar, View.OnClickListener onClickListener) {
        this.f161753d = snsTimelineImgBottomBar;
        this.f161754e = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar$setLivePhotoTagClickCallback$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsTimelineImgBottomBar$setLivePhotoTagClickCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsTimelineImgBottomBar.f157743f;
        SnsMethodCalculate.markStartTimeMs("access$getLivePhotoPlayTagView$p", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        SnsTimelineImgBottomBar snsTimelineImgBottomBar = this.f161753d;
        SnsLivePlayButton snsLivePlayButton = snsTimelineImgBottomBar.f157744d;
        SnsMethodCalculate.markEndTimeMs("access$getLivePhotoPlayTagView$p", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        snsLivePlayButton.getClass();
        SnsMethodCalculate.markStartTimeMs("feedbackClick", "com.tencent.mm.plugin.sns.ui.SnsLivePlayButton");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - snsLivePlayButton.f157487d < snsLivePlayButton.f157488e) {
            SnsMethodCalculate.markEndTimeMs("feedbackClick", "com.tencent.mm.plugin.sns.ui.SnsLivePlayButton");
        } else {
            snsLivePlayButton.f157487d = jCurrentTimeMillis;
            snsLivePlayButton.performHapticFeedback(1, 2);
            SnsMethodCalculate.markEndTimeMs("feedbackClick", "com.tencent.mm.plugin.sns.ui.SnsLivePlayButton");
        }
        SnsMethodCalculate.markStartTimeMs("access$getLivePhotoPlayTagView$p", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        SnsMethodCalculate.markEndTimeMs("access$getLivePhotoPlayTagView$p", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        SnsLivePlayButton snsLivePlayButton2 = snsTimelineImgBottomBar.f157744d;
        snsLivePlayButton2.getClass();
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.SnsLivePlayButton");
        snsLivePlayButton2.clearAnimation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(snsLivePlayButton2, (Property<SnsLivePlayButton, Float>) View.SCALE_X, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(snsLivePlayButton2, (Property<SnsLivePlayButton, Float>) View.SCALE_Y, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(snsLivePlayButton2, (Property<SnsLivePlayButton, Float>) View.SCALE_X, 0.9f, 0.9f);
        objectAnimatorOfFloat3.setDuration(50L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(snsLivePlayButton2, (Property<SnsLivePlayButton, Float>) View.SCALE_X, 0.9f, 1.0f);
        objectAnimatorOfFloat4.setDuration(150L);
        objectAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(snsLivePlayButton2, (Property<SnsLivePlayButton, Float>) View.SCALE_Y, 0.9f, 1.0f);
        objectAnimatorOfFloat5.setDuration(150L);
        objectAnimatorOfFloat5.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, objectAnimatorOfFloat3, animatorSet2);
        animatorSet3.start();
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.SnsLivePlayButton");
        this.f161754e.onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsTimelineImgBottomBar$setLivePhotoTagClickCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar$setLivePhotoTagClickCallback$1");
    }
}
