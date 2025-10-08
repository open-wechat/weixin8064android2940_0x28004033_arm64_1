package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class z0 implements kb1.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f75341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f75342b;

    public z0(y0 y0Var, y yVar) {
        this.f75342b = y0Var;
        this.f75341a = yVar;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList arrayList, int i17, boolean z16) {
        y0 y0Var = this.f75342b;
        y0Var.f75327e.N = (arrayList == null ? Collections.emptyList() : arrayList).size() > 0 ? (String) arrayList.get(0) : "";
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = y0Var.f75327e;
        y yVar = this.f75341a;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    return;
                }
                jsApiAuthorize$AuthorizeTask.y("");
                yVar.a(z16, 2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "user cancel", null);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(jsApiAuthorize$AuthorizeTask.N);
            JsApiAuthorize$AuthorizeTask.x(jsApiAuthorize$AuthorizeTask, 2, arrayList2, z16);
            yVar.a(z16, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "click NegativeButton", null);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(jsApiAuthorize$AuthorizeTask.N);
        JsApiAuthorize$AuthorizeTask.x(jsApiAuthorize$AuthorizeTask, 1, arrayList3, z16);
        yVar.a(z16, 0);
        if (jsApiAuthorize$AuthorizeTask.N.equals("scope.voip")) {
            com.tencent.mm.plugin.appbrand.y mComponent = jsApiAuthorize$AuthorizeTask.f74868g;
            kotlin.jvm.internal.o.g(mComponent, "mComponent");
            com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
            if (!r4VarG.getBoolean("has_ever_show_wmpf_voip_call_in_scope_auth_notify_bottom_sheet", false)) {
                wd1.g2 g2VarS = mComponent.getRuntime().S();
                Context f139119d = mComponent.getF139119d();
                kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
                ((wd1.c0) g2VarS).b(new kb1.d0(f139119d));
                r4VarG.putBoolean("has_ever_show_wmpf_voip_call_in_scope_auth_notify_bottom_sheet", true);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "click PositiveButton", null);
    }
}
