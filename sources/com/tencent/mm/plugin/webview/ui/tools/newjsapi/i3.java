package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class i3 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f176105a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f176106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f176107c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176109e;

    public i3(String str, WebViewUI webViewUI, String str2, String str3, gj4.j jVar) {
        this.f176105a = str;
        this.f176106b = webViewUI;
        this.f176107c = str2;
        this.f176108d = str3;
        this.f176109e = jVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        HashMap map = new HashMap(1);
        if (z16) {
            String str2 = this.f176105a;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                map.put("event", StateEvent.ProcessResult.FAILED);
            } else {
                map.put("event", oa.b.SUCCESS);
                n4 n4Var = n4.f176254d;
                WebViewUI webViewUI = this.f176106b;
                String str3 = this.f176107c;
                String strAa = ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).aa(this.f176108d);
                lq4.b.f299301a.a(str2, str, 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "bobkw shareSendImg: " + strAa, null);
                ((b45.u5) p53.s1.a()).sa(webViewUI, str2, str3, 1, strAa, "", "", null);
                com.tencent.mm.ui.widget.snackbar.j.b(webViewUI.getString(R.string.fw6), null, webViewUI, null, null);
                ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str2);
            }
        } else {
            map.put("event", "canceled");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "initRecentForward-> showShareSnsConfirmDialog for recent forward event:" + map.get("event"), null);
        gj4.g gVar = this.f176109e.f247399d;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).n("onShareEmbedExcerptEvent", map);
    }
}
