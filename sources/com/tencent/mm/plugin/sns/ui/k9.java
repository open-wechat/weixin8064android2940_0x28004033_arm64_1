package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k9 implements rr4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f159647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m9 f159648b;

    public k9(String str, m9 m9Var) {
        this.f159647a = str;
        this.f159648b = m9Var;
    }

    @Override // rr4.e
    public void a(sr4.a aVar) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1$callback$1$1");
        m9 m9Var = this.f159648b;
        String workTagId = this.f159647a;
        if (aVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidgetBackgroundVideoHandler", "result is null, workTagId: " + workTagId, null);
            n9 n9VarA = m9.a(m9Var);
            if (n9VarA != null) {
                kotlin.jvm.internal.o.f(workTagId, "$workTagId");
                n9VarA.d(3, null, workTagId);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidgetBackgroundVideoHandler", "result is find " + workTagId, null);
            n9 n9VarA2 = m9.a(m9Var);
            if (n9VarA2 != null) {
                kotlin.jvm.internal.o.f(workTagId, "$workTagId");
                n9VarA2.d(1, aVar, workTagId);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SightWidgetBackgroundVideoHandler$remuxEventListener$1$callback$1$1");
    }
}
