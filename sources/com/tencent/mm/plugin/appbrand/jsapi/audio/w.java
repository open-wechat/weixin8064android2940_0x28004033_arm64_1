package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class w extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f74832d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f74833e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f74834f = 0;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.u
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "runTask flag:%d", Integer.valueOf(this.f74834f));
        int i16 = this.f74834f;
        if (i16 == 0) {
            String strA = yt0.c.a(this.f74832d, this.f74833e);
            this.f74833e = strA;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "player audioId:%s", strA);
            TextUtils.isEmpty(this.f74833e);
        } else if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "pauseAllAudioPlayer", null);
            String str = this.f74832d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPlayerHelper", "pauseAllAudioPlayer appId:%s", str);
            dl.f0 f0Var = new dl.f0();
            dl.d0 d0Var = f0Var.f212764a;
            d0Var.f212527a = 12;
            d0Var.f212529c = str;
            v93.c.a(f0Var);
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "stopAllAudioPlayer", null);
            String str2 = this.f74832d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPlayerHelper", "destroyAllAudioPlayer appId:%s", str2);
            dl.f0 f0Var2 = new dl.f0();
            dl.d0 d0Var2 = f0Var2.f212764a;
            d0Var2.f212527a = 9;
            d0Var2.f212529c = str2;
            v93.c.a(f0Var2);
            x91.a.c(this.f74832d);
        }
        super.b();
        int i17 = this.f74834f;
        if (i17 != 0) {
            if (i17 == 1) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiCreateAudioInstance", "destroy audio instance end", null);
        } else if (TextUtils.isEmpty(this.f74833e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiCreateAudioInstance", "create player failed", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "create player ok", null);
        }
    }
}
