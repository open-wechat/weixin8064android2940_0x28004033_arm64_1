package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.he;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1471;
    public static final String NAME = "shareImageTimeline";

    /* renamed from: g, reason: collision with root package name */
    public final int f78438g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String strA;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        String str2 = c0Var.I0().a0().f28810x;
        String strOptString = jSONObject.optString("imageUrl");
        Intent intent = new Intent();
        intent.putExtra("ksnsis_appbrand", true);
        intent.putExtra("Ksnsupload_type", 44);
        intent.putExtra("need_result", true);
        intent.putExtra("KBlockAdd", true);
        intent.putExtra("KsnsUpload_BrandUsername", str2);
        if (strOptString.startsWith("http://") || strOptString.startsWith("https://") || x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareImageTimeline", "imageUrl invalid".concat(strOptString), null);
            str = TextUtils.isEmpty("fail: imageUrl invalid") ? "fail:jsapi invalid request data" : "fail: imageUrl invalid";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
            return;
        }
        if (strOptString.startsWith("wxfile://")) {
            r6 absoluteFile = c0Var.getFileSystem().getAbsoluteFile(strOptString);
            if (absoluteFile == null || !absoluteFile.m()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareImageTimeline", "get image data failed".concat(strOptString), null);
                str = TextUtils.isEmpty("fail: get image data failed") ? "fail:jsapi invalid request data" : "fail: get image data failed";
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 101);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                c0Var.a(i16, u(str, jSONObject3));
                return;
            }
            strA = absoluteFile.o();
        } else {
            strA = he.a(strOptString, c0Var);
            if (x8.K0(strA)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareImageTimeline", "getImageTempPathFromPkg fail", null);
                c0Var.a(i16, o("fail: get image data failed"));
                return;
            }
        }
        intent.putExtra("sns_kemdia_path", strA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareImageTimeline", "local imagePath:%s", strA);
        ue.h.a(activityP0).f(new y0(this, activityP0, c0Var, i16));
        oq4.l.o(activityP0, "sns", ".ui.SnsUploadUI", intent, this.f78438g, false);
    }
}
