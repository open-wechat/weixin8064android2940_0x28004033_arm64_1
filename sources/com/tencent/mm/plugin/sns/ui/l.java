package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f159684d;

    public l(o oVar, boolean z16) {
        this.f159684d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdapterLoader$1");
        o oVar = this.f159684d;
        List listB = oVar.b();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        SnsMethodCalculate.markStartTimeMs("notifyInUI", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        oVar.f160056a.post(new m(oVar, listB, true));
        SnsMethodCalculate.markEndTimeMs("notifyInUI", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdapterLoader$1");
    }
}
