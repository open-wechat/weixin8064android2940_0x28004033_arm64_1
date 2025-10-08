package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class b9 implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightVideoFullScreenView f158142d;

    public b9(SightVideoFullScreenView sightVideoFullScreenView) {
        this.f158142d = sightVideoFullScreenView;
    }

    @Override // oq3.e
    public void a(int i16) {
        SightVideoFullScreenView sightVideoFullScreenView = this.f158142d;
        SnsMethodCalculate.markStartTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$7");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SightVideoFullScreenView", "onSeek time " + i16, null);
            int i17 = SightVideoFullScreenView.f156910x0;
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            boolean z16 = sightVideoFullScreenView.G;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView");
            if (z16) {
                sightVideoFullScreenView.l();
            } else {
                sightVideoFullScreenView.w();
            }
            SightVideoFullScreenView.b(sightVideoFullScreenView).s(i16 * 1000, true);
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
            ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$7", "onSeekTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewE, "com/tencent/mm/plugin/sns/ui/SightVideoFullScreenView$7", "onSeekTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$7");
    }

    @Override // oq3.e
    public void b() {
        SightVideoFullScreenView sightVideoFullScreenView = this.f158142d;
        SnsMethodCalculate.markStartTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$7");
        try {
            if (SightVideoFullScreenView.b(sightVideoFullScreenView) != null) {
                SightVideoFullScreenView.b(sightVideoFullScreenView).r();
            }
            SightVideoFullScreenView.f(sightVideoFullScreenView, true);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SightVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$7");
    }

    @Override // oq3.e
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$7");
        SnsMethodCalculate.markEndTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.SightVideoFullScreenView$7");
    }
}
