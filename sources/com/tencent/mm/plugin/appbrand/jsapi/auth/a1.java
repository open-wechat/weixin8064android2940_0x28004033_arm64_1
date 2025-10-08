package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb1.z f74938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f74939e;

    public a1(y0 y0Var, kb1.z zVar) {
        this.f74939e = y0Var;
        this.f74938d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiAuthorize$AuthorizeTask$5$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0 y0Var = this.f74939e;
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = y0Var.f75327e;
        com.tencent.mm.plugin.appbrand.y yVar = jsApiAuthorize$AuthorizeTask.f74868g;
        this.f74938d.k(yVar, jsApiAuthorize$AuthorizeTask.B, (com.tencent.mm.plugin.appbrand.jsapi.q1) yVar.B(com.tencent.mm.plugin.appbrand.jsapi.q1.class)).l(y0Var.f75327e.f74868g);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/auth/JsApiAuthorize$AuthorizeTask$5$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
