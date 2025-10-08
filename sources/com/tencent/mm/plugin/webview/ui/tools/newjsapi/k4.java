package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class k4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176170e;

    public k4(String str, gj4.j jVar) {
        this.f176169d = str;
        this.f176170e = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiHandleMPPageAction$showNavShadow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = new HashMap(1);
        map.put("traceId", this.f176169d);
        gj4.g gVar = this.f176170e.f247399d;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).n("onNavShadowClick", map);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiHandleMPPageAction$showNavShadow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
