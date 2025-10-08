package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes6.dex */
public class o2 extends com.tencent.xweb.s0 {

    /* renamed from: b, reason: collision with root package name */
    public final MMWebView f177309b;

    /* renamed from: a, reason: collision with root package name */
    public int f177308a = 0;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.modeltools.o0 f177310c = new com.tencent.mm.plugin.webview.modeltools.o0();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentSkipListSet f177311d = new ConcurrentSkipListSet(new f2(this));

    public o2(MMWebView mMWebView) {
        this.f177309b = mMWebView;
    }

    @Override // com.tencent.xweb.s0
    public void g(String str, GeolocationPermissions.Callback callback) {
        MMWebView mMWebView = this.f177309b;
        Activity activityA = mt4.a.a(mMWebView.getContext());
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMWebChromeClient", "onGeolocationPermissionsShowPrompt with origin(%s) NULL activity, return denial", str);
            callback.invoke(str, false, false);
        } else {
            this.f177310c.g(activityA, mMWebView.getUrl(), "", mMWebView.f197977v, "", str, callback);
        }
    }

    @Override // com.tencent.xweb.s0
    public boolean i(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        Activity activityA = mt4.a.a(this.f177309b.getContext());
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMWebChromeClient", "onJsAlert with url(%s) message(%s), NULL activity, return cancel", str, str2);
            zVar.a();
            return true;
        }
        g2 g2Var = new g2(this, zVar);
        int i16 = this.f177308a + 1;
        this.f177308a = i16;
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = i16 > 2 ? tw4.e1.A(activityA, str2, "", activityA.getString(R.string.lao), activityA.getString(R.string.f46478x1), new h2(this, g2Var), new i2(this, g2Var), R.color.f36137vo) : tw4.e1.x(activityA, str2, "", activityA.getString(R.string.f46478x1), new j2(this, g2Var));
        if (g0VarA == null) {
            return false;
        }
        g0VarA.setCanceledOnTouchOutside(false);
        g0VarA.l(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean j(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        Activity activityA = mt4.a.a(this.f177309b.getContext());
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMWebChromeClient", "onJsConfirm with url(%s) message(%s), NULL activity, return cancel", str, str2);
            zVar.a();
            return true;
        }
        g2 g2Var = new g2(this, zVar);
        int i16 = this.f177308a + 1;
        this.f177308a = i16;
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = i16 > 2 ? tw4.e1.A(activityA, str2, "", activityA.getString(R.string.lao), activityA.getString(R.string.f46478x1), new k2(this, g2Var), new l2(this, g2Var), R.color.f35587g4) : tw4.e1.J(activityA, false, str2, "", activityA.getString(R.string.f46478x1), activityA.getString(R.string.f46319sg), new m2(this, g2Var), new n2(this, g2Var));
        if (g0VarA == null) {
            return false;
        }
        g0VarA.setCancelable(false);
        g0VarA.setCanceledOnTouchOutside(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean k(WebView webView, String str, String str2, String str3, com.tencent.xweb.y yVar) {
        Activity activityA = mt4.a.a(this.f177309b.getContext());
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMWebChromeClient", "onJsPrompt with url(%s) message(%s), NULL activity, return cancel", str, str2);
            yVar.a();
            return true;
        }
        new g2(this, yVar);
        com.tencent.mm.ui.widget.dialog.g0 g0VarM = tw4.e1.M(activityA, str2, str3, "", Integer.MAX_VALUE, new e2(this, yVar));
        if (g0VarM == null) {
            return false;
        }
        g0VarM.setCancelable(false);
        g0VarM.setCanceledOnTouchOutside(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest permissionRequest) {
        MMWebView mMWebView = this.f177309b;
        Activity activityA = mt4.a.a(mMWebView.getContext());
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMWebChromeClient", "onPermissionRequest NULL activity", null);
        } else {
            this.f177310c.h(permissionRequest, activityA, mMWebView.getUrl());
        }
    }

    @Override // com.tencent.xweb.s0
    public void o(WebView webView, String str) {
    }

    public void s() {
        Activity activityA = mt4.a.a(this.f177309b.getContext());
        if (activityA == null) {
            return;
        }
        activityA.finish();
    }
}
