package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154942d;

    public u2(v2 v2Var, String str) {
        this.f154942d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine$1");
        StringBuilder sb6 = new StringBuilder("checkUpdate avatar:");
        String str = this.f154942d;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsPreTimeLine", sb6.toString(), null);
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(str);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.aa().b(str);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsPreTimeLine$1");
    }
}
