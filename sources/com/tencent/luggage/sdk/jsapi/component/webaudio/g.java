package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.sdk.platformtools.m2;
import eo.d0;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.libwxaudio.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxAudioNativeInstallHelper f29091a;

    public g(WxAudioNativeInstallHelper wxAudioNativeInstallHelper) {
        this.f29091a = wxAudioNativeInstallHelper;
    }

    @Override // com.tencent.mm.libwxaudio.b
    public void loadLibrary(String str) {
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = this.f29091a;
        try {
            m2.j("Luggage.WxAudioNativeInstallHelper", "loadLibrary libName:%s", str);
            WxAudioNativeInstallHelper.class.getClassLoader();
            d0.n(str);
            wxAudioNativeInstallHelper.loadSoResult = true;
        } catch (SecurityException e16) {
            m2.n("Luggage.WxAudioNativeInstallHelper", e16, "load so %s error!!", str);
            wxAudioNativeInstallHelper.loadSoResult = false;
        } catch (UnsatisfiedLinkError e17) {
            m2.n("Luggage.WxAudioNativeInstallHelper", e17, "load so %s error!!", str);
            wxAudioNativeInstallHelper.loadSoResult = false;
        } catch (Throwable th6) {
            m2.n("Luggage.WxAudioNativeInstallHelper", th6, "load so %s error!!", str);
            wxAudioNativeInstallHelper.loadSoResult = false;
        }
    }
}
