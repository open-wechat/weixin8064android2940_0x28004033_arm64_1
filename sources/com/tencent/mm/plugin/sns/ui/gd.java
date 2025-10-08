package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class gd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f158619d;

    /* renamed from: e */
    public final /* synthetic */ int f158620e;

    /* renamed from: f */
    public final /* synthetic */ jd f158621f;

    public gd(jd jdVar, String str, int i16) {
        this.f158621f = jdVar;
        this.f158619d = str;
        this.f158620e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1$1");
        this.f158621f.f159574b.c(this.f158619d, this.f158620e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1$1");
    }
}
