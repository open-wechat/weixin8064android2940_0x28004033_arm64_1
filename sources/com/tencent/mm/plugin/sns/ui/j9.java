package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j9 implements rr4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n9 f159564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f159565b;

    public j9(n9 n9Var, String str) {
        this.f159564a = n9Var;
        this.f159565b = str;
    }

    @Override // rr4.e
    public void a(sr4.a aVar) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$getRemuxVideoWork$1");
        StringBuilder sb6 = new StringBuilder("getRemuxVideoWork >> workType: ");
        sb6.append(aVar != null ? Integer.valueOf(aVar.f358396a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", sb6.toString(), null);
        n9 n9Var = this.f159564a;
        String str = this.f159565b;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "workType is error", null);
            n9Var.d(3, aVar, str);
        } else {
            int i16 = aVar.f358396a;
            if (i16 == 4007) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "result is done " + str, null);
                n9Var.d(1, aVar, str);
            } else if (i16 == 4008) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "result is done error", null);
                n9Var.d(3, aVar, str);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "result is no done", null);
                n9Var.d(2, aVar, str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$getRemuxVideoWork$1");
    }
}
