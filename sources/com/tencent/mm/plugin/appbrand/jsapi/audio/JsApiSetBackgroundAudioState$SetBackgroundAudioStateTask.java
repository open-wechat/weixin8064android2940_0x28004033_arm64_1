package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask> CREATOR = new a();

    /* renamed from: f */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74614f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74615g;

    /* renamed from: h */
    public int f74616h;

    /* renamed from: i */
    public String f74617i;

    /* renamed from: m */
    public String f74618m;

    /* renamed from: n */
    public String f74619n;

    /* renamed from: o */
    public boolean f74620o = false;

    /* renamed from: p */
    public String f74621p = "";

    /* renamed from: q */
    public String f74622q = null;

    /* renamed from: r */
    public String f74623r = null;

    public class a implements Parcelable.Creator<JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask createFromParcel(Parcel parcel) {
            return new JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask[] newArray(int i16) {
            return new JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask[i16];
        }
    }

    public JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74614f = fVar;
        this.f74615g = lVar;
        this.f74616h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74617i = parcel.readString();
        this.f74619n = parcel.readString();
        this.f74620o = parcel.readInt() == 1;
        this.f74621p = parcel.readString();
        this.f74618m = parcel.readString();
        this.f74622q = parcel.readString();
        this.f74623r = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74615g;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "service is null, don't callback", null);
            return;
        }
        boolean z16 = this.f74620o;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74614f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "setBackgroundAudioState fail:%s", this.f74621p);
            lVar.a(this.f74616h, j0Var.o("fail:" + this.f74621p));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "setBackgroundAudioState ok", null);
            lVar.a(this.f74616h, j0Var.o("ok"));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "runInMainProcess", null);
        try {
            JSONObject jSONObject = new JSONObject(this.f74619n);
            String strOptString = jSONObject.optString("src");
            String strOptString2 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String strOptString3 = jSONObject.optString("epname");
            String strOptString4 = jSONObject.optString("singer");
            String strOptString5 = jSONObject.optString("coverImgUrl");
            String strOptString6 = jSONObject.optString("webUrl");
            String strOptString7 = jSONObject.optString("protocol");
            double dOptDouble = jSONObject.optDouble("startTime", 0.0d);
            String strOptString8 = jSONObject.optString("songLyric");
            double dOptDouble2 = jSONObject.optDouble("playbackRate", 1.0d);
            double dOptDouble3 = jSONObject.optDouble("volume", 1.0d);
            String strOptString9 = jSONObject.optString("operationType");
            if (!TextUtils.isEmpty(strOptString9)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "come from onStickyBannerChanged pause or lifeCycleListener onDestroy", null);
                String str = com.tencent.mm.plugin.appbrand.media.music.f.f80824a.f80825a;
                if (!x8.K0(str) && !str.equals(this.f74617i)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "appid not match cannot operate, preAppId:%s, appId:%s", str, this.f74617i);
                    return;
                }
                this.f74620o = false;
                if (strOptString9.equalsIgnoreCase("pause")) {
                    if (iv0.n.b()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "pause music ok", null);
                        return;
                    } else {
                        this.f74620o = true;
                        this.f74621p = "pause music fail";
                    }
                } else if (strOptString9.equalsIgnoreCase("stop")) {
                    if (iv0.n.d()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "stop music ok", null);
                        return;
                    } else {
                        this.f74620o = true;
                        this.f74621p = "stop music fail";
                    }
                }
                c();
                return;
            }
            if (TextUtils.isEmpty(strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "src is null", null);
                this.f74620o = true;
                this.f74621p = "src is null";
                c();
                return;
            }
            if (strOptString8 != null && strOptString8.length() > 32768) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "songLyric is large than 32KB", null);
                this.f74620o = true;
                this.f74621p = "songLyric is large than 32KB";
                c();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "src;%s, title:%s, epname:%s, singer:%s, coverImgUrl:%s, protocol:%s, webUrl:%s, startTime:%f, localPath:%s, playbackRate:%f", strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString7, strOptString6, Double.valueOf(dOptDouble), this.f74618m, Double.valueOf(dOptDouble2));
            double d16 = (dOptDouble2 < 0.5d || dOptDouble2 > 2.0d) ? 1.0d : dOptDouble2;
            String str2 = strOptString5 == null ? "" : strOptString5;
            if (TextUtils.isEmpty(strOptString8)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "songLyric is empty", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "songLyric:%s", strOptString8);
            }
            StringBuilder sb6 = new StringBuilder("");
            sb6.append((this.f74617i + strOptString + str2).hashCode());
            iv0.r rVarA = iv0.s.a(y(), str2, strOptString2, strOptString4, strOptString6, strOptString, strOptString, sb6.toString(), vj0.b.D(), x(str2), strOptString3, this.f74617i);
            rVarA.D = (int) (1000.0d * dOptDouble);
            rVarA.F = strOptString7;
            rVarA.f272617q = strOptString8;
            rVarA.K = d16;
            if (this.f74618m.startsWith("file://")) {
                rVarA.f272619s = this.f74618m;
            }
            rVarA.R = this.f74622q;
            rVarA.S = this.f74623r;
            rVarA.L = (float) dOptDouble3;
            com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
            hVar.f80826b = rVarA.f272608e;
            hVar.f80827c = rVarA;
            hVar.f80828d = null;
            if (rVarA.b(iv0.m.b()) && iv0.m.c()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "The same music is playing", null);
                iv0.m.k(rVarA);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "play the music", null);
                iv0.m.i(rVarA);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "runInMainProcess startPlayMusic", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "setBackgroundAudioState ok", null);
            this.f74620o = false;
            c();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "new json exists exception, data is invalid", null);
            this.f74620o = true;
            this.f74621p = "parser data fail, data is invalid";
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiSetBackgroundAudioState", "exception:%s" + e16.getMessage(), null);
            c();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74617i);
        parcel.writeString(this.f74619n);
        parcel.writeInt(this.f74620o ? 1 : 0);
        parcel.writeString(this.f74621p);
        parcel.writeString(this.f74618m);
        parcel.writeString(this.f74622q);
        parcel.writeString(this.f74623r);
    }

    public String x(String str) {
        return vj0.b.D() + "/image/" + str.hashCode();
    }

    public int y() {
        return 11;
    }

    public JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask(Parcel parcel) {
        q(parcel);
    }
}
