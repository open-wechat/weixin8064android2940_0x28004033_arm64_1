package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class l0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final Activity f76566e;

    /* renamed from: f, reason: collision with root package name */
    public final int f76567f;

    public l0(j0 j0Var, com.tencent.mm.plugin.appbrand.t8 t8Var, com.tencent.mm.plugin.appbrand.page.p5 p5Var, JSONObject jSONObject, int i16) {
        super(j0Var, t8Var, p5Var, jSONObject, i16);
        Activity activityU = t8Var.getRuntime().U();
        this.f76566e = activityU;
        if (activityU == null) {
            throw new IllegalArgumentException("JsApiActivityResultRequest. Activity is null");
        }
        this.f76567f = j0Var.hashCode() & 65535;
    }

    public abstract boolean a(Activity activity, JSONObject jSONObject, int i16);

    public abstract void b(int i16, String str);

    public abstract void c(int i16, Intent intent);

    public void d() {
        Activity activity = this.f76566e;
        ue.h.a(activity).f(new k0(this));
        if (a(activity, this.f76761b, this.f76567f)) {
            return;
        }
        b(-1, "fail:system error {{launch fail}}");
    }
}
