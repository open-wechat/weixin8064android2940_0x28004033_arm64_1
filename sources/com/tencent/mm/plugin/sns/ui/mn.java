package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mn implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f159931d;

    /* renamed from: e */
    public final /* synthetic */ nn f159932e;

    public mn(nn nnVar, Intent intent) {
        this.f159932e = nnVar;
        this.f159931d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$2$1");
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        Intent intent = this.f159931d;
        nn nnVar = this.f159932e;
        p7Var.z(intent, nnVar.f160036f);
        nnVar.f160036f.finish();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$2$1");
    }
}
