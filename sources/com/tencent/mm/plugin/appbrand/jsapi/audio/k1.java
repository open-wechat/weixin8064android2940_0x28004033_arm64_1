package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Vector;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 295;
    public static final String NAME = "operateRecorder";

    /* renamed from: n, reason: collision with root package name */
    public static final Vector f74777n = new Vector();

    /* renamed from: g, reason: collision with root package name */
    public j1 f74778g;

    /* renamed from: h, reason: collision with root package name */
    public p5 f74779h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.v0 f74780i;

    /* renamed from: m, reason: collision with root package name */
    public cb1.w0 f74781m;

    public static void C(k1 k1Var, boolean z16) {
        k1Var.getClass();
        if (!x3.e()) {
            x3.h(new g1(k1Var, z16));
            return;
        }
        p5 p5Var = k1Var.f74779h;
        if (p5Var == null || p5Var.getRuntime() == null) {
            return;
        }
        if (z16) {
            k1Var.f74781m = cb1.c.a(k1Var.f74779h.getRuntime()).i(cb1.d.VOICE);
            return;
        }
        cb1.w0 w0Var = k1Var.f74781m;
        if (w0Var != null) {
            w0Var.dismiss();
            k1Var.f74781m = null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void A(t8 t8Var, JSONObject jSONObject, int i16) {
        boolean zA;
        ib1.e1.a(t8Var.getAppId(), new h1(this, t8Var, jSONObject, i16));
        Activity activity = t8Var.getContext() instanceof Activity ? (Activity) t8Var.getContext() : null;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Record.JsApiOperateRecorder", "operateRecorder, pageContext is null", null);
            t8Var.a(i16, o("fail"));
            zA = false;
        } else {
            zA = ue.u.a(activity, t8Var, "android.permission.RECORD_AUDIO", 116, "", "");
            if (zA) {
                ib1.e1.c(t8Var.getAppId());
            }
        }
        if (!zA) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Record.JsApiOperateRecorder", "operateRecorder, requestPermission fail", null);
            t8Var.a(i16, o("fail:system permission denied"));
            return;
        }
        com.tencent.mm.plugin.appbrand.page.g3 g3VarD0 = t8Var.getRuntime().d0();
        if (g3VarD0.getCurrentPage() == null || g3VarD0.getCurrentPage().getCurrentPageView() == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        this.f74779h = g3VarD0.getCurrentPage().getCurrentPageView();
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Record.JsApiOperateRecorder", "operateRecorder, data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        String appId = t8Var.getAppId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.JsApiOperateRecorder", "operateRecorder appId:%s, data:%s", appId, jSONObject.toString());
        if (this.f74778g == null) {
            this.f74778g = new j1(this, t8Var, i16);
        }
        j1 j1Var = this.f74778g;
        j1Var.f74760h = i16;
        j1Var.f74762m = appId;
        j1Var.f74763n = jSONObject.toString();
        j1 j1Var2 = this.f74778g;
        j1Var2.f74761i = com.tencent.mm.app.z.f51272c;
        if (this.f74780i == null) {
            this.f74780i = new f1(this, appId, t8Var, i16);
        }
        j1Var2.f74756d = this.f74780i;
        j1Var2.c();
    }
}
