package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.EditText;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ga extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ga f175991d = new ga();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String str;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        boolean z16 = false;
        gj4.e3.a(msg.f247563h, false, null, (String) ((HashMap) msg.f247333a).get("appId"));
        if (((HashMap) msg.f247333a).get("action") != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestWxPayKeyboard", "action: %s", ((HashMap) msg.f247333a).get("action"));
            Object obj = ((HashMap) msg.f247333a).get("action");
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
            str = (String) obj;
        } else {
            str = "";
        }
        Context context = env.f247396a;
        if (context instanceof WebViewUI) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
            ViewGroup viewGroupX7 = ((WebViewUI) context).x7();
            switch (str.hashCode()) {
                case 48:
                    if (str.equals("0")) {
                        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).getClass();
                        if (viewGroupX7 instanceof WcPayKeyboard) {
                            ((WcPayKeyboard) viewGroupX7).i();
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletService", "hideNumKeyboard error, kbView is not WcPayKeyboard", null);
                        }
                        z16 = true;
                        break;
                    }
                    break;
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                    if (str.equals("1")) {
                        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).da(viewGroupX7);
                        z16 = true;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).getClass();
                        if (viewGroupX7 instanceof WcPayKeyboard) {
                            EditText editText = ((WcPayKeyboard) viewGroupX7).f200464y;
                            if (editText != null) {
                                editText.setText("");
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletService", "resetKeyboardAmount error, kbView is not WcPayKeyboard", null);
                        }
                        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).da(viewGroupX7);
                        z16 = true;
                        break;
                    }
                    break;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestWxPayKeyboard", "env.context is not WebViewUI", null);
        }
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        } else {
            gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 484;
    }

    @Override // gj4.q2
    public String c() {
        return "requestWxPayKeyboard";
    }
}
