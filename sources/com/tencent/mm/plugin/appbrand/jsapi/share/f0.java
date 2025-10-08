package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f0 implements com.tencent.mm.plugin.appbrand.utils.q2 {

    /* renamed from: a */
    public final /* synthetic */ t8 f78239a;

    /* renamed from: b */
    public final /* synthetic */ int f78240b;

    /* renamed from: c */
    public final /* synthetic */ g0 f78241c;

    /* renamed from: d */
    public final /* synthetic */ WxaInfo f78242d;

    /* renamed from: e */
    public final /* synthetic */ String f78243e;

    /* renamed from: f */
    public final /* synthetic */ String f78244f;

    public f0(t8 t8Var, int i16, g0 g0Var, WxaInfo wxaInfo, String str, String str2) {
        this.f78239a = t8Var;
        this.f78240b = i16;
        this.f78241c = g0Var;
        this.f78242d = wxaInfo;
        this.f78243e = str;
        this.f78244f = str2;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.q2
    public void a(String str, boolean z16) throws JSONException {
        String str2;
        String str3;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage onPathResolve localPath: " + str + " isPathCreated:" + z16, null);
        boolean zK0 = x8.K0(str);
        int i16 = this.f78240b;
        g0 g0Var = this.f78241c;
        t8 t8Var = this.f78239a;
        if (zK0) {
            g0Var.getClass();
            str2 = TextUtils.isEmpty(null) ? "imagePath is illegal" : null;
            str3 = str2 != null ? str2 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", -1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, g0Var.u(str3, jSONObject));
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.f(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage %s is not image", str);
            w6.h(str);
            g0Var.getClass();
            str2 = TextUtils.isEmpty(null) ? "imagePath is illegal" : null;
            str3 = str2 != null ? str2 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", -1);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, g0Var.u(str3, jSONObject2));
            return;
        }
        Activity activityP0 = t8Var.p0();
        if (activityP0 != null) {
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", str);
            intent.putExtra("scene_from", 23);
            intent.putExtra("Retr_Msg_Type", 5);
            intent.putExtra("wxaInfo", this.f78242d);
            intent.putExtra("weAppSourceUserName", this.f78243e);
            intent.putExtra("Select_Conv_User", this.f78244f);
            ue.h.a(activityP0).f(new e0(g0Var, activityP0, t8Var, i16));
            oq4.l.v(activityP0, ".ui.transmit.MsgRetransmitUI", intent, g0Var.f78248g);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Luggage.JsApiShareEmojiMessage", "shareEmojiMessage fail, context is null", null);
        g0Var.getClass();
        str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str3 = str2 != null ? str2 : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 4);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        t8Var.a(i16, g0Var.u(str3, jSONObject3));
    }
}
