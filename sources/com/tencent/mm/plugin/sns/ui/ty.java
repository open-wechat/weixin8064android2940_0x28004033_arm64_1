package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ty implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f160670d;

    /* renamed from: e */
    public final /* synthetic */ uy f160671e;

    public ty(uy uyVar, Intent intent) {
        this.f160671e = uyVar;
        this.f160670d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$4$1");
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(this.f160670d, this.f160671e.f160734d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$4$1");
    }
}
