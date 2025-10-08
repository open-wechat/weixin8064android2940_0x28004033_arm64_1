package com.tencent.mm.plugin.exdevice.ui;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class w6 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ExdeviceRankListHeaderView f94170a;

    public w6(ExdeviceRankListHeaderView exdeviceRankListHeaderView) {
        this.f94170a = exdeviceRankListHeaderView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ExdeviceRankListHeaderView exdeviceRankListHeaderView = this.f94170a;
        exdeviceRankListHeaderView.f93812h.reset();
        com.tencent.mm.sdk.platformtools.x3.i(exdeviceRankListHeaderView.f93813i, 4000L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f94170a.f93809e.setVisibility(0);
    }
}
