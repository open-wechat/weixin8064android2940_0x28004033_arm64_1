package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r4 implements lj4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f172418a;

    public r4(j4 j4Var, zc.b bVar) {
        this.f172418a = bVar;
    }

    @Override // lj4.e
    public void f(Bundle bundle) {
        this.f172418a.c(bundle.getString("err_msg", ""), null);
    }

    @Override // lj4.e
    public void g(Bundle bundle) {
        JSONObject jSONObject;
        String string = bundle.getString("event");
        String string2 = bundle.getString("data");
        zc.b bVar = this.f172418a;
        if (bVar.f443391a == null || TextUtils.isEmpty(string)) {
            return;
        }
        try {
            jSONObject = new JSONObject(string2);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        ((zc.a) bVar.f443391a).getRuntime().b(string, jSONObject);
    }
}
