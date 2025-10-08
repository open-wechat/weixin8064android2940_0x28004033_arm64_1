package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.i7;
import java.util.Arrays;

/* loaded from: classes6.dex */
public class m0 implements i7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174499d;

    public m0(BaseSearchWebViewUI baseSearchWebViewUI) {
        this.f174499d = baseSearchWebViewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onScreenShot\uff0c path = " + str + "\uff0c dateAdded = " + j16, null);
        BaseSearchWebViewUI baseSearchWebViewUI = this.f174499d;
        ik4.x xVar = baseSearchWebViewUI.f174293u3;
        if (xVar != null) {
            BaseWebSearchWebView baseWebSearchWebView = (BaseWebSearchWebView) baseSearchWebViewUI.f173760g;
            xVar.getClass();
            if (baseWebSearchWebView != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchJSApi", "onScreenShot!", null);
                String string = xVar.g().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", "onUserCaptureScreen", string);
                    String str2 = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{"onUserCaptureScreen", "onUserCaptureScreen", string}, 3));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    ah0.v.V(new vh4.h0(baseWebSearchWebView, str2));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
                }
            }
        }
    }
}
