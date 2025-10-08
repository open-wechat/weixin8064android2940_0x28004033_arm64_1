package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class f0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ long f140527d;

    /* renamed from: e */
    public final /* synthetic */ MMSightRecordButton f140528e;

    public f0(MMSightRecordButton mMSightRecordButton, long j16) {
        this.f140528e = mMSightRecordButton;
        this.f140527d = j16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        MMSightRecordButton mMSightRecordButton = this.f140528e;
        if (mMSightRecordButton.f140391d > 0 && this.f140527d <= 500 && !mMSightRecordButton.f140398n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "on Simple Tap, isDispatchSimpleTap: %s, isDispatchLongPress: %s", Boolean.valueOf(mMSightRecordButton.f140397m), Boolean.valueOf(mMSightRecordButton.f140398n));
            mMSightRecordButton.f140397m = true;
            if (mMSightRecordButton.f140398n) {
                return;
            }
            MMSightRecordButton.a(mMSightRecordButton);
            j0 j0Var = mMSightRecordButton.f140409y;
            if (j0Var != null) {
                j0Var.a();
                return;
            }
            return;
        }
        if (mMSightRecordButton.f140398n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "on Long Press finish \uff0cisRecordIng:%b", Boolean.valueOf(mMSightRecordButton.f140396i));
            if (mMSightRecordButton.f140396i) {
                mMSightRecordButton.f140396i = false;
            }
            h0 h0Var = mMSightRecordButton.f140410z;
            if (h0Var != null) {
                h0Var.c();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "error action up", null);
        if (mMSightRecordButton.f140396i) {
            MMSightRecordButton.a(mMSightRecordButton);
        }
        g0 g0Var = mMSightRecordButton.B;
        if (g0Var != null) {
            k3 k3Var = (k3) g0Var;
            k3Var.getClass();
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestCaptureUiEvent", "onErrorUp: %s", c4.b(true));
            SightCaptureUI sightCaptureUI = k3Var.f140560a;
            w63.m mVar = sightCaptureUI.f140432n;
            if (mVar != null) {
                mVar.cancel();
                if (sightCaptureUI.f140425e == 0) {
                    SightCaptureUI.K6(sightCaptureUI);
                }
            }
        }
    }
}
