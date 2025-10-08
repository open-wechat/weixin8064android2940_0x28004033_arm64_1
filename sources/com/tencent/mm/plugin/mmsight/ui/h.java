package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

/* loaded from: classes13.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMMSightRecordButton f140539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f140540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f140541f;

    public h(ImproveMMSightRecordButton improveMMSightRecordButton, boolean z16, ViewPropertyAnimator viewPropertyAnimator) {
        this.f140539d = improveMMSightRecordButton;
        this.f140540e = z16;
        this.f140541f = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "outerView ani end", null);
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f140539d;
        ImproveMMSightCircularCustomProgressBar improveMMSightCircularCustomProgressBar = improveMMSightRecordButton.f140348g;
        if (improveMMSightCircularCustomProgressBar != null) {
            improveMMSightCircularCustomProgressBar.setVisibility(0);
        }
        StringBuilder sb6 = new StringBuilder("startProgress ");
        sb6.append(improveMMSightRecordButton.D);
        sb6.append(", ");
        sb6.append(improveMMSightRecordButton.E);
        sb6.append(", ");
        sb6.append(improveMMSightRecordButton.isEnabled());
        sb6.append(", ");
        boolean z16 = this.f140540e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ImproveMMSightRecordButton", sb6.toString(), new Object[0]);
        if (improveMMSightRecordButton.f140358t) {
            improveMMSightRecordButton.G = System.currentTimeMillis();
            if (z16) {
                r rVar = improveMMSightRecordButton.f140352n;
                if (rVar != null) {
                    ((ki3.w2) rVar).f290304a.l(true);
                }
            } else {
                r rVar2 = improveMMSightRecordButton.f140352n;
                if (rVar2 != null) {
                    ((ki3.w2) rVar2).f290304a.l(false);
                }
            }
            improveMMSightRecordButton.f140359u = true;
            ImproveMMSightCircularProgressBar improveMMSightCircularProgressBar = improveMMSightRecordButton.f140347f;
            if (improveMMSightCircularProgressBar != null) {
                improveMMSightCircularProgressBar.setVisibility(0);
            }
            ImproveMMSightCircularProgressBar improveMMSightCircularProgressBar2 = improveMMSightRecordButton.f140347f;
            if (improveMMSightCircularProgressBar2 != null) {
                int i16 = improveMMSightRecordButton.D;
                int i17 = improveMMSightRecordButton.E;
                m mVar = new m(improveMMSightRecordButton);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightCircularProgressBar", "setInitData >> " + i16 + ", " + i17, null);
                improveMMSightCircularProgressBar2.f140340o = (float) i16;
                improveMMSightCircularProgressBar2.f140341p = (float) i17;
                improveMMSightCircularProgressBar2.f140338m = mVar;
            }
            ImproveMMSightCircularProgressBar improveMMSightCircularProgressBar3 = improveMMSightRecordButton.f140347f;
            if (improveMMSightCircularProgressBar3 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightCircularProgressBar", "startProgress", null);
                q qVar = improveMMSightCircularProgressBar3.f140343r;
                if (qVar != null) {
                    qVar.f140605j = false;
                    kotlinx.coroutines.q2 q2Var = qVar.f140599d;
                    if (q2Var != null) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                    qVar.f140599d = null;
                    qVar.f140602g = 0L;
                    qVar.f140606k = null;
                    improveMMSightCircularProgressBar3.f140343r = null;
                }
                q qVar2 = new q(improveMMSightCircularProgressBar3.f140340o, improveMMSightCircularProgressBar3.f140341p);
                qVar2.f140606k = new d(improveMMSightCircularProgressBar3);
                qVar2.f140602g = System.currentTimeMillis();
                qVar2.f140605j = true;
                kotlinx.coroutines.q2 q2Var2 = qVar2.f140599d;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
                qVar2.f140599d = kotlinx.coroutines.l.d(qVar2.f140598c, null, null, new o(qVar2, null), 3, null);
                improveMMSightCircularProgressBar3.f140343r = qVar2;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImproveMMSightRecordButton", "startProgress but is enable, is cancel", null);
        }
        this.f140541f.setListener(null);
    }
}
