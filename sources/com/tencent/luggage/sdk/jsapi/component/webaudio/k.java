package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f29100d;

    public k(m mVar) {
        this.f29100d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f29100d;
        if (mVar.f29103e.wxAudioNative != null) {
            m2.j("Luggage.WxAudioNativeInstallHelper", "app enter suspend, pause all players", null);
            mVar.f29103e.wxAudioNative.forcePauseAllPlayer(false);
        }
    }
}
