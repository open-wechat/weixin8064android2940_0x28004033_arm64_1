package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class c4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setDesktopInfo";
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
        String strOptString = bVar.f443392b.f380908c.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = bVar.f443392b.f380908c.optString("icon_url");
        String strOptString3 = bVar.f443392b.f380908c.optString("jump_url");
        x8.K0(strOptString);
        x8.K0(strOptString2);
        x8.K0(strOptString3);
        bVar.a();
    }
}
