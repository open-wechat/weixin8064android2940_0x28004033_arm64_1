package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class jd implements kd {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f159573a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kd f159574b;

    public jd(ld ldVar, com.tencent.mm.sdk.platformtools.q3 q3Var, kd kdVar) {
        this.f159573a = q3Var;
        this.f159574b = kdVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.kd
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onFail", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1");
        this.f159573a.post(new hd(this, str));
        SnsMethodCalculate.markEndTimeMs("onFail", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.kd
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1");
        this.f159573a.post(new id(this, str));
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.kd
    public void c(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1");
        this.f159573a.post(new gd(this, str, i16));
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1");
    }
}
