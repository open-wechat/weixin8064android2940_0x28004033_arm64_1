package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class t implements o {

    /* renamed from: a */
    public String f78374a;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void a(q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("link");
        this.f78374a = strOptString;
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShareAppMessageBase", "hy: is h5 share type but no link!", null);
            throw new p("is h5 share type but no h5 link");
        }
        qVar.I.put("is_h5", Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void b(q qVar, SendAppMessageTask sendAppMessageTask, com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        sendAppMessageTask.B = 5;
        sendAppMessageTask.f78165o = this.f78374a;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void c(q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public void d(q qVar, Intent intent) {
        HashMap map = new HashMap(4);
        map.put("img_url", qVar.f78327i);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, qVar.f78324f);
        map.put("desc", qVar.f78325g);
        map.put("url", this.f78374a);
        intent.putExtra("webview_params", map);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.o
    public boolean e(q qVar) {
        String str = qVar.C;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.startsWith("delayLoadFile://");
    }

    public String toString() {
        return "ShareTypeH5{h5Link='" + this.f78374a + "'}";
    }
}
