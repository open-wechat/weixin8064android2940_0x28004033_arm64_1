package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.plugin.appbrand.jsruntime.f0;

/* loaded from: classes8.dex */
public class m implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ f0 f29102d;

    /* renamed from: e */
    public final /* synthetic */ WxAudioNativeInstallHelper f29103e;

    public m(WxAudioNativeInstallHelper wxAudioNativeInstallHelper, f0 f0Var) {
        this.f29103e = wxAudioNativeInstallHelper;
        this.f29102d = f0Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (this.f29103e.wxAudioNative == null) {
            return;
        }
        r11.b bVar2 = r11.b.SUSPEND;
        f0 f0Var = this.f29102d;
        if (bVar2 == bVar) {
            f0Var.j(new k(this), true);
        } else if (r11.b.FOREGROUND == bVar) {
            f0Var.j(new l(this), true);
        }
    }
}
