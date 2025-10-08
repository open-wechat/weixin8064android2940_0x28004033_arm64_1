package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes8.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f74842d;

    /* renamed from: e */
    public final /* synthetic */ String f74843e;

    /* renamed from: f */
    public final /* synthetic */ String f74844f;

    /* renamed from: g */
    public final /* synthetic */ String f74845g;

    /* renamed from: h */
    public final /* synthetic */ String f74846h;

    /* renamed from: i */
    public final /* synthetic */ String f74847i;

    /* renamed from: m */
    public final /* synthetic */ String f74848m;

    /* renamed from: n */
    public final /* synthetic */ JsApiOperateMusicPlayer$OperateMusicPlayer f74849n;

    public y0(JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f74849n = jsApiOperateMusicPlayer$OperateMusicPlayer;
        this.f74842d = str;
        this.f74843e = str2;
        this.f74844f = str3;
        this.f74845g = str4;
        this.f74846h = str5;
        this.f74847i = str6;
        this.f74848m = str7;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("");
        StringBuilder sb7 = new StringBuilder();
        JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer = this.f74849n;
        sb7.append(jsApiOperateMusicPlayer$OperateMusicPlayer.f74583o);
        String str = this.f74842d;
        sb7.append(str);
        String str2 = this.f74843e;
        sb7.append(str2);
        sb6.append(sb7.toString().hashCode());
        String string = sb6.toString();
        vj0.b.D();
        String str3 = py2.a.a() + str2.hashCode();
        iv0.r rVar = new iv0.r();
        rVar.f272607d = 7;
        rVar.f272613m = str2;
        rVar.f272624x = str2;
        rVar.f272610g = this.f74844f;
        rVar.f272611h = this.f74845g;
        rVar.f272616p = this.f74846h;
        rVar.f272615o = this.f74847i;
        rVar.f272614n = str;
        rVar.f272620t = "";
        rVar.f272618r = str3;
        rVar.f272608e = string;
        rVar.f272609f = 0.0f;
        rVar.f272612i = this.f74848m;
        rVar.f272617q = null;
        rVar.f272623w = string;
        rVar.B = true;
        iv0.m.i(rVar);
        com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
        hVar.a(jsApiOperateMusicPlayer$OperateMusicPlayer.f74588t, jsApiOperateMusicPlayer$OperateMusicPlayer.f74583o);
        hVar.f80825a = jsApiOperateMusicPlayer$OperateMusicPlayer.f74583o;
        hVar.f80826b = rVar.f272608e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "startPlayMusic", null);
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74586r = -1;
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74587s = "";
        jsApiOperateMusicPlayer$OperateMusicPlayer.f74584p = false;
        jsApiOperateMusicPlayer$OperateMusicPlayer.c();
    }
}
