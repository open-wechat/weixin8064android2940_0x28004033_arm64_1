package com.tencent.mm.plugin.webview.luggage.util;

import android.os.Bundle;
import android.os.Looper;
import android.webkit.URLUtil;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.modeltools.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class g {
    public static WebViewJSSDKFileItem a(String str) {
        if (!x8.K0(str)) {
            return a3.q() ? z.Ca().b(str) : (WebViewJSSDKFileItem) d0.f(z9.f182649a, new IPCString(str), e.class);
        }
        m2.e("MicroMsg.LuggageWebViewUtil", "get by local id error, local id is null or nil", null);
        return null;
    }

    public static boolean b() {
        if (a3.q()) {
            return j1.a();
        }
        Bundle bundle = (Bundle) d0.f(z9.f182649a, null, f.class);
        if (bundle != null) {
            return bundle.getBoolean("has_set_uin", false);
        }
        return true;
    }

    public static boolean c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(d4.COL_USERNAME, str);
        Bundle bundle2 = (Bundle) d0.f(z9.f182649a, bundle, d.class);
        if (bundle2 != null) {
            return bundle2.getBoolean("is_biz_contact", false);
        }
        return false;
    }

    public static boolean d(String str) {
        return !x8.K0(str) && (URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str));
    }

    public static JSONObject e(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.LuggageWebViewUtil", e16.getMessage(), null);
            return null;
        }
    }

    public static void f(Runnable runnable) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            x3.h(runnable);
        } else {
            runnable.run();
        }
    }
}
