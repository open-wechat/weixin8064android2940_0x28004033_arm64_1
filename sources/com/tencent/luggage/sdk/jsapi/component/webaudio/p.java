package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p implements WxAudioNative.NativeAudioPcmCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxAudioNativeInstallHelper f29107a;

    public p(WxAudioNativeInstallHelper wxAudioNativeInstallHelper) {
        this.f29107a = wxAudioNativeInstallHelper;
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeAudioPcmCallback
    public void onPcmCallback(String str, byte[] bArr, int i16, int i17, int i18, int i19) {
        v93.a aVar;
        if (this.f29107a.mAudioOutputListener == null) {
            return;
        }
        synchronized (this.f29107a.sessionIdMap) {
            if (this.f29107a.sessionIdMap.containsKey(str)) {
                aVar = (v93.a) this.f29107a.sessionIdMap.get(str);
            } else {
                v93.a aVar2 = new v93.a(3, "wx_webaudio_mix_audio_buffer_" + str);
                m2.j("Luggage.WxAudioNativeInstallHelper", "create new session: %s", str);
                this.f29107a.sessionIdMap.put(str, aVar2);
                this.f29107a.mAudioOutputListener.c(aVar2);
                aVar = aVar2;
            }
        }
        this.f29107a.mAudioOutputListener.a(aVar, 1, i17, i18, bArr);
    }
}
