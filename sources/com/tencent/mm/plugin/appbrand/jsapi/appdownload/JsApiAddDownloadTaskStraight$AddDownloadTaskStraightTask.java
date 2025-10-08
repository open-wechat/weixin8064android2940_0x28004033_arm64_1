package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gx.v1;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiAddDownloadTaskStraight$AddDownloadTaskStraightTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAddDownloadTaskStraight$AddDownloadTaskStraightTask> CREATOR = new u();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74362f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74363g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74364h;

    /* renamed from: i, reason: collision with root package name */
    public String f74365i;

    /* renamed from: m, reason: collision with root package name */
    public String f74366m;

    /* renamed from: n, reason: collision with root package name */
    public String f74367n;

    /* renamed from: o, reason: collision with root package name */
    public String f74368o;

    /* renamed from: p, reason: collision with root package name */
    public long f74369p;

    /* renamed from: q, reason: collision with root package name */
    public String f74370q;

    /* renamed from: r, reason: collision with root package name */
    public String f74371r;

    /* renamed from: s, reason: collision with root package name */
    public String f74372s;

    /* renamed from: t, reason: collision with root package name */
    public String f74373t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f74374u;

    /* renamed from: v, reason: collision with root package name */
    public String f74375v;

    /* renamed from: w, reason: collision with root package name */
    public long f74376w;

    public JsApiAddDownloadTaskStraight$AddDownloadTaskStraightTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74362f = j0Var;
        this.f74363g = t8Var;
        this.f74364h = i16;
        this.f74365i = jSONObject.optString("taskName");
        this.f74366m = jSONObject.optString("taskUrl");
        this.f74367n = jSONObject.optString("fileMd5");
        this.f74368o = jSONObject.optString("alternativeUrl");
        this.f74369p = jSONObject.optInt("taskSize", 0);
        this.f74370q = jSONObject.optString("extInfo");
        this.f74371r = jSONObject.optString("fileType");
        this.f74372s = t8Var.getAppId();
        this.f74373t = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f74374u = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74365i = parcel.readString();
        this.f74366m = parcel.readString();
        this.f74367n = parcel.readString();
        this.f74368o = parcel.readString();
        this.f74369p = parcel.readLong();
        this.f74370q = parcel.readString();
        this.f74371r = parcel.readString();
        this.f74372s = parcel.readString();
        this.f74373t = parcel.readString();
        this.f74374u = parcel.readInt() == 1;
        this.f74375v = parcel.readString();
        this.f74376w = parcel.readLong();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74374u;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74362f;
        int i16 = this.f74364h;
        t8 t8Var = this.f74363g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74375v) ? "fail" : String.format("fail:%s", this.f74375v)));
        } else {
            HashMap map = new HashMap();
            map.put("downloadId", Long.valueOf(this.f74376w));
            t8Var.a(i16, j0Var.r("ok", map));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            long j16 = this.f74369p;
            if (j16 > 0 && !eo.i.c(j16)) {
                this.f74375v = "fail_sdcard_has_not_enough_space";
            } else if (x8.K0(this.f74366m)) {
                this.f74375v = "fail_invalid_url";
            } else {
                m2.j("MicroMsg.JsApiAddDownloadTaskStraight", "runInMainProcess taskUrl:%s md5:%s", this.f74366m, this.f74367n);
                com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
                t0Var.f91787a = this.f74366m;
                t0Var.f91788b = this.f74368o;
                t0Var.f91789c = this.f74369p;
                t0Var.f91790d = this.f74365i;
                t0Var.f91791e = this.f74367n;
                t0Var.f91793g = this.f74372s;
                t0Var.f91794h = this.f74373t;
                t0Var.f91795i = true;
                t0Var.f91792f = x8.O(this.f74371r, 1);
                t0Var.f91798l = TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE;
                t0Var.f91803q = this.f74370q;
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                long jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
                m2.j("MicroMsg.JsApiAddDownloadTaskStraight", "doAddDownloadTaskStraight, downloadId = " + jB, null);
                if (jB <= 0) {
                    m2.e("MicroMsg.JsApiAddDownloadTaskStraight", "doAddDownloadTaskStraight fail, downloadId = " + jB, null);
                    this.f74375v = "";
                } else {
                    this.f74374u = false;
                    this.f74376w = jB;
                }
            }
        } else {
            this.f74375v = "fail_sdcard_not_ready";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74365i);
        parcel.writeString(this.f74366m);
        parcel.writeString(this.f74367n);
        parcel.writeString(this.f74368o);
        parcel.writeLong(this.f74369p);
        parcel.writeString(this.f74370q);
        parcel.writeString(this.f74371r);
        parcel.writeString(this.f74372s);
        parcel.writeString(this.f74373t);
        parcel.writeInt(this.f74374u ? 1 : 0);
        parcel.writeString(this.f74375v);
        parcel.writeLong(this.f74376w);
    }

    public JsApiAddDownloadTaskStraight$AddDownloadTaskStraightTask(Parcel parcel) {
        q(parcel);
    }
}
