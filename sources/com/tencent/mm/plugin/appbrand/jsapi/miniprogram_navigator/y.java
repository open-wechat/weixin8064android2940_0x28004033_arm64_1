package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f77423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge.n f77424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f77425f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77426g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f77427h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f77428i;

    public y(AppBrandRuntime appBrandRuntime, ge.n nVar, Object obj, com.tencent.mm.plugin.appbrand.y yVar, int i16, z zVar) {
        this.f77423d = appBrandRuntime;
        this.f77424e = nVar;
        this.f77425f = obj;
        this.f77426g = yVar;
        this.f77427h = i16;
        this.f77428i = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        t8 t8VarG0 = this.f77423d.g0();
        if (t8VarG0 != null) {
            c cVar = new c();
            cVar.s("appid", this.f77424e.f70470m);
            cVar.s(WxaLiteAppInfo.KEY_EXTRA_DATA, this.f77425f);
            cVar.p(t8VarG0);
            cVar.m();
        }
        com.tencent.mm.plugin.appbrand.y yVar = this.f77426g;
        int i16 = this.f77427h;
        z zVar = this.f77428i;
        zVar.getClass();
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
        yVar.a(i16, zVar.u(str, jSONObject));
    }
}
