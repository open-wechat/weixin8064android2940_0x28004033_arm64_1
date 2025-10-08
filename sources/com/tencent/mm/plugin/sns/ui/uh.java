package com.tencent.mm.plugin.sns.ui;

import android.view.ScaleGestureDetector;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class uh implements y45.m3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f160699d;

    public uh(SnsInfoFlip snsInfoFlip) {
        this.f160699d = snsInfoFlip;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        SnsMethodCalculate.markStartTimeMs("onScale", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
        SnsMethodCalculate.markEndTimeMs("onScale", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        SnsMethodCalculate.markStartTimeMs("onScaleBegin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
        SnsInfoFlip snsInfoFlip = this.f160699d;
        q84 q84VarK = SnsInfoFlip.K(snsInfoFlip);
        if (q84VarK == null) {
            SnsMethodCalculate.markEndTimeMs("onScaleBegin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
            return true;
        }
        if (q84VarK.f408100e == 6 || snsInfoFlip.R(q84VarK)) {
            View currentView = snsInfoFlip.getCurrentView();
            if (currentView != null) {
                tw4.e7 e7VarA = y45.j3.f429866a.a(currentView);
                if (e7VarA != null) {
                    e7VarA.setInterceptDetach(true);
                    SnsInfoFlip.L(snsInfoFlip).setEnable(true);
                }
                SnsInfoFlip.M(snsInfoFlip, currentView);
            }
        } else {
            SnsInfoFlip.L(snsInfoFlip).setEnable(false);
        }
        SnsMethodCalculate.markEndTimeMs("onScaleBegin", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        SnsMethodCalculate.markStartTimeMs("onScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
        SnsInfoFlip snsInfoFlip = this.f160699d;
        q84 q84VarK = SnsInfoFlip.K(snsInfoFlip);
        if (q84VarK == null) {
            SnsMethodCalculate.markEndTimeMs("onScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
            return;
        }
        if (q84VarK.f408100e == 6 || snsInfoFlip.R(q84VarK) || q84VarK.f408100e == 2) {
            gx3.w0.f256930a.a(2, SnsInfoFlip.L(snsInfoFlip).getCurrentScale());
        }
        SnsMethodCalculate.markEndTimeMs("onScaleEnd", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$4");
    }
}
