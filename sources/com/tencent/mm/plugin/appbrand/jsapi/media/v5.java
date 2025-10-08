package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mm.vfs.e8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v5 implements com.tencent.mm.plugin.appbrand.utils.q2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f77249a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77250b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f77251c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f77252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77253e;

    public v5(String str, com.tencent.mm.plugin.appbrand.y yVar, int i16, w5 w5Var, JSONObject jSONObject) {
        this.f77249a = str;
        this.f77250b = yVar;
        this.f77251c = i16;
        this.f77252d = w5Var;
        this.f77253e = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.q2
    public void a(String str, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "onPathResolve, imageUrl: " + this.f77249a + ", resolvedPath: " + str + ", isPathCreated: " + z16, null);
        boolean z17 = str == null || str.length() == 0;
        w5 w5Var = this.f77252d;
        int i16 = this.f77251c;
        com.tencent.mm.plugin.appbrand.y yVar = this.f77250b;
        if (!z17) {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                Activity activityU = yVar.getRuntime().U();
                if (activityU != null) {
                    com.tencent.mm.plugin.appbrand.y yVar2 = this.f77250b;
                    yVar2.p(new u5(activityU, str, yVar2, this.f77253e, this.f77252d, this.f77251c, z16));
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiEditImage", "onPathResolve, hostActivity is null", null);
                w5Var.getClass();
                String str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                yVar.a(i16, w5Var.u(str3, jSONObject));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiEditImage", "onPathResolve, resolvedPath is not exist", null);
        w5Var.getClass();
        String str5 = TextUtils.isEmpty("fail:Parse imageUrl fail, maybe imageUrl is illegal?") ? "fail:jsapi invalid request data" : "fail:Parse imageUrl fail, maybe imageUrl is illegal?";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        yVar.a(i16, w5Var.u(str5, jSONObject2));
    }
}
