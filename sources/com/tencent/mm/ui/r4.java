package com.tencent.mm.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryIconViewTipPreference f196412d;

    public r4(FindMoreFriendsUI findMoreFriendsUI, TopStoryIconViewTipPreference topStoryIconViewTipPreference) {
        this.f196412d = topStoryIconViewTipPreference;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryIconViewTipPreference topStoryIconViewTipPreference = this.f196412d;
        View view = topStoryIconViewTipPreference.R1;
        Context context = topStoryIconViewTipPreference.f185100b2;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view, "backgroundColor", context.getColor(R.color.f35332c), context.getColor(R.color.f36327a45), context.getColor(R.color.f35332c));
        objectAnimatorOfInt.setDuration(1000L);
        objectAnimatorOfInt.setEvaluator(new o5.b());
        objectAnimatorOfInt.addListener(new jj(topStoryIconViewTipPreference));
        objectAnimatorOfInt.start();
    }
}
