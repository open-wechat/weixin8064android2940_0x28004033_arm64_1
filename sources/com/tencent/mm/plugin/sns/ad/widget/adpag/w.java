package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f153594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f153595e;

    public w(y yVar, MMPAGView mMPAGView) {
        this.f153594d = yVar;
        this.f153595e = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$resetAndRemovePAGView$1$1$1$1$1");
        String str = this.f153594d.j() + "reset_pagViewRelease";
        try {
            this.f153595e.h();
        } catch (Throwable th6) {
            pw3.p.c(str, th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$resetAndRemovePAGView$1$1$1$1$1");
    }
}
