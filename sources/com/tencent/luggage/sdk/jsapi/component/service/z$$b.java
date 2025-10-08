package com.tencent.luggage.sdk.jsapi.component.service;

import android.webkit.ValueCallback;
import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes8.dex */
public final /* synthetic */ class z$$b implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = (AppServiceSkylineExtensionImpl) ((y) obj);
        m2.j("AppServiceSkylineExtensionImpl", "dispatchDestroy " + appServiceSkylineExtensionImpl.hashCode(), null);
        appServiceSkylineExtensionImpl.f29225g = true;
        SkylineRuntime skylineRuntime = appServiceSkylineExtensionImpl.f29222d;
        m2.j("SkylinePreloader", "destroySkylineRuntime skylineRuntime:" + skylineRuntime + " preloadSkylineRuntime:" + ke.h1.f288623c, null);
        if (skylineRuntime == null || !kotlin.jvm.internal.o.b(skylineRuntime, ke.h1.f288623c)) {
            return;
        }
        m2.j("SkylinePreloader", "reset", null);
        ke.h1.f288623c = null;
        ke.h1.f288624d = false;
        ke.h1.f288625e = 0;
    }
}
