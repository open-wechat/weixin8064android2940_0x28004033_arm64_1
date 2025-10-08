package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class tt extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160666e;

    public tt(SnsUIAction snsUIAction) {
        this.f160666e = snsUIAction;
    }

    @Override // de5.g
    public String getKey() {
        SnsMethodCalculate.markStartTimeMs("getKey", "com.tencent.mm.plugin.sns.ui.SnsUIAction$6");
        SnsMethodCalculate.markEndTimeMs("getKey", "com.tencent.mm.plugin.sns.ui.SnsUIAction$6");
        return "SnsUIAction#preloadRunnable";
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$6");
        com.tencent.mm.plugin.sns.model.l4.dd().o();
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        ArrayList arrayList = this.f160666e.N;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.sns.model.l4.dd().l((SnsInfo) it.next(), true);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$6");
    }
}
