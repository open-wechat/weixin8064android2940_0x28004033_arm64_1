package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class y8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightVideoFullScreenView f161734d;

    public y8(SightVideoFullScreenView sightVideoFullScreenView) {
        this.f161734d = sightVideoFullScreenView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SightVideoFullScreenView sightVideoFullScreenView = this.f161734d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$4");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "sightVideoStartPlay", null);
            SightVideoFullScreenView.b(sightVideoFullScreenView).m();
            SightVideoFullScreenView.d(sightVideoFullScreenView, true);
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            Runnable runnable = sightVideoFullScreenView.f156922p0;
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
            View viewE = SightVideoFullScreenView.e(sightVideoFullScreenView);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewE, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            sightVideoFullScreenView.x();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$4");
    }
}
