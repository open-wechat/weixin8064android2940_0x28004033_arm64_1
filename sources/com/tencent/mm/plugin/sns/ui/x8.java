package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f161632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SightVideoFullScreenView f161633e;

    public x8(SightVideoFullScreenView sightVideoFullScreenView, int i16) {
        this.f161633e = sightVideoFullScreenView;
        this.f161632d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$3");
        SightVideoFullScreenView sightVideoFullScreenView = this.f161633e;
        SightVideoFullScreenView.h(sightVideoFullScreenView).a(this.f161632d);
        SightVideoFullScreenView.d(sightVideoFullScreenView, SightVideoFullScreenView.b(sightVideoFullScreenView).h());
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$3");
    }
}
