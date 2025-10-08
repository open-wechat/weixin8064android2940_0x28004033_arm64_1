package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes8.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f85911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f85912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f85913f;

    public f0(h7 h7Var, k6 k6Var, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f85911d = h7Var;
        this.f85912e = k6Var;
        this.f85913f = appBrandInitConfigWC;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x005b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r6 = r17
            java.lang.String r0 = "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$4"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r18
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r17
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.appbrand.page.h7 r0 = r6.f85911d
            java.lang.String r0 = com.tencent.mm.plugin.appbrand.complaint.c.b(r0)
            h21.f5 r1 = new h21.f5
            r1.<init>()
            com.tencent.mm.plugin.appbrand.k6 r2 = r6.f85912e
            com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC r2 = r2.i0()
            com.tencent.mm.plugin.appbrand.k6 r3 = r6.f85912e
            com.tencent.mm.plugin.appbrand.page.h7 r3 = r3.g2()
            kotlin.jvm.internal.o.d(r3)
            com.tencent.mm.plugin.appbrand.k6 r4 = r6.f85912e
            java.lang.String r5 = "$runtime"
            kotlin.jvm.internal.o.f(r4, r5)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r5 = r4.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r5 = r5.D1
            java.lang.String r7 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r5, r7)
            boolean r7 = r5.c()
            r8 = 1
            if (r7 == 0) goto L5b
            h21.e2 r7 = h21.e2.f258156e
            h21.e2 r5 = r5.D
            if (r5 != r7) goto L5b
            r5 = r8
            goto L5c
        L5b:
            r5 = 0
        L5c:
            r7 = 0
            if (r5 == 0) goto L71
            com.tencent.mm.plugin.appbrand.xb r5 = r4.f70464e
            if (r5 != 0) goto L64
            goto L71
        L64:
            boolean r9 = r5.m(r4)
            if (r9 == 0) goto L71
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r4 = r5.i(r4)
            r7 = r4
            com.tencent.mm.plugin.appbrand.k6 r7 = (com.tencent.mm.plugin.appbrand.k6) r7
        L71:
            java.lang.String r4 = r2.f258267e
            r1.f258179a = r4
            java.lang.String r4 = ""
            if (r7 != 0) goto L7b
            r5 = r4
            goto L7d
        L7b:
            java.lang.String r5 = r7.f70470m
        L7d:
            r1.f258181c = r5
            r5 = 3
            r1.f258188j = r5
            com.tencent.mm.plugin.appbrand.page.za r5 = r3.L
            if (r5 != 0) goto L87
            goto L8b
        L87:
            java.lang.String r4 = r3.e1()
        L8b:
            r1.f258189k = r4
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r3 = r2.f258277r
            int r3 = r3.f71036d
            r1.f258186h = r3
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r2 = r2.f258277r
            int r2 = r2.pkgVersion
            r1.f258185g = r2
            r1.f258191m = r0
            android.os.Bundle r15 = new android.os.Bundle
            r15.<init>()
            java.lang.String r0 = "key_is_embed_wxa"
            r15.putBoolean(r0, r8)
            com.tencent.mm.plugin.appbrand.page.h7 r0 = r6.f85911d
            android.content.Context r9 = r0.getF139119d()
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r6.f85913f
            java.lang.String r10 = r0.f28810x
            r11 = 11
            java.lang.String r12 = ""
            r13 = 1
            com.tencent.mm.plugin.appbrand.config.WxaExposedParams r14 = r1.a()
            com.tencent.mm.plugin.appbrand.page.h7 r0 = r6.f85911d
            android.content.Context r0 = r0.getF139119d()
            com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate r16 = com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate.a(r0)
            com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI.M6(r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.String r0 = "onClick"
            java.lang.String r1 = "(Landroid/view/View;)V"
            java.lang.String r2 = "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$4"
            java.lang.String r3 = "android/view/View$OnClickListener"
            ie0.a.h(r6, r2, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.f0.onClick(android.view.View):void");
    }
}
