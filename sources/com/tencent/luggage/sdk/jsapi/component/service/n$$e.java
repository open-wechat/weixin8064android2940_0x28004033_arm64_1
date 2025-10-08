package com.tencent.luggage.sdk.jsapi.component.service;

import android.webkit.ValueCallback;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class n$$e implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((y) obj);
        appServiceSkylineExtensionImpl.f29223e = true;
        synchronized (appServiceSkylineExtensionImpl.f29226h) {
            while (!appServiceSkylineExtensionImpl.f29226h.isEmpty()) {
                Runnable runnable = (Runnable) appServiceSkylineExtensionImpl.f29226h.pollFirst();
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }
}
