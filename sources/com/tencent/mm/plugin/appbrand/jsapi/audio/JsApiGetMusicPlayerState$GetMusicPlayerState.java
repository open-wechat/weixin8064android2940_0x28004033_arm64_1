package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
class JsApiGetMusicPlayerState$GetMusicPlayerState extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetMusicPlayerState$GetMusicPlayerState> CREATOR = new f0();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74542f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74543g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74544h;

    /* renamed from: i, reason: collision with root package name */
    public String f74545i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74546m = false;

    /* renamed from: n, reason: collision with root package name */
    public int f74547n;

    /* renamed from: o, reason: collision with root package name */
    public int f74548o;

    /* renamed from: p, reason: collision with root package name */
    public int f74549p;

    /* renamed from: q, reason: collision with root package name */
    public int f74550q;

    /* renamed from: r, reason: collision with root package name */
    public String f74551r;

    /* renamed from: s, reason: collision with root package name */
    public String f74552s;

    public JsApiGetMusicPlayerState$GetMusicPlayerState(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74542f = j0Var;
        this.f74543g = lVar;
        this.f74544h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74545i = parcel.readString();
        this.f74546m = parcel.readByte() != 0;
        this.f74547n = parcel.readInt();
        this.f74548o = parcel.readInt();
        this.f74549p = parcel.readInt();
        this.f74550q = parcel.readInt();
        this.f74551r = parcel.readString();
        this.f74552s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        String string;
        String str;
        HashMap map = new HashMap();
        map.put("duration", Integer.valueOf(this.f74547n));
        map.put("currentPosition", Integer.valueOf(this.f74548o));
        map.put("status", Integer.valueOf(this.f74549p));
        map.put("downloadPercent", Integer.valueOf(this.f74550q));
        map.put("dataUrl", this.f74551r);
        if (this.f74546m) {
            StringBuilder sb6 = new StringBuilder("fail");
            if (TextUtils.isEmpty(this.f74552s)) {
                str = "";
            } else {
                str = ":" + this.f74552s;
            }
            sb6.append(str);
            string = sb6.toString();
        } else {
            string = "ok";
        }
        this.f74543g.a(this.f74544h, this.f74542f.r(string, map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        int i16;
        int i17;
        String str = com.tencent.mm.plugin.appbrand.media.music.f.f80824a.f80825a;
        if (!x8.K0(str) && !str.equals(this.f74545i)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetMusicPlayerState", "appid not match cannot operate", null);
            this.f74546m = true;
            this.f74552s = "appid not match cannot operate";
            c();
            return;
        }
        iv0.r rVarB = iv0.m.b();
        if (rVarB != null) {
            iv0.o oVarA = iv0.m.a();
            if (oVarA != null) {
                i16 = oVarA.f272599a;
                i17 = oVarA.f272600b;
                this.f74549p = oVarA.f272601c;
                this.f74550q = oVarA.f272602d;
            } else {
                i16 = -1;
                i17 = -1;
            }
            this.f74547n = i16 / 1000;
            this.f74548o = i17 / 1000;
            this.f74551r = rVarB.f272614n;
            this.f74552s = "";
            this.f74546m = false;
        } else {
            this.f74549p = 2;
            this.f74552s = "";
            this.f74546m = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetMusicPlayerState", "duration %d , position %d ,status %s , downloadpercent %d , dataurl %s", Integer.valueOf(this.f74547n), Integer.valueOf(this.f74548o), Integer.valueOf(this.f74549p), Integer.valueOf(this.f74550q), this.f74551r);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74545i);
        parcel.writeByte(this.f74546m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f74547n);
        parcel.writeInt(this.f74548o);
        parcel.writeInt(this.f74549p);
        parcel.writeInt(this.f74550q);
        parcel.writeString(this.f74551r);
        parcel.writeString(this.f74552s);
    }

    public JsApiGetMusicPlayerState$GetMusicPlayerState(Parcel parcel) {
        q(parcel);
    }
}
