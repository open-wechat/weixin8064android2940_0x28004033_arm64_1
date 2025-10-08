package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29105d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxAudioNativeInstallHelper f29106e;

    public o(WxAudioNativeInstallHelper wxAudioNativeInstallHelper, String str) {
        this.f29106e = wxAudioNativeInstallHelper;
        this.f29105d = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void b() {
        m2.j("Luggage.WxAudioNativeInstallHelper", "onCreate, appId:%s", this.f29105d);
        v93.i.s().f();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        String str = this.f29105d;
        m2.j("Luggage.WxAudioNativeInstallHelper", "onDestroy, appId:%s", str);
        WxAudioNativeInstallHelper.mAppIdList.remove(str);
        v93.i.s().a();
        this.f29106e.removeAudioOutputListener();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        m2.j("Luggage.WxAudioNativeInstallHelper", "onPause, appId:%s", this.f29105d);
        this.f29106e.pauseAudio();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j("Luggage.WxAudioNativeInstallHelper", "onResume, appId:%s", this.f29105d);
        this.f29106e.resumeAudio();
    }
}
