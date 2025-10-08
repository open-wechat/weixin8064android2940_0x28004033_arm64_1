package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import nt0.i2;

/* loaded from: classes8.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f75950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f75951e;

    public a0(e0 e0Var, i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f75950d = i2Var;
        this.f75951e = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i2 i2Var = this.f75950d;
        if (!i2Var.g("clickable")) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.JsApiInsertTextView", "onClick", null);
        m5 c0Var = new c0(null);
        HashMap map = new HashMap();
        map.put("data", i2Var.f("data", ""));
        c0Var.t(map);
        boolean zEquals = "webview".equals(i2Var.f("sendTo", null));
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f75951e;
        if (zEquals) {
            tVar.w(c0Var);
        } else {
            tVar.j(c0Var, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertTextView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
