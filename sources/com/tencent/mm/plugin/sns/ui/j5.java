package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongVideoFullScreenView f159560d;

    public j5(LongVideoFullScreenView longVideoFullScreenView) {
        this.f159560d = longVideoFullScreenView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("LongVideoFullScreenView", "play btn onclick isPlaying[%b]", Boolean.valueOf(LongVideoFullScreenView.d(this.f159560d).isPlaying()));
            LongVideoFullScreenView.a(this.f159560d, true);
            if (LongVideoFullScreenView.d(this.f159560d).isPlaying()) {
                LongVideoFullScreenView longVideoFullScreenView = this.f159560d;
                SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                longVideoFullScreenView.x();
                SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            } else {
                LongVideoFullScreenView longVideoFullScreenView2 = this.f159560d;
                SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                boolean z16 = longVideoFullScreenView2.f156640y;
                SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                if (z16) {
                    this.f159560d.j();
                } else {
                    this.f159560d.w();
                }
                LongVideoFullScreenView longVideoFullScreenView3 = this.f159560d;
                SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                longVideoFullScreenView3.y();
                SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            }
            LongVideoFullScreenView longVideoFullScreenView4 = this.f159560d;
            SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            boolean z17 = longVideoFullScreenView4.f156618J;
            SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            if (z17) {
                LongVideoFullScreenView longVideoFullScreenView5 = this.f159560d;
                SnsMethodCalculate.markStartTimeMs("access$2008", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
                longVideoFullScreenView5.N++;
                SnsMethodCalculate.markEndTimeMs("access$2008", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LongVideoFullScreenView", th6.toString(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/LongVideoFullScreenView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$3");
    }
}
