package com.tencent.mm.plugin.webview.core;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.OpenWebview;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class e2 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171798a;

    public e2(c3 c3Var) {
        this.f171798a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://openapi/openwebview/result?");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        OpenWebview.Resp resp = new OpenWebview.Resp();
        Uri uri = Uri.parse(url);
        resp.result = uri.getQuery();
        resp.errCode = x8.O(uri.getQueryParameter("errCode"), 0);
        resp.errStr = uri.getQueryParameter("errMsg");
        c3 c3Var = this.f171798a;
        resp.transaction = c3Var.d0().getStringExtra("transaction_for_openapi_openwebview");
        String queryParameter = uri.getQueryParameter("appid");
        if (x8.K0(queryParameter)) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "SDKOpenWebViewResultHandler handleUrl, appId is null", null);
            return true;
        }
        Bundle bundle = new Bundle();
        resp.toBundle(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        try {
            args.targetPkgName = c3Var.e0().J2(queryParameter);
            args.bundle = bundle;
            args.flags = 268435456;
            c3Var.o1();
            MMessageActV2.send(c3Var.Z(), args);
            c3Var.E0();
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(c3Var.o1(), e16, "", new Object[0]);
            return true;
        }
    }
}
