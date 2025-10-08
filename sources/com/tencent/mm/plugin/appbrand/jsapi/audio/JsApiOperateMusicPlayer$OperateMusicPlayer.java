package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import dl.ik;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
class JsApiOperateMusicPlayer$OperateMusicPlayer extends MainProcessTask {
    public static final Parcelable.Creator<JsApiOperateMusicPlayer$OperateMusicPlayer> CREATOR = new d1();

    /* renamed from: f, reason: collision with root package name */
    public nt0.i2 f74577f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.v0 f74578g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74579h;

    /* renamed from: i, reason: collision with root package name */
    public final t8 f74580i;

    /* renamed from: m, reason: collision with root package name */
    public final int f74581m;

    /* renamed from: n, reason: collision with root package name */
    public String f74582n;

    /* renamed from: o, reason: collision with root package name */
    public String f74583o;

    /* renamed from: q, reason: collision with root package name */
    public String f74585q;

    /* renamed from: r, reason: collision with root package name */
    public int f74586r;

    /* renamed from: s, reason: collision with root package name */
    public String f74587s;

    /* renamed from: p, reason: collision with root package name */
    public boolean f74584p = false;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f74588t = new IListener<MusicPlayerEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiOperateMusicPlayer$OperateMusicPlayer.6
        {
            this.__eventId = -1155728636;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            MusicPlayerEvent musicPlayerEvent = (MusicPlayerEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "callback in(action : %s)", Integer.valueOf(musicPlayerEvent.f51857g.f213155a));
            ik ikVar = musicPlayerEvent.f51857g;
            iv0.r rVar = ikVar.f213156b;
            if (rVar == null) {
                return false;
            }
            String str = rVar.f272614n;
            HashMap map = new HashMap();
            map.put("dataUrl", str);
            String string = new JSONObject(map).toString();
            JsApiOperateMusicPlayer$OperateMusicPlayer jsApiOperateMusicPlayer$OperateMusicPlayer = JsApiOperateMusicPlayer$OperateMusicPlayer.this;
            jsApiOperateMusicPlayer$OperateMusicPlayer.f74585q = string;
            jsApiOperateMusicPlayer$OperateMusicPlayer.f74586r = ikVar.f213155a;
            jsApiOperateMusicPlayer$OperateMusicPlayer.c();
            return false;
        }
    };

    public JsApiOperateMusicPlayer$OperateMusicPlayer(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16) {
        this.f74579h = j0Var;
        this.f74580i = t8Var;
        this.f74581m = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74582n = parcel.readString();
        this.f74583o = parcel.readString();
        this.f74584p = parcel.readByte() != 0;
        this.f74585q = parcel.readString();
        this.f74586r = parcel.readInt();
        this.f74587s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        String string;
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "runInClientProcess(action : %s)", Integer.valueOf(this.f74586r));
        if (this.f74584p) {
            StringBuilder sb6 = new StringBuilder("fail");
            if (TextUtils.isEmpty(this.f74587s)) {
                str = "";
            } else {
                str = ":" + this.f74587s;
            }
            sb6.append(str);
            string = sb6.toString();
        } else {
            string = "ok";
        }
        String strO = this.f74579h.o(string);
        t8 t8Var = this.f74580i;
        t8Var.a(this.f74581m, strO);
        int i16 = this.f74586r;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "onMusicPlay in", null);
            x0 x0Var = new x0(null);
            x0Var.u(t8Var);
            x0Var.f76779f = this.f74585q;
            x0Var.m();
            this.f74577f.i("Music#isPlaying", Boolean.TRUE);
            com.tencent.mm.plugin.appbrand.x0.a(t8Var.getAppId(), this.f74578g);
            return;
        }
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "onMusicResume in", null);
            this.f74577f.i("Music#isPlaying", Boolean.TRUE);
            com.tencent.mm.plugin.appbrand.x0.a(t8Var.getAppId(), this.f74578g);
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "onMusicStop in", null);
            v0 v0Var = new v0(null);
            v0Var.u(t8Var);
            v0Var.f76779f = this.f74585q;
            v0Var.m();
        } else {
            if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "onMusicPause in", null);
                w0 w0Var = new w0(null);
                w0Var.u(t8Var);
                w0Var.f76779f = this.f74585q;
                w0Var.m();
                this.f74577f.i("Music#isPlaying", Boolean.FALSE);
                com.tencent.mm.plugin.appbrand.x0.e(t8Var.getAppId(), this.f74578g);
                return;
            }
            if (i16 == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "onMusicError in", null);
                t8Var.e("onMusicError", this.f74585q, 0);
                this.f74577f.i("Music#isPlaying", Boolean.FALSE);
                com.tencent.mm.plugin.appbrand.x0.e(t8Var.getAppId(), this.f74578g);
                return;
            }
            if (i16 != 7) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "onMusicEnd in", null);
        this.f74577f.i("Music#isPlaying", Boolean.FALSE);
        com.tencent.mm.plugin.appbrand.x0.e(t8Var.getAppId(), this.f74578g);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        try {
            JSONObject jSONObject = new JSONObject(this.f74582n);
            String strOptString = jSONObject.optString("operationType");
            String strOptString2 = jSONObject.optString("dataUrl");
            if (x8.K0(strOptString)) {
                this.f74586r = -1;
                this.f74584p = true;
                this.f74587s = "operationType is null or nil";
                c();
                return;
            }
            com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
            if (!hVar.b(this.f74583o, strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "appid not match cannot operate", null);
                this.f74586r = -1;
                this.f74584p = true;
                this.f74587s = "appid not match cannot operate";
                c();
                return;
            }
            if (iv0.m.d() && !iv0.m.c() && strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
                iv0.r rVarB = iv0.m.b();
                if (rVarB == null || !(x8.K0(strOptString2) || strOptString2.equals(rVarB.f272614n))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "data url has changed ,restart play", null);
                } else if (hVar.b(this.f74583o, "resume")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "same appid %s, change play to resume", this.f74583o);
                    strOptString = "resume";
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "not same not same appid ,restart play", null);
                }
            }
            if (strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
                String strOptString3 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                String strOptString4 = jSONObject.optString("singer");
                String strOptString5 = jSONObject.optString("epname");
                String strOptString6 = jSONObject.optString("coverImgUrl");
                if (x8.K0(strOptString2)) {
                    this.f74586r = -1;
                    this.f74584p = true;
                    this.f74587s = "dataUrl is null or nil";
                    c();
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "title : %s, singer : %s, epName : %s, coverImgUrl : %s, dataUrl : %s, lowbandUrl : %s, webUrl : %s", strOptString3, strOptString4, strOptString5, strOptString6, strOptString2, strOptString2, strOptString2);
                iv0.m.j();
                String str = hVar.f80825a;
                if (!x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "remove listener preAppid is %s, appid is %s", str, this.f74583o);
                    hVar.d(str);
                }
                x3.i(new y0(this, strOptString2, strOptString6, strOptString3, strOptString4, strOptString2, strOptString2, strOptString5), 500L);
                return;
            }
            if (strOptString.equalsIgnoreCase("resume")) {
                String str2 = hVar.f80825a;
                if (!x8.K0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "remove listener preAppid is %s, appid is %s", str2, this.f74583o);
                    hVar.d(str2);
                }
                hVar.a(this.f74588t, this.f74583o);
                hVar.f80825a = this.f74583o;
                iv0.r rVarB2 = iv0.m.b();
                if (rVarB2 != null) {
                    hVar.f80826b = rVarB2.f272608e;
                }
                if (iv0.n.c()) {
                    x3.i(new z0(this), 500L);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "resume fail", null);
                this.f74586r = -1;
                this.f74584p = true;
                this.f74587s = "resume play fail";
                c();
                return;
            }
            if (strOptString.equalsIgnoreCase("pause")) {
                if (iv0.n.b()) {
                    x3.i(new a1(this), 500L);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "pause fail", null);
                this.f74586r = -1;
                this.f74584p = true;
                this.f74587s = "pause play fail";
                c();
                return;
            }
            if (strOptString.equalsIgnoreCase("seek")) {
                if (iv0.m.h(x8.O(x8.f1(jSONObject.optString("position")), -1) * 1000)) {
                    x3.i(new b1(this), 500L);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "seek fail", null);
                this.f74586r = -1;
                this.f74584p = true;
                this.f74587s = "seek fail";
                c();
                return;
            }
            if (!strOptString.equalsIgnoreCase("stop")) {
                this.f74586r = -1;
                this.f74584p = true;
                c();
            } else {
                if (iv0.n.d()) {
                    x3.i(new c1(this), 500L);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateMusicPlayer", "stop fail", null);
                this.f74586r = -1;
                this.f74584p = false;
                this.f74587s = "stop play fail";
                c();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOperateMusicPlayer", e16.toString(), null);
            this.f74586r = -1;
            this.f74584p = true;
            this.f74587s = "data is null";
            c();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74582n);
        parcel.writeString(this.f74583o);
        parcel.writeByte(this.f74584p ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f74585q);
        parcel.writeInt(this.f74586r);
        parcel.writeString(this.f74587s);
    }

    public JsApiOperateMusicPlayer$OperateMusicPlayer(Parcel parcel) {
        q(parcel);
    }
}
