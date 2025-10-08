package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sv3.b f161385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdSphereAnimView f161386e;

    public r0(SnsAdSphereAnimView snsAdSphereAnimView, sv3.b bVar) {
        this.f161386e = snsAdSphereAnimView;
        this.f161385d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView$2");
        SnsAdSphereAnimView snsAdSphereAnimView = this.f161386e;
        int iA = SnsAdSphereAnimView.a(snsAdSphereAnimView);
        sv3.b bVar = this.f161385d;
        if (iA == 1) {
            SnsAdSphereAnimView.e(snsAdSphereAnimView, new sv3.d(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.f(snsAdSphereAnimView), bVar));
        } else if (SnsAdSphereAnimView.a(snsAdSphereAnimView) == 2) {
            SnsAdSphereAnimView.e(snsAdSphereAnimView, new sv3.e(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.f(snsAdSphereAnimView), bVar));
        } else if (SnsAdSphereAnimView.a(snsAdSphereAnimView) == 3) {
            SnsAdSphereAnimView.e(snsAdSphereAnimView, new sv3.g(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.f(snsAdSphereAnimView), bVar));
        } else if (SnsAdSphereAnimView.a(snsAdSphereAnimView) == 4) {
            SnsAdSphereAnimView.e(snsAdSphereAnimView, new sv3.f(SnsAdSphereAnimView.c(snsAdSphereAnimView), SnsAdSphereAnimView.f(snsAdSphereAnimView), bVar));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView$2");
    }
}
