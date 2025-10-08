package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class m7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n7 f154722d;

    public m7(n7 n7Var) {
        this.f154722d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$9");
        if (this.f154722d.f154758a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoService", "download video finish cdnmediaId %s", this.f154722d.f154758a.f154543b);
            n7 n7Var = this.f154722d;
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            Map map = n7Var.f154760c;
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.model.SnsVideoService");
            ((ConcurrentHashMap) map).remove(this.f154722d.f154758a.f154543b);
        }
        this.f154722d.f154758a = null;
        this.f154722d.y();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$9");
    }
}
