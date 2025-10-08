package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes.dex */
public final class i1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i1 f176099d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f176100e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f176101f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f176102g;

    static {
        i1 i1Var = new i1();
        f176099d = i1Var;
        f176100e = je.a.a(i1Var);
        f176101f = com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX;
        f176102g = com.tencent.mm.plugin.appbrand.jsapi.pay.s.NAME;
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String strA0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        af0.c.b("MicroMsg.JsApiGetEncryptHKPasswd", "handle msg", new Object[0]);
        if (msg.f247333a.isEmpty()) {
            env.f247399d.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("appId", (String) msg.f247333a.get("appId"));
        intent.putExtra("timeStamp", (String) msg.f247333a.get("timeStamp"));
        intent.putExtra("nonceStr", (String) msg.f247333a.get("nonceStr"));
        intent.putExtra("packageExt", (String) msg.f247333a.get("package"));
        intent.putExtra("signtype", (String) msg.f247333a.get("signType"));
        intent.putExtra("paySignature", (String) msg.f247333a.get("paySign"));
        yb0.m2 m2VarA = env.a();
        if (m2VarA == null || (strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA).a0()) == null) {
            MMWebView mMWebView = env.f247400e;
            String url = mMWebView != null ? mMWebView.getUrl() : null;
            strA0 = url == null ? "" : url;
        }
        intent.putExtra("url", strA0);
        intent.putExtra("source_type", 1);
        intent.putExtra("intent_jump_ui", com.tencent.mm.plugin.appbrand.jsapi.pay.s.NAME);
        Context context = env.f247396a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        oq4.l.w((MMActivity) context, ".plugin.wallet.ui.WalletJsApiAdapterUI", intent, f176100e, new h1(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return f176101f;
    }

    @Override // gj4.q2
    public String c() {
        return f176102g;
    }
}
