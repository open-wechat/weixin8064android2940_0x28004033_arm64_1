package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class m5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LongVideoFullScreenView f159901d;

    public m5(LongVideoFullScreenView longVideoFullScreenView) {
        this.f159901d = longVideoFullScreenView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$6");
        try {
            LongVideoFullScreenView longVideoFullScreenView = this.f159901d;
            int i16 = LongVideoFullScreenView.f156617p1;
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            View view = longVideoFullScreenView.f156631q;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$6", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$6", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$6");
    }
}
