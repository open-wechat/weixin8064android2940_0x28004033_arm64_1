package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f158596d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hy f158597e;

    public fy(hy hyVar) {
        this.f158597e = hyVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation$2");
        hy hyVar = this.f158597e;
        if (hy.a(hyVar) != null && hy.a(hyVar).getCount() > hyVar.f158726a) {
            int top = hy.b(hyVar).getTop();
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            hyVar.f158731f = top;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            int iC = (hy.c(hyVar) - hyVar.f158730e) - hyVar.f158727b;
            hy.c(hyVar);
            hy.a(hyVar).getBottom();
            hy.a(hyVar).getTop();
            hy.c(hyVar);
            if (iC == this.f158596d) {
                hy.a(hyVar).setSelectionFromTop(hyVar.f158726a + hy.a(hyVar).getHeaderViewsCount(), iC);
                this.f158596d = 0;
                SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                hyVar.f158733h = 0;
                SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$210", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                int i16 = hyVar.f158733h;
                hyVar.f158733h = i16 - 1;
                SnsMethodCalculate.markEndTimeMs("access$210", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                if (i16 > 0) {
                    new com.tencent.mm.sdk.platformtools.q3().postDelayed(this, 100L);
                    this.f158596d = iC;
                } else {
                    this.f158596d = 0;
                    SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                    hyVar.f158733h = 0;
                    SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation$2");
    }
}
