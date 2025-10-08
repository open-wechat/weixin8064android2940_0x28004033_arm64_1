package com.tencent.mm.plugin.appbrand.page;

import android.util.DisplayMetrics;
import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class jc implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nc f81693a;

    public jc(nc ncVar) {
        this.f81693a = ncVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        nc ncVar = this.f81693a;
        if (ncVar.f81825d.S()) {
            if (!"undefined".equals(str)) {
                float fK = com.tencent.mm.sdk.platformtools.x8.K(str, -1.0f);
                if (fK > 0.0f) {
                    com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "[%s] update density with window.devicePixelRatio = %s", ncVar.a(), str);
                    float pixelRatio = ncVar.f81825d.f81327s.getPixelRatio();
                    if (fK != pixelRatio) {
                        com.tencent.mm.sdk.platformtools.m2.s("Luggage.MPPageViewRenderer", "[%s] mismatch devicePixelRatio!!! interface[%f], WebView[%f]", ncVar.a(), Float.valueOf(pixelRatio), Float.valueOf(fK));
                    }
                    if (fK > 0.0f) {
                        zc1.z.f443519b = Float.valueOf(fK);
                        return;
                    } else {
                        DisplayMetrics displayMetrics = zc1.z.f443518a;
                        return;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.MPPageViewRenderer", "[%s] invalid window.devicePixelRatio %s", ncVar.a(), str);
        }
    }
}
