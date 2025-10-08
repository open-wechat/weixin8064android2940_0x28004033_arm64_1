package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class e5 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f175948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f175949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175950f;

    public e5(WeakReference weakReference, int i16, String str) {
        this.f175948d = weakReference;
        this.f175949e = i16;
        this.f175950f = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        gj4.g gVar = (gj4.g) this.f175948d.get();
        boolean z16 = bundle.getBoolean("ret");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed", "WebPrefetchAsyncTask callback jsapi: %s, ret: %s", gVar, Boolean.valueOf(z16));
        if (gVar != null) {
            if (this.f175949e == 0) {
                ql3.f.INSTANCE.t(1454L, 192L, 1L);
            }
            String str = this.f175950f;
            if (!z16) {
                gVar.c(str, "onWebPageUrlExposed:fail", null);
                return;
            }
            HashMap map = new HashMap();
            String string = bundle.getString("url_result");
            if (!(string == null || string.length() == 0)) {
                map.put("result_list", string);
            }
            gVar.c(str, "onWebPageUrlExposed:ok", map);
        }
    }
}
