package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.ed;
import com.tencent.mm.plugin.webview.ui.tools.tc;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f175885d = new b0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        if (context instanceof WebViewUI) {
            WebViewUI webViewUI = (WebViewUI) context;
            if (webViewUI.f173777n2 != null) {
                Bundle bundle = new Bundle();
                String str = (String) ((HashMap) msg.f247333a).get("url");
                String str2 = (String) ((HashMap) msg.f247333a).get("brandName");
                String str3 = (String) ((HashMap) msg.f247333a).get("userName");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    bundle.putString("key_brand_name", str2);
                    bundle.putString("key_brand_user_name", str3);
                    bundle.putString("key_url", str);
                }
                bundle.putBoolean("key_current_info_show", true);
                ed edVar = webViewUI.f173777n2;
                edVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).B(new tc(edVar, bundle));
            }
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return u51.q.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "currentMpInfoShow";
    }
}
