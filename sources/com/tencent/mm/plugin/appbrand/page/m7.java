package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public class m7 implements com.tencent.mm.plugin.appbrand.widget.recent.e1 {

    /* renamed from: a */
    public final /* synthetic */ View f81776a;

    /* renamed from: b */
    public final /* synthetic */ int f81777b;

    /* renamed from: c */
    public final /* synthetic */ h7 f81778c;

    public m7(h7 h7Var, View view, int i16) {
        this.f81778c = h7Var;
        this.f81776a = view;
        this.f81777b = i16;
    }

    public boolean a(View view, com.tencent.mm.plugin.appbrand.widget.recent.w0 w0Var) {
        LocalUsageInfo localUsageInfo = w0Var.f86803a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "onItemClick appId:%s, username:%s", localUsageInfo.f71955e, localUsageInfo.f71954d);
        h7 h7Var = this.f81778c;
        h7Var.L1 = 1;
        h7Var.J1.a();
        int i16 = w0Var.f86804b;
        if (i16 != 1 && i16 != 2) {
            return false;
        }
        final AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0.CTRL_INDEX;
        appBrandStatObject.f82714g = h7Var.getAppId();
        final LocalUsageInfo localUsageInfo2 = w0Var.f86803a;
        com.tencent.mm.sdk.platformtools.x3.i(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.m7$$b
            @Override // java.lang.Runnable
            public final void run() {
                AppBrandStatObject appBrandStatObject2 = appBrandStatObject;
                m7 m7Var = this.f81780d;
                m7Var.getClass();
                com.tencent.mm.plugin.appbrand.launching.precondition.x xVar = com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a;
                Context f139119d = m7Var.f81778c.getF139119d();
                LocalUsageInfo localUsageInfo3 = localUsageInfo2;
                ((com.tencent.mm.plugin.appbrand.launching.a) xVar).b(f139119d, localUsageInfo3.f71954d, null, null, localUsageInfo3.f71956f, -1, appBrandStatObject2, null, null);
            }
        }, 250L);
        return true;
    }
}
