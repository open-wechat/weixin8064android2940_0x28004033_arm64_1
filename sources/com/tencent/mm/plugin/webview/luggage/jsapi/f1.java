package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public class f1 extends s5 {
    @Override // zc.c
    public String b() {
        return "getLocalImgData";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        String strOptString = bVar.f443392b.f380908c.optString(gl.d4.COL_LOCALID);
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetLocalImgData", "localId is nil", null);
            bVar.c("invaild_localid", null);
        } else {
            IPCString iPCString = new IPCString();
            iPCString.f64406d = strOptString;
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, iPCString, e1.class, new d1(this, bVar));
        }
    }
}
