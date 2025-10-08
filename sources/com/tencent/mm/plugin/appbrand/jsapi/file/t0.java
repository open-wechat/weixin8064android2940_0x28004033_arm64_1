package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayMap f76344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f76345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76346f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f76347g;

    public t0(ArrayMap arrayMap, p5 p5Var, int i16, v0 v0Var) {
        this.f76344d = arrayMap;
        this.f76345e = p5Var;
        this.f76346f = i16;
        this.f76347g = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : this.f76344d.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        v0 v0Var = this.f76347g;
        v0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76345e.a(this.f76346f, v0Var.u(str, jSONObject));
    }
}
