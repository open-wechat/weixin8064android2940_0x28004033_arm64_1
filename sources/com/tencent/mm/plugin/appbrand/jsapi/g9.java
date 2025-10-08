package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g9 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ h9 f76451a;

    /* renamed from: b */
    public final /* synthetic */ c0 f76452b;

    /* renamed from: c */
    public final /* synthetic */ int f76453c;

    public g9(h9 h9Var, c0 c0Var, int i16) {
        this.f76451a = h9Var;
        this.f76452b = c0Var;
        this.f76453c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        Map mapA;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenMyAddress", "[openSelectAddr]requestCode: %d, resultCode: %d data: %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        h9 h9Var = this.f76451a;
        if (i16 != (h9Var.hashCode() & 65535)) {
            return false;
        }
        int i18 = this.f76453c;
        c0 c0Var = this.f76452b;
        if (i17 == -1 && intent != null && (mapA = e.a(intent)) != null) {
            h9Var.getClass();
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!(mapA instanceof HashMap)) {
                mapA = new HashMap(mapA);
            }
            mapA.put("errno", 0);
            c0Var.a(i18, h9Var.t("ok", mapA));
            return true;
        }
        if (i17 == 0) {
            h9Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i18, h9Var.u(str2, jSONObject));
            return true;
        }
        h9Var.getClass();
        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i18, h9Var.u(str2, jSONObject2));
        return true;
    }
}
