package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class h4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setPageTitle";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetPageTitle", "invokeInOwn", null);
        String strOptString = bVar.f443392b.f380908c.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (x8.K0(bVar.f443392b.f380908c.optString("color"))) {
            ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).I(strOptString, 0);
        } else {
            ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).I(strOptString, com.tencent.mm.plugin.webview.ui.tools.z0.c(bVar.f443392b.f380908c.optString("color"), ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d.getResources().getColor(R.color.f35427bl)));
        }
        bVar.a();
    }
}
