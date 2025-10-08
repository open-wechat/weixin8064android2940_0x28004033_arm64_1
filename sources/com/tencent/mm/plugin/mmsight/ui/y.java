package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class y extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f140648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f140649e;

    public y(z zVar, boolean z16) {
        this.f140649e = zVar;
        this.f140648d = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MMSightRecordButton", "call onProgressFinish", new Object[0]);
        z zVar = this.f140649e;
        zVar.f140655b.f140396i = false;
        x xVar = zVar.f140654a;
        if (xVar != null) {
            xVar.a(this.f140648d);
        }
    }
}
