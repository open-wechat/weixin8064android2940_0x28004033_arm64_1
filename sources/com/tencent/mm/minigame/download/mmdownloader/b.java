package com.tencent.mm.minigame.download.mmdownloader;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1520;
    public static final String NAME = "addDownloadTaskForWVA";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        t8 t8Var = (t8) lVar;
        try {
            new JsApiAddDownloadTaskForWVA$AddDownloadTask(this, t8Var, i16, jSONObject).d();
            h.z(t8Var);
        } catch (IOException unused) {
            String str = TextUtils.isEmpty("fail: destPath resolve failed") ? "fail:jsapi invalid request data" : "fail: destPath resolve failed";
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str, jSONObject2));
        }
    }
}
