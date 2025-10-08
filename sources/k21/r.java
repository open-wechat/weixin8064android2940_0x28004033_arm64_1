package k21;

import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k6 f285795d;

    public r(k6 k6Var) {
        this.f285795d = k6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r14) {
        /*
            r13 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/appbrand/custom_loading/CustomLoadingUtil$getOnTitleClickListener$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r14)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r13
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.appbrand.k6 r14 = r13.f285795d
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r14 = r14.a0()
            com.tencent.mm.plugin.appbrand.k6 r0 = r13.f285795d
            android.app.Activity r1 = r0.U()
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r9 = "onClick"
            java.lang.String r10 = "android/view/View$OnClickListener"
            java.lang.String r11 = "com/tencent/mm/plugin/appbrand/custom_loading/CustomLoadingUtil$getOnTitleClickListener$1"
            if (r1 != 0) goto L35
            ie0.a.h(r13, r11, r10, r9, r0)
            return
        L35:
            h21.f5 r2 = new h21.f5
            r2.<init>()
            com.tencent.mm.plugin.appbrand.k6 r3 = r13.f285795d
            com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC r3 = r3.i0()
            com.tencent.mm.plugin.appbrand.k6 r4 = r13.f285795d
            com.tencent.mm.plugin.appbrand.page.h7 r4 = r4.g2()
            kotlin.jvm.internal.o.d(r4)
            com.tencent.mm.plugin.appbrand.k6 r5 = r13.f285795d
            java.lang.String r6 = "embedWxa"
            kotlin.jvm.internal.o.g(r5, r6)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r6 = r5.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r6 = r6.D1
            java.lang.String r7 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r6, r7)
            boolean r7 = r6.c()
            r8 = 1
            if (r7 == 0) goto L6a
            h21.e2 r7 = h21.e2.f258156e
            h21.e2 r6 = r6.D
            if (r6 != r7) goto L6a
            r6 = r8
            goto L6b
        L6a:
            r6 = 0
        L6b:
            r7 = 0
            if (r6 == 0) goto L80
            com.tencent.mm.plugin.appbrand.xb r6 = r5.f70464e
            if (r6 != 0) goto L73
            goto L80
        L73:
            boolean r12 = r6.m(r5)
            if (r12 == 0) goto L80
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r5 = r6.i(r5)
            r7 = r5
            com.tencent.mm.plugin.appbrand.k6 r7 = (com.tencent.mm.plugin.appbrand.k6) r7
        L80:
            java.lang.String r5 = r3.f258267e
            r2.f258179a = r5
            java.lang.String r5 = ""
            if (r7 != 0) goto L8a
            r6 = r5
            goto L8c
        L8a:
            java.lang.String r6 = r7.f70470m
        L8c:
            r2.f258181c = r6
            r6 = 3
            r2.f258188j = r6
            com.tencent.mm.plugin.appbrand.page.za r6 = r4.L
            if (r6 != 0) goto L96
            goto L9a
        L96:
            java.lang.String r5 = r4.e1()
        L9a:
            r2.f258189k = r5
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r4 = r3.f258277r
            int r4 = r4.f71036d
            r2.f258186h = r4
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r3 = r3.f258277r
            int r3 = r3.pkgVersion
            r2.f258185g = r3
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r3 = "key_is_embed_wxa"
            r7.putBoolean(r3, r8)
            java.lang.String r14 = r14.f28810x
            r3 = 11
            java.lang.String r4 = ""
            r5 = 1
            com.tencent.mm.plugin.appbrand.config.WxaExposedParams r6 = r2.a()
            com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate r8 = com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate.a(r1)
            r2 = r14
            com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI.M6(r1, r2, r3, r4, r5, r6, r7, r8)
            ie0.a.h(r13, r11, r10, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k21.r.onClick(android.view.View):void");
    }
}
