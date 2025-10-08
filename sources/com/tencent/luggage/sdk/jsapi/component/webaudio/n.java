package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxAudioNativeInstallHelper f29104d;

    public n(WxAudioNativeInstallHelper wxAudioNativeInstallHelper) {
        this.f29104d = wxAudioNativeInstallHelper;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f29104d) {
            if (this.f29104d.wxAudioNative != null) {
                m2.j("Luggage.WxAudioNativeInstallHelper", "DestroyTask destroy wxAudioNative", null);
                this.f29104d.wxAudioNative.destroyWebAudioContext();
                this.f29104d.wxAudioNative = null;
            } else {
                m2.j("Luggage.WxAudioNativeInstallHelper", "DestroyTask wxAudioNative is null", null);
            }
        }
    }
}
