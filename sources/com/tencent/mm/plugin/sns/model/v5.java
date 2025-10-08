package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v5 {

    /* renamed from: a */
    public Object f154960a;

    /* renamed from: b */
    public Long f154961b;

    public v5(w5 w5Var, Object obj) {
        this.f154960a = obj;
        a();
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("UpTime", "com.tencent.mm.plugin.sns.model.SnsLRUMap$TimeVal");
        this.f154961b = Long.valueOf(System.currentTimeMillis());
        SnsMethodCalculate.markEndTimeMs("UpTime", "com.tencent.mm.plugin.sns.model.SnsLRUMap$TimeVal");
    }
}
