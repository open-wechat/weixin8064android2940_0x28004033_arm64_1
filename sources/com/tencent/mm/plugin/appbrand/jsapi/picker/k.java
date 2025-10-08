package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.plugin.appbrand.utils.o2;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandEmptyPickerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public abstract class k extends ke1.c {

    /* renamed from: i */
    public static o2 f77856i = com.tencent.mm.plugin.appbrand.utils.o.f85270b;

    /* renamed from: e */
    public com.tencent.mm.plugin.appbrand.jsapi.j0 f77857e;

    /* renamed from: f */
    public WeakReference f77858f;

    /* renamed from: g */
    public int f77859g;

    /* renamed from: h */
    public String f77860h;

    public final void d(String str, Map map) {
        WeakReference weakReference = this.f77858f;
        if (weakReference == null || weakReference.get() == null || this.f77857e == null) {
            return;
        }
        ((com.tencent.mm.plugin.appbrand.jsapi.t) this.f77858f.get()).a(this.f77859g, this.f77857e.r(str, map));
    }

    public void e(JSONObject jSONObject) {
        this.f77860h = jSONObject.optString("headerText");
        f(jSONObject);
    }

    public abstract void f(JSONObject jSONObject);

    public final void g(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject, int i16, boolean z16) {
        this.f77857e = j0Var;
        this.f77858f = new WeakReference(tVar);
        this.f77859g = i16;
        e(jSONObject);
    }

    public final void h(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        WeakReference weakReference = this.f77858f;
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = weakReference == null ? null : (com.tencent.mm.plugin.appbrand.jsapi.t) weakReference.get();
        if (tVar == null) {
            return;
        }
        tVar.p(runnable);
    }

    final void i() {
        if (((AppBrandEmptyPickerView) c(AppBrandEmptyPickerView.class)) == null) {
            m2.e("MicroMsg.AppBrand.JsApiPickerHandler", "showEmptyView settlePicker returns NULL", null);
        } else {
            this.f288792d.setOnResultListener(new j(this));
            this.f288792d.i();
        }
    }
}
