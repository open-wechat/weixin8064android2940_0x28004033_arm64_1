package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiOperateMusicPlayer$OperateMusicPlayer f74711d;

    public c1(JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer) {
        this.f74711d = jsApiOperateMusicPlayer$OperateMusicPlayer;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "stop ok", null);
        JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer = this.f74711d;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74586r = -1;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74584p = false;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74587s = "";
        jsApiOperateMusicPlayer$OperateMusicPlayer.c();
    }
}
