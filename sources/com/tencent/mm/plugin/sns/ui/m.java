package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f159896d;

    /* renamed from: e */
    public final /* synthetic */ boolean f159897e;

    /* renamed from: f */
    public final /* synthetic */ o f159898f;

    public m(o oVar, List list, boolean z16) {
        this.f159898f = oVar;
        this.f159896d = list;
        this.f159897e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdapterLoader$2");
        List list = this.f159896d;
        o oVar = this.f159898f;
        oVar.c(list);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        oVar.getClass();
        SnsMethodCalculate.markStartTimeMs("removeState", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        com.tencent.mm.plugin.sns.model.l4.xd().post(new n(oVar, this.f159897e));
        SnsMethodCalculate.markEndTimeMs("removeState", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdapterLoader$2");
    }
}
