package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongVideoFullScreenView f158749d;

    public i5(LongVideoFullScreenView longVideoFullScreenView) {
        this.f158749d = longVideoFullScreenView;
    }

    @Override // java.lang.Runnable
    public void run() {
        LongVideoFullScreenView longVideoFullScreenView = this.f158749d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$2");
        try {
            LongVideoFullScreenView.d(longVideoFullScreenView).pause();
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            View view = longVideoFullScreenView.f156631q;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            Runnable runnable = longVideoFullScreenView.f156625l1;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            longVideoFullScreenView.g(runnable);
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            LongVideoFullScreenView.e(longVideoFullScreenView, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$2");
    }
}
