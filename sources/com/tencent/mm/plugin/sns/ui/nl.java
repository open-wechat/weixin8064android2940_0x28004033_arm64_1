package com.tencent.mm.plugin.sns.ui;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nl implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ SnsOnlineVideoActivity f160033d;

    public nl(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f160033d = snsOnlineVideoActivity;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f160033d;
        SnsOnlineVideoActivity.Q6(snsOnlineVideoActivity).getViewTreeObserver().removeOnPreDrawListener(this);
        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        com.tencent.mm.ui.tools.n3 n3Var = snsOnlineVideoActivity.f157562y;
        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        if (n3Var != null) {
            SnsOnlineVideoActivity.K6(snsOnlineVideoActivity).setThumbViewScaleType(ImageView.ScaleType.FIT_CENTER);
            SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            com.tencent.mm.ui.tools.n3 n3Var2 = snsOnlineVideoActivity.f157562y;
            SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            FrameLayout frameLayoutQ6 = SnsOnlineVideoActivity.Q6(snsOnlineVideoActivity);
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            ImageView imageView = snsOnlineVideoActivity.f157552r;
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            n3Var2.c(frameLayoutQ6, imageView, new ml(this));
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$15");
        return true;
    }
}
