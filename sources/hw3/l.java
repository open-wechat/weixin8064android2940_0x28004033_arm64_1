package hw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f265490d;

    public l(o oVar, p pVar) {
        this.f265490d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd$1");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        p pVar = this.f265490d;
        r3 r3Var = pVar.f265501b;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        if (r3Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            r3 r3Var2 = pVar.f265501b;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            r3Var2.dismiss();
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            pVar.f265501b = null;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        }
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        i1 i1Var = pVar.f265502c;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
        if (i1Var != null) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            i1 i1Var2 = pVar.f265502c;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
            if (i1Var2.i()) {
                m2.j("HalfSubscribeController", "mmBottomSheet tryHide due to send subscribe", null);
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                i1 i1Var3 = pVar.f265502c;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                i1Var3.t();
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd$1");
    }
}
