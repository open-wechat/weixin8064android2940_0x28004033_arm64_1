package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class jc implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f159568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f159569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f159570f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f159571g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f159572h;

    public jc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI, String str, String str2, String str3, String str4) {
        this.f159572h = snsAdNativeLandingPagesUI;
        this.f159568d = str;
        this.f159569e = str2;
        this.f159570f = str3;
        this.f159571g = str4;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$37");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$37");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f159572h;
        String strO6 = SnsAdNativeLandingPagesUI.O6(snsAdNativeLandingPagesUI);
        String str = this.f159568d;
        String str2 = this.f159569e;
        String str3 = this.f159570f;
        String str4 = this.f159571g;
        SnsMethodCalculate.markStartTimeMs("access$7200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.f8(strO6, (String) obj, str, str2, str3, str4);
        SnsMethodCalculate.markEndTimeMs("access$7200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$37");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$37");
        return f0Var;
    }
}
