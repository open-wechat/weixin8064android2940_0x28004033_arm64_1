package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public final class l extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMMSightRecordButton f140561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f140562e;

    public l(ImproveMMSightRecordButton improveMMSightRecordButton, boolean z16) {
        this.f140561d = improveMMSightRecordButton;
        this.f140562e = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("match max progress to play reverse ani, ani end ");
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f140561d;
        sb6.append(improveMMSightRecordButton.f140359u);
        sb6.append(", ");
        sb6.append(improveMMSightRecordButton.f140344J);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", sb6.toString(), null);
        if (!improveMMSightRecordButton.f140344J) {
            improveMMSightRecordButton.f140359u = false;
            return;
        }
        if (!improveMMSightRecordButton.f140359u) {
            u3 u3Var = improveMMSightRecordButton.f140354p;
            if (u3Var != null) {
                ((ki3.v2) u3Var).a();
                return;
            }
            return;
        }
        improveMMSightRecordButton.f140359u = false;
        b2 b2Var = improveMMSightRecordButton.F;
        if (b2Var != null) {
            b2Var.a(this.f140562e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "match max progress to play reverse ani, ani start", null);
        int i16 = ImproveMMSightRecordButton.L;
        this.f140561d.e();
    }
}
