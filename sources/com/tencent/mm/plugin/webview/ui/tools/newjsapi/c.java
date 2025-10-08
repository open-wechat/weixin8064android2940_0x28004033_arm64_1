package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.stubs.logger.Log;

/* loaded from: classes.dex */
public final class c extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f175903d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f175904e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f175905f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f175906g;

    static {
        c cVar = new c();
        f175903d = cVar;
        f175904e = je.a.a(cVar);
        f175905f = 471;
        f175906g = "requestHKCashier";
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String strA0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Log.i("MicroMsg.JSApiRequestHKCashier", "start handle msg");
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
        intent.putExtra("intent_jump_ui", "requestHKCashier");
        Context context = env.f247396a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        oq4.l.w((MMActivity) context, ".plugin.wallet.ui.WalletJsApiAdapterUI", intent, f175904e, new b(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return f175905f;
    }

    @Override // gj4.q2
    public String c() {
        return f175906g;
    }
}
