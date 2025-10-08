package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.MiniProgramNavigationBackResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77391f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f77392g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n f77393h;

    public m(n nVar, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, JSONObject jSONObject, JSONObject jSONObject2, int i16) {
        this.f77393h = nVar;
        this.f77389d = c0Var;
        this.f77390e = jSONObject;
        this.f77391f = jSONObject2;
        this.f77392g = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77389d;
        c0Var.getRuntime().o(MiniProgramNavigationBackResult.a(c0Var.getRuntime(), this.f77390e, this.f77391f), null);
        n nVar = this.f77393h;
        nVar.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(this.f77392g, nVar.u(str, jSONObject));
    }
}
