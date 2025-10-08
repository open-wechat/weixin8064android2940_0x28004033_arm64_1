package com.tencent.mm.plugin.webview.core;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLDecoder;

/* loaded from: classes6.dex */
public final class h2 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171816a;

    public h2(c3 c3Var) {
        this.f171816a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://private/gethtml/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        c3 c3Var = this.f171816a;
        kotlin.jvm.internal.o.g(url, "url");
        String strSubstring = url.substring(25);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        try {
            String strDecode = URLDecoder.decode(strSubstring);
            Bundle bundle = new Bundle();
            bundle.putString("nowUrl", c3Var.f171776y1);
            String stringExtra = c3Var.d0().getStringExtra("tweetid");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            bundle.putString("tweetid", stringExtra);
            bundle.putString("htmlData", strDecode);
            bundle.putInt("type", c3Var.d0().getIntExtra("type", 0));
            c3Var.e0().Qe(3, bundle, c3Var.V());
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(c3Var.o1(), "edw ViewImageGetHtmlHandler handleUrl, ex = " + e16.getMessage(), null);
            return false;
        }
    }
}
