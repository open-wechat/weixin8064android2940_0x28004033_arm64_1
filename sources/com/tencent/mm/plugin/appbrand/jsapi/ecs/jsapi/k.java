package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;
import ox.m1;
import ox.y1;

/* loaded from: classes.dex */
public final class k implements y1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f76066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f76068c;

    public k(c0 c0Var, int i16, j0 j0Var) {
        this.f76066a = c0Var;
        this.f76067b = i16;
        this.f76068c = j0Var;
    }

    @Override // ox.y1
    public void a() throws JSONException {
        j0 j0Var = this.f76068c;
        j0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76066a.a(this.f76067b, j0Var.u(str, jSONObject));
    }

    @Override // ox.y1
    public void b(m1 event) throws JSONException {
        kotlin.jvm.internal.o.g(event, "event");
        this.f76066a.e("onEcsEvent", ((ay.a) event).a(), 0);
    }

    @Override // ox.y1
    public void c(JSONObject jSONObject) throws JSONException {
        j0 j0Var = this.f76068c;
        j0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76066a.a(this.f76067b, j0Var.u(str, jSONObject));
    }

    @Override // ox.y1
    public void d(JSONObject jSONObject) throws JSONException {
        j0 j0Var = this.f76068c;
        j0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76066a.a(this.f76067b, j0Var.u(str, jSONObject));
    }

    @Override // ox.y1
    public void onCancel() throws JSONException {
        j0 j0Var = this.f76068c;
        j0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "cancel" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 1);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76066a.a(this.f76067b, j0Var.u(str, jSONObject));
    }
}
