package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.OfflineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class c7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x7 f155386d;

    public c7(x7 x7Var) {
        this.f155386d = x7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$12");
        x7 x7Var = this.f155386d;
        OfflineVideoView offlineVideoViewC0 = x7.c0(x7Var);
        offlineVideoViewC0.getClass();
        SnsMethodCalculate.markStartTimeMs("uiTouchStart", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d start hasResumed[%b], curPos [%d], duration [%d], shouldSeek [%d]", Integer.valueOf(offlineVideoViewC0.hashCode()), Boolean.valueOf(offlineVideoViewC0.f156684p), Integer.valueOf(offlineVideoViewC0.f156680i.getCurrentPosition()), Integer.valueOf(offlineVideoViewC0.f156680i.getDuration()), Integer.valueOf(offlineVideoViewC0.f156686r));
        offlineVideoViewC0.f156685q = true;
        if (!offlineVideoViewC0.f156684p) {
            SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            offlineVideoViewC0.hashCode();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (!offlineVideoViewC0.f156683o) {
                offlineVideoViewC0.q();
            }
            offlineVideoViewC0.f156684p = true;
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(offlineVideoViewC0.f156680i.getF164603m())) {
            SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
            offlineVideoViewC0.hashCode();
            if (!offlineVideoViewC0.f156683o) {
                offlineVideoViewC0.q();
            }
            offlineVideoViewC0.f156684p = true;
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        } else if (offlineVideoViewC0.f156680i.getCurrentPosition() >= offlineVideoViewC0.f156680i.getDuration()) {
            offlineVideoViewC0.f156680i.a(0.0d, true);
            com.tencent.mm.plugin.sns.ui.g7 g7Var = offlineVideoViewC0.f156677f;
            if (g7Var != null) {
                g7Var.d(offlineVideoViewC0.f156688t);
            }
        } else {
            offlineVideoViewC0.f156680i.start();
        }
        offlineVideoViewC0.n();
        SnsMethodCalculate.markEndTimeMs("uiTouchStart", "com.tencent.mm.plugin.sns.ui.OfflineVideoView");
        SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7Var.l0();
        SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        try {
            x7.b0(x7Var, true);
            SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            com.tencent.mm.sdk.platformtools.q3 q3Var = x7Var.B;
            SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            Runnable runnable = x7Var.f156086r1;
            SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
            q3Var.removeCallbacks(runnable);
            View viewX = x7.X(x7Var);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewX, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewX.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewX, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageSightVideoComponent$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageSightVideoComponent", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$12");
    }
}
