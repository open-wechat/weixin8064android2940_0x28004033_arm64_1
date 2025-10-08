package com.tencent.mm.plugin.sns.ui;

import android.util.DisplayMetrics;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;

/* loaded from: classes4.dex */
public class wn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f161469d;

    public wn(SnsSightPlayerUI snsSightPlayerUI) {
        this.f161469d = snsSightPlayerUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$9");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        SnsSightPlayerUI snsSightPlayerUI = this.f161469d;
        snsSightPlayerUI.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        if (SnsSightPlayerUI.V6(snsSightPlayerUI) instanceof VideoSightView) {
            ((VideoSightView) SnsSightPlayerUI.V6(snsSightPlayerUI)).setDrawableWidth(displayMetrics.widthPixels);
        }
        ((View) SnsSightPlayerUI.V6(snsSightPlayerUI)).requestLayout();
        ((View) SnsSightPlayerUI.V6(snsSightPlayerUI)).postInvalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$9");
    }
}
