package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class c1 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f78211a;

    /* renamed from: b */
    public final /* synthetic */ String f78212b;

    /* renamed from: c */
    public final /* synthetic */ String f78213c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78214d;

    /* renamed from: e */
    public final /* synthetic */ int f78215e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandInitConfigWC f78216f;

    /* renamed from: g */
    public final /* synthetic */ String f78217g;

    /* renamed from: h */
    public final /* synthetic */ m2 f78218h;

    /* renamed from: i */
    public final /* synthetic */ String f78219i;

    /* renamed from: j */
    public final /* synthetic */ String f78220j;

    /* renamed from: k */
    public final /* synthetic */ int f78221k;

    /* renamed from: l */
    public final /* synthetic */ String f78222l;

    /* renamed from: m */
    public final /* synthetic */ d1 f78223m;

    public c1(d1 d1Var, Activity activity, String str, String str2, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, AppBrandInitConfigWC appBrandInitConfigWC, String str3, m2 m2Var, String str4, String str5, int i17, String str6) {
        this.f78223m = d1Var;
        this.f78211a = activity;
        this.f78212b = str;
        this.f78213c = str2;
        this.f78214d = c0Var;
        this.f78215e = i16;
        this.f78216f = appBrandInitConfigWC;
        this.f78217g = str3;
        this.f78218h = m2Var;
        this.f78219i = str4;
        this.f78220j = str5;
        this.f78221k = i17;
        this.f78222l = str6;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        d1 d1Var = this.f78223m;
        if (i16 != d1Var.f78227g) {
            return false;
        }
        int i18 = this.f78215e;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78214d;
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeline", "result is cancel", null);
            c0Var.a(i18, d1Var.o("cancel"));
            String str = this.f78212b;
            String str2 = this.f78213c;
            d1Var.getClass();
            com.tencent.mm.plugin.appbrand.report.s0.e(str, str2, 3, "", x8.i1(), 3, i17);
            return true;
        }
        Activity activity = this.f78211a;
        tw4.e1.S(activity, activity.getResources().getString(R.string.yi));
        String str3 = this.f78212b;
        String str4 = this.f78213c;
        d1Var.getClass();
        com.tencent.mm.plugin.appbrand.report.s0.e(str3, str4, 3, "", x8.i1(), 1, i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareTimeline", "result is success", null);
        c0Var.a(i18, d1Var.o("ok"));
        String strF1 = c0Var.l0().f1();
        String strV0 = c0Var.l0().V0();
        AppBrandInitConfigWC appBrandInitConfigWC = this.f78216f;
        int i19 = appBrandInitConfigWC.f28816z;
        n2.b(this.f78217g, this.f78218h);
        String str5 = this.f78212b;
        AppBrandStatObject appBrandStatObject = appBrandInitConfigWC.R1;
        j2.d(str5, appBrandStatObject.f82713f, appBrandStatObject.f82714g, appBrandInitConfigWC.f28806v, null, this.f78219i, this.f78213c, strF1, strV0, 0, this.f78217g, null, i19, this.f78220j, this.f78221k, 3, this.f78222l);
        return true;
    }
}
