package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class vh implements y45.k3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f160769a;

    public vh(SnsInfoFlip snsInfoFlip) {
        this.f160769a = snsInfoFlip;
    }

    @Override // y45.k3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$5");
        SnsInfoFlip snsInfoFlip = this.f160769a;
        q84 q84VarK = SnsInfoFlip.K(snsInfoFlip);
        if (q84VarK == null) {
            SnsMethodCalculate.markEndTimeMs("onScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$5");
            return;
        }
        if (q84VarK.f408100e == 6 || snsInfoFlip.R(q84VarK) || q84VarK.f408100e == 2) {
            gx3.w0.f256930a.a(1, SnsInfoFlip.L(snsInfoFlip).getCurrentScale());
        }
        SnsMethodCalculate.markEndTimeMs("onScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$5");
    }

    @Override // y45.k3
    public void onDoubleTap(float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$5");
        SnsInfoFlip snsInfoFlip = this.f160769a;
        q84 q84VarK = SnsInfoFlip.K(snsInfoFlip);
        if (q84VarK == null) {
            SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$5");
            return;
        }
        if (q84VarK.f408100e == 6 || snsInfoFlip.R(q84VarK)) {
            View currentView = snsInfoFlip.getCurrentView();
            if (currentView != null) {
                if (!SnsInfoFlip.L(snsInfoFlip).getAddTouchView()) {
                    tw4.e7 e7VarA = y45.j3.f429866a.a(currentView);
                    if (e7VarA != null) {
                        e7VarA.setInterceptDetach(true);
                        SnsInfoFlip.L(snsInfoFlip).setEnable(true);
                    }
                    SnsInfoFlip.M(snsInfoFlip, currentView);
                }
                SnsInfoFlip.L(snsInfoFlip).e(f16, f17);
            }
        } else {
            SnsInfoFlip.L(snsInfoFlip).setEnable(false);
        }
        SnsMethodCalculate.markEndTimeMs("onDoubleTap", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$5");
    }
}
