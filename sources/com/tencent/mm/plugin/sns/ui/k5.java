package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class k5 implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongVideoFullScreenView f159642d;

    public k5(LongVideoFullScreenView longVideoFullScreenView) {
        this.f159642d = longVideoFullScreenView;
    }

    @Override // oq3.e
    public void a(int i16) {
        int i17 = i16;
        SnsMethodCalculate.markStartTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$4");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "onSeek time " + i17, null);
            LongVideoFullScreenView longVideoFullScreenView = this.f159642d;
            int i18 = LongVideoFullScreenView.f156617p1;
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            int i19 = longVideoFullScreenView.f156638x;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            if (i17 >= i19) {
                LongVideoFullScreenView longVideoFullScreenView2 = this.f159642d;
                SnsMethodCalculate.markStartTimeMs("access$2108", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                longVideoFullScreenView2.R++;
                SnsMethodCalculate.markEndTimeMs("access$2108", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "onLoopCompletion, onSeekTo time is 0", null);
                i17 = 0;
            }
            LongVideoFullScreenView longVideoFullScreenView3 = this.f159642d;
            SnsMethodCalculate.markStartTimeMs("access$2202", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            longVideoFullScreenView3.F = i17;
            SnsMethodCalculate.markEndTimeMs("access$2202", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            LongVideoFullScreenView longVideoFullScreenView4 = this.f159642d;
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            boolean z16 = longVideoFullScreenView4.f156640y;
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            if (z16) {
                this.f159642d.j();
            } else {
                this.f159642d.w();
            }
            LongVideoFullScreenView.d(this.f159642d).a(i17, true);
            LongVideoFullScreenView longVideoFullScreenView5 = this.f159642d;
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            Runnable runnable = longVideoFullScreenView5.f156625l1;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
            LongVideoFullScreenView longVideoFullScreenView6 = this.f159642d;
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            View view = longVideoFullScreenView6.f156631q;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$4", "onSeekTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$4", "onSeekTo", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$4");
    }

    @Override // oq3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$4");
        try {
            LongVideoFullScreenView.a(this.f159642d, true);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$4");
    }

    @Override // oq3.e
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$4");
        SnsMethodCalculate.markEndTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$4");
    }
}
