package com.tencent.mm.plugin.sns.ad.widget.living;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AdLivingStreamContainer adLivingStreamContainer) {
        super(0);
        this.f153934d = adLivingStreamContainer;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onLiveFinishCallback$1");
        AdLivingStreamContainer adLivingStreamContainer = this.f153934d;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onLiveFinishCallback$1");
        try {
            adLivingStreamContainer.setMIsPlayCompleted(true);
            adLivingStreamContainer.getMmHandler().removeCallbacksAndMessages(null);
            SnsMethodCalculate.markStartTimeMs("access$getMIsPlayerPaused$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            boolean z16 = adLivingStreamContainer.D;
            SnsMethodCalculate.markEndTimeMs("access$getMIsPlayerPaused$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            if (!z16) {
                adLivingStreamContainer.f();
            }
            FrameLayout mPlayerContainerBackground = adLivingStreamContainer.getMPlayerContainerBackground();
            if (mPlayerContainerBackground != null) {
                mPlayerContainerBackground.setVisibility(8);
            }
            ImageView mStatusIcon = adLivingStreamContainer.getMStatusIcon();
            if (mStatusIcon != null) {
                mStatusIcon.setVisibility(0);
            }
            FrameLayout mPlayerContainer = adLivingStreamContainer.getMPlayerContainer();
            if (mPlayerContainer != null) {
                mPlayerContainer.setVisibility(8);
            }
            ProgressBar mLoading = adLivingStreamContainer.getMLoading();
            if (mLoading != null) {
                mLoading.setVisibility(8);
            }
            SnsMethodCalculate.markStartTimeMs("access$getMWallpaperImageView$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            ImageView imageView = adLivingStreamContainer.L;
            SnsMethodCalculate.markEndTimeMs("access$getMWallpaperImageView$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            SnsMethodCalculate.markStartTimeMs("access$getMFrontImageView$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            ImageView imageView2 = adLivingStreamContainer.M;
            SnsMethodCalculate.markEndTimeMs("access$getMFrontImageView$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamContainer", "onLiveFinishCallback, exp is" + th6, null);
        }
        m2.j("MicroMsg.AdLivingStreamContainer", "onLiveFinishCallback", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onLiveFinishCallback$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$onLiveFinishCallback$1");
        return f0Var;
    }
}
