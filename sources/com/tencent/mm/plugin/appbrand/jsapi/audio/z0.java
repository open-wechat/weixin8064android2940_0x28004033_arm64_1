package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiOperateMusicPlayer$OperateMusicPlayer f74862d;

    public z0(JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer) {
        this.f74862d = jsApiOperateMusicPlayer$OperateMusicPlayer;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "resume ok", null);
        JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer = this.f74862d;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74586r = -1;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74587s = "";
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74584p = false;
        jsApiOperateMusicPlayer$OperateMusicPlayer.c();
    }
}
