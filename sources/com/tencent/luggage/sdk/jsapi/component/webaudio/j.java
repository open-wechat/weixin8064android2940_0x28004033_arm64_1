package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.autogen.events.WxAudioStateEvent;
import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f29097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxAudioNative.NativeCallBackInterface f29098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxAudioNativeInstallHelper f29099f;

    public j(WxAudioNativeInstallHelper wxAudioNativeInstallHelper, t tVar, WxAudioNative.NativeCallBackInterface nativeCallBackInterface) {
        this.f29099f = wxAudioNativeInstallHelper;
        this.f29097d = tVar;
        this.f29098e = nativeCallBackInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Luggage.WxAudioNativeInstallHelper", "createWxAudioBinding InitCallBack ", null);
        WxAudioNativeInstallHelper wxAudioNativeInstallHelper = this.f29099f;
        if (wxAudioNativeInstallHelper.wxAudioNative != null) {
            m2.j("Luggage.WxAudioNativeInstallHelper", "createWxAudioBinding  udpNative != null", null);
            return;
        }
        l0 l0Var = (l0) this.f29097d.r0(l0.class);
        if (l0Var == null) {
            m2.e("Luggage.WxAudioNativeInstallHelper", "createWxAudioBinding v8Addon is null", null);
            return;
        }
        if (wxAudioNativeInstallHelper.xLibUVSwitch) {
            wxAudioNativeInstallHelper.wxAudioNative = new WxAudioNative(l0Var.Q(), l0Var.L(), l0Var.B());
        } else {
            wxAudioNativeInstallHelper.wxAudioNative = new WxAudioNative(l0Var.Q(), l0Var.L(), 0L);
        }
        m2.j("Luggage.WxAudioNativeInstallHelper", "createWxAudioBinding InitCallBack ret:%d", Integer.valueOf(wxAudioNativeInstallHelper.wxAudioNative.InitCallBack(this.f29098e)));
        WxAudioStateEvent wxAudioStateEvent = new WxAudioStateEvent();
        wxAudioStateEvent.f52339g.getClass();
        wxAudioStateEvent.e();
    }
}
