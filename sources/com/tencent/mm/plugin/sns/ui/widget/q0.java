package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sv3.b f161378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdSphereAnimView f161379e;

    public q0(SnsAdSphereAnimView snsAdSphereAnimView, sv3.b bVar) {
        this.f161379e = snsAdSphereAnimView;
        this.f161378d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView$1");
        SnsAdSphereAnimView snsAdSphereAnimView = this.f161379e;
        int iA = SnsAdSphereAnimView.a(snsAdSphereAnimView);
        sv3.b bVar = this.f161378d;
        if (iA == 1) {
            SnsAdSphereAnimView.b(snsAdSphereAnimView, new tv3.b(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.d(snsAdSphereAnimView), bVar));
        } else if (SnsAdSphereAnimView.a(snsAdSphereAnimView) == 2) {
            SnsAdSphereAnimView.b(snsAdSphereAnimView, new tv3.c(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.d(snsAdSphereAnimView), bVar));
        } else if (SnsAdSphereAnimView.a(snsAdSphereAnimView) == 3) {
            SnsAdSphereAnimView.b(snsAdSphereAnimView, new tv3.e(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.d(snsAdSphereAnimView), bVar));
        } else if (SnsAdSphereAnimView.a(snsAdSphereAnimView) == 4) {
            SnsAdSphereAnimView.b(snsAdSphereAnimView, new tv3.d(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.d(snsAdSphereAnimView), bVar));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView$1");
    }
}
