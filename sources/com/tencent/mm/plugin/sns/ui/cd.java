package com.tencent.mm.plugin.sns.ui;

import android.util.DisplayMetrics;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes14.dex */
public class cd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingTestUI f158303d;

    public cd(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f158303d = snsAdNativeLandingTestUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$6");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f158303d;
        if (snsAdNativeLandingTestUI.getContext() instanceof MMActivity) {
            ((MMActivity) snsAdNativeLandingTestUI.getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).setDrawableWidth(displayMetrics.widthPixels);
        }
        SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).requestLayout();
        SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).postInvalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$6");
    }
}
