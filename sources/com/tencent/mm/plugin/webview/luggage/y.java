package com.tencent.mm.plugin.webview.luggage;

import android.webkit.WebResourceResponse;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class y implements xe.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f172657a;

    public y(String str) {
        this.f172657a = "";
        this.f172657a = str;
    }

    @Override // xe.c
    public WebResourceResponse a(String str) throws IOException {
        try {
            WebResourceResponse webResourceResponse = new WebResourceResponse("application/javascript", ProtocolPackage.ServerEncoding, new ByteArrayInputStream((zc1.h.e("LuggageBridge.js") + this.f172657a).getBytes(rv.f32703b)));
            HashMap map = new HashMap();
            map.put("Cache-Control", "no-cache, no-store, must-revalidate");
            map.put("Pragma", "no-cache");
            map.put("Expires", "0");
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.LuggageMMJsBridgeResourceProvider", "", e16);
            return null;
        }
    }

    @Override // xe.c
    public String b() {
        return "weixin://bridge.js";
    }
}
