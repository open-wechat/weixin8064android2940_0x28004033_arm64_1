package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f29101d;

    public l(m mVar) {
        this.f29101d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f29101d;
        if (mVar.f29103e.wxAudioNative != null) {
            m2.j("Luggage.WxAudioNativeInstallHelper", "app enter fg, resume players if need", null);
            mVar.f29103e.wxAudioNative.forceResumeAllPlayer(false);
        }
    }
}
