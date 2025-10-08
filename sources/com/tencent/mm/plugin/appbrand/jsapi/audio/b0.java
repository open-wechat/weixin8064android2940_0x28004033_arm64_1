package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b0 extends a {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74690d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74691e;

    /* renamed from: f, reason: collision with root package name */
    public final int f74692f;

    /* renamed from: i, reason: collision with root package name */
    public int f74695i;

    /* renamed from: m, reason: collision with root package name */
    public int f74696m;

    /* renamed from: n, reason: collision with root package name */
    public int f74697n;

    /* renamed from: o, reason: collision with root package name */
    public String f74698o;

    /* renamed from: p, reason: collision with root package name */
    public int f74699p;

    /* renamed from: q, reason: collision with root package name */
    public double f74700q;

    /* renamed from: t, reason: collision with root package name */
    public String f74703t;

    /* renamed from: g, reason: collision with root package name */
    public String f74693g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f74694h = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f74701r = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f74702s = false;

    public b0(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74690d = j0Var;
        this.f74691e = lVar;
        this.f74692f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.u
    public void a() {
        int i16;
        yt0.d dVarD = yt0.c.d(this.f74693g);
        if (dVarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiGetAudioState", "audioState is null, audioId:%s", this.f74693g);
            this.f74702s = true;
            this.f74703t = "return parameter is invalid";
            b();
            return;
        }
        int i17 = dVarD.f439339a;
        if (i17 < 0 || (i16 = dVarD.f439340b) < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiGetAudioState", "return parameter is invalid, duration:%d, currentTime:%d", Integer.valueOf(i17), Integer.valueOf(dVarD.f439340b));
            this.f74702s = true;
            this.f74703t = "return parameter is invalid";
            b();
            return;
        }
        this.f74694h = i17;
        this.f74695i = i16;
        this.f74696m = dVarD.f439341c ? 1 : 0;
        this.f74698o = dVarD.f439344f;
        this.f74697n = dVarD.f439343e;
        this.f74699p = dVarD.f439345g;
        this.f74701r = dVarD.f439346h;
        yt0.b bVarC = yt0.c.c(this.f74693g);
        if (bVarC != null) {
            this.f74700q = bVarC.f439325m;
        }
        b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.a
    public void b() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74691e;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiGetAudioState", "service is null", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("duration", Integer.valueOf(this.f74694h));
        map.put("currentTime", Integer.valueOf(this.f74695i));
        map.put("paused", Boolean.valueOf(this.f74696m == 1));
        map.put("buffered", Integer.valueOf(this.f74697n));
        map.put("src", this.f74698o);
        map.put("startTime", Integer.valueOf(this.f74699p));
        map.put("playbackRate", Double.valueOf(this.f74700q));
        map.put("referrerPolicy", this.f74701r);
        String str = TextUtils.isEmpty(this.f74703t) ? "" : this.f74703t;
        boolean z16 = this.f74702s;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74690d;
        int i16 = this.f74692f;
        if (!z16) {
            lVar.a(i16, j0Var.r("ok", map));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiGetAudioState", "getAudioState fail, err:%s", str);
        lVar.a(i16, j0Var.o("fail:" + str));
    }
}
