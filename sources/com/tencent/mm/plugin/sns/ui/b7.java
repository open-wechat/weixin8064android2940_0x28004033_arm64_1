package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class b7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f158138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f158139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OfflineVideoView f158140f;

    public b7(OfflineVideoView offlineVideoView, boolean z16, float f16) {
        this.f158140f = offlineVideoView;
        this.f158138d = z16;
        this.f158139e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$3");
        OfflineVideoView offlineVideoView = this.f158140f;
        Integer numValueOf = Integer.valueOf(offlineVideoView.hashCode());
        boolean z16 = this.f158138d;
        Boolean boolValueOf = Boolean.valueOf(z16);
        float f16 = this.f158139e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d switch video model isVideoPlay %b %f", numValueOf, boolValueOf, Float.valueOf(f16));
        View view = (View) OfflineVideoView.a(offlineVideoView);
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OfflineVideoView$3", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OfflineVideoView$3", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/OfflineVideoView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OfflineVideoView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            OfflineVideoView.b(offlineVideoView).setVisibility(0);
            OfflineVideoView.b(offlineVideoView).setAlpha(f16);
            if (f16 >= 1.0d) {
                offlineVideoView.f156679h.setVisibility(8);
            } else if (f16 == 0.0d) {
                offlineVideoView.f156679h.setVisibility(0);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/OfflineVideoView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OfflineVideoView$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            OfflineVideoView.b(offlineVideoView).setVisibility(0);
            OfflineVideoView.b(offlineVideoView).setAlpha(0.0f);
            offlineVideoView.f156679h.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$3");
    }
}
