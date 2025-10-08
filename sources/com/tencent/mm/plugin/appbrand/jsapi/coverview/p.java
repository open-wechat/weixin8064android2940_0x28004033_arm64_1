package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import nt0.i2;

/* loaded from: classes8.dex */
public class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f75986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f75987e;

    public p(u uVar, i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f75986d = i2Var;
        this.f75987e = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertImageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.JsApiInsertImageView", "onClick", null);
        m5 tVar = new t(null);
        HashMap map = new HashMap();
        i2 i2Var = this.f75986d;
        map.put("data", i2Var.f("data", ""));
        tVar.t(map);
        boolean zEquals = "webview".equals(i2Var.f("sendTo", null));
        com.tencent.mm.plugin.appbrand.jsapi.t tVar2 = this.f75987e;
        if (zEquals) {
            tVar2.w(tVar);
        } else {
            tVar2.j(tVar, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/coverview/JsApiInsertImageView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
