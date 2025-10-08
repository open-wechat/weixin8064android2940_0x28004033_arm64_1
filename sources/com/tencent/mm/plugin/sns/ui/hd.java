package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class hd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f158686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jd f158687e;

    public hd(jd jdVar, String str) {
        this.f158687e = jdVar;
        this.f158686d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1$2");
        this.f158687e.f159574b.a(this.f158686d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1$2");
    }
}
