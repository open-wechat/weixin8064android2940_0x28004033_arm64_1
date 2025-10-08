package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f9 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ h9 f76105a;

    /* renamed from: b */
    public final /* synthetic */ c0 f76106b;

    /* renamed from: c */
    public final /* synthetic */ int f76107c;

    public f9(h9 h9Var, c0 c0Var, int i16) {
        this.f76105a = h9Var;
        this.f76106b = c0Var;
        this.f76107c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenMyAddress", "[openManageAddr]requestCode: %d, resultCode: %d, data: %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        h9 h9Var = this.f76105a;
        if (i16 != (h9Var.hashCode() & 65535)) {
            return false;
        }
        h9Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f76106b.a(this.f76107c, h9Var.u(str, jSONObject));
        return true;
    }
}
