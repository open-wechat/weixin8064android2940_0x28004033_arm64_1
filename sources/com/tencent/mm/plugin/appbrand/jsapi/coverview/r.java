package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import java.util.ArrayList;
import java.util.HashMap;
import nt0.i2;

/* loaded from: classes8.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f75990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f75991e;

    public r(u uVar, i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f75990d = i2Var;
        this.f75991e = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i2 i2Var = this.f75990d;
        if (!i2Var.g("clickable")) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m5 tVar = new t(null);
        HashMap map = new HashMap();
        map.put("data", i2Var.f("data", ""));
        tVar.t(map);
        com.tencent.mm.plugin.appbrand.jsapi.t tVar2 = this.f75991e;
        tVar.p(tVar2);
        if ("webview".equals(i2Var.f("sendTo", null))) {
            tVar2.w(tVar);
        } else {
            tVar2.j(tVar, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
