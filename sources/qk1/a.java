package qk1;

import com.tencent.mm.plugin.webview.luggage.jsapi.o3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public final class a extends o3 {
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.o3, com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        m2.j("MicroMsg.GamePrefetchJsApiRequest", "[game-web-prefetch] request curWebType: " + WebView.getCurrentModuleWebCoreType(), null);
        super.e(bVar);
    }
}
