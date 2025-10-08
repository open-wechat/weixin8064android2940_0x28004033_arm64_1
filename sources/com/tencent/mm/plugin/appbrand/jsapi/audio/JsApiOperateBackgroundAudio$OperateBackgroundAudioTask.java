package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class JsApiOperateBackgroundAudio$OperateBackgroundAudioTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiOperateBackgroundAudio$OperateBackgroundAudioTask> CREATOR = new o0();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74570f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74571g;

    /* renamed from: h, reason: collision with root package name */
    public int f74572h;

    /* renamed from: i, reason: collision with root package name */
    public String f74573i;

    /* renamed from: m, reason: collision with root package name */
    public String f74574m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74575n = false;

    /* renamed from: o, reason: collision with root package name */
    public String f74576o = "";

    public JsApiOperateBackgroundAudio$OperateBackgroundAudioTask(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74570f = fVar;
        this.f74571g = lVar;
        this.f74572h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74573i = parcel.readString();
        this.f74574m = parcel.readString();
        this.f74575n = parcel.readInt() == 1;
        this.f74576o = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74571g;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "service is null, don't callback", null);
            return;
        }
        boolean z16 = this.f74575n;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74570f;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "operateBackgroundAudio fail:%s", this.f74576o);
            lVar.a(this.f74572h, j0Var.o("fail:" + this.f74576o));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "operateBackgroundAudio ok", null);
            lVar.a(this.f74572h, j0Var.o("ok"));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "runInMainProcess", null);
        com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
        String str = hVar.f80825a;
        if (!x8.K0(str) && !str.equals(this.f74573i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "appid not match cannot operate, preAppId:%s, appId:%s", str, this.f74573i);
            this.f74575n = true;
            this.f74576o = "appid not match cannot operate";
            c();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.f74574m);
            String strOptString = jSONObject.optString("operationType");
            double dOptDouble = jSONObject.optDouble("currentTime", -1.0d);
            if (TextUtils.isEmpty(strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "operationType is null", null);
                this.f74575n = true;
                this.f74576o = "operationType is null";
                c();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "operationType;%s, currentTime:%f", strOptString, Double.valueOf(dOptDouble));
            this.f74575n = false;
            if (strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
                iv0.r rVarB = hVar.f80827c;
                if (rVarB == null) {
                    rVarB = iv0.m.b();
                }
                if (rVarB != null) {
                    hVar.f80826b = rVarB.f272608e;
                }
                if (iv0.n.c()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "play music ok", null);
                } else if (iv0.m.c()) {
                    this.f74575n = true;
                    this.f74576o = "music is playing, don't play again";
                } else if (rVarB == null || !this.f74573i.equals(rVarB.f272620t)) {
                    this.f74575n = true;
                    this.f74576o = "play music fail";
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "startPlayMusic play music ok, appId is same!", null);
                    iv0.m.i(rVarB);
                }
            } else if (strOptString.equalsIgnoreCase("pause")) {
                if (iv0.n.b()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "pause music ok", null);
                } else {
                    this.f74575n = true;
                    this.f74576o = "pause music fail";
                }
            } else if (strOptString.equalsIgnoreCase("seek")) {
                if (dOptDouble < 0.0d) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "currentTime is invalid!", null);
                    this.f74575n = true;
                    this.f74576o = "currentTime is invalid";
                } else if (iv0.m.h((int) (dOptDouble * 1000.0d))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "seek music ok", null);
                } else {
                    this.f74575n = true;
                    this.f74576o = "seek music fail";
                }
            } else if (!strOptString.equalsIgnoreCase("stop")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "operationType is invalid", null);
                this.f74575n = true;
                this.f74576o = "operationType is invalid";
            } else if (iv0.n.d()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "stop music ok", null);
            } else {
                this.f74575n = true;
                this.f74576o = "stop music fail";
            }
            if (this.f74575n) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", this.f74576o, null);
            }
            c();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "new json exists exception, data is invalid, jsonStr:%s", this.f74574m);
            this.f74575n = true;
            this.f74576o = "parser data fail, data is invalid";
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "exception:%s" + e16.getMessage(), null);
            c();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74573i);
        parcel.writeString(this.f74574m);
        parcel.writeInt(this.f74575n ? 1 : 0);
        parcel.writeString(this.f74576o);
    }

    public JsApiOperateBackgroundAudio$OperateBackgroundAudioTask(Parcel parcel) {
        q(parcel);
    }
}
