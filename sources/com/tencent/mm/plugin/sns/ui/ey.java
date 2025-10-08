package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.chromium.net.NetError;

/* loaded from: classes4.dex */
public class ey implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hy f158499d;

    public ey(hy hyVar) {
        this.f158499d = hyVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation$1");
        hy hyVar = this.f158499d;
        if (hy.a(hyVar) != null && hy.a(hyVar).getCount() > hyVar.f158726a) {
            int top = hy.b(hyVar).getTop();
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            hy.b(hyVar).getHeight();
            SnsMethodCalculate.markStartTimeMs("access$210", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            int i16 = hyVar.f158733h;
            hyVar.f158733h = i16 - 1;
            SnsMethodCalculate.markEndTimeMs("access$210", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            if (i16 > 0) {
                if (hy.c(hyVar) != top || top > hyVar.f158729d - 200 || hy.a(hyVar).getBottom() > (hyVar.f158729d - hy.b(hyVar).getHeight()) + NetError.ERR_SSL_PINNED_KEY_NOT_IN_CERT_CHAIN) {
                    SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                    int i17 = hyVar.f158733h;
                    SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
                    new com.tencent.mm.sdk.platformtools.q3().postDelayed(this, i17 != 0 ? 10 : 200);
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            hyVar.f158731f = top;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation");
            int iC = (hy.c(hyVar) - hyVar.f158730e) - hyVar.f158727b;
            hy.c(hyVar);
            hy.a(hyVar).getBottom();
            hy.a(hyVar).getTop();
            hy.c(hyVar);
            hy.a(hyVar).setSelectionFromTop(hyVar.f158726a + hy.a(hyVar).getHeaderViewsCount(), iC);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation$1");
    }
}
