package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class n5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.y1 f154755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o5 f154756e;

    public n5(o5 o5Var, com.tencent.mm.plugin.sns.storage.y1 y1Var) {
        this.f154756e = o5Var;
        this.f154755d = y1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsExtCache$3");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        HashMap map = this.f154756e.f154799a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        com.tencent.mm.plugin.sns.storage.y1 y1Var = this.f154755d;
        map.put(y1Var.field_userName, y1Var);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsExtCache$3");
    }
}
