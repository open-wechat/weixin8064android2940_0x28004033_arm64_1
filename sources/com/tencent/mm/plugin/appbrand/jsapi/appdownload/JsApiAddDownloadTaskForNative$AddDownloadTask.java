package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gx.c2;
import gx.v1;
import hx.a2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiAddDownloadTaskForNative$AddDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAddDownloadTaskForNative$AddDownloadTask> CREATOR = new s();
    public String A;
    public long B;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74344f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74345g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74346h;

    /* renamed from: i, reason: collision with root package name */
    public JSONObject f74347i;

    /* renamed from: m, reason: collision with root package name */
    public String f74348m;

    /* renamed from: n, reason: collision with root package name */
    public String f74349n;

    /* renamed from: o, reason: collision with root package name */
    public String f74350o;

    /* renamed from: p, reason: collision with root package name */
    public long f74351p;

    /* renamed from: q, reason: collision with root package name */
    public String f74352q;

    /* renamed from: r, reason: collision with root package name */
    public String f74353r;

    /* renamed from: s, reason: collision with root package name */
    public String f74354s;

    /* renamed from: t, reason: collision with root package name */
    public String f74355t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f74356u;

    /* renamed from: v, reason: collision with root package name */
    public int f74357v;

    /* renamed from: w, reason: collision with root package name */
    public int f74358w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f74359x;

    /* renamed from: y, reason: collision with root package name */
    public String f74360y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f74361z;

    public JsApiAddDownloadTaskForNative$AddDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74344f = j0Var;
        this.f74345g = t8Var;
        this.f74346h = i16;
        this.f74347i = jSONObject;
        this.f74348m = jSONObject.optString("taskName");
        this.f74349n = jSONObject.optString("taskUrl");
        this.f74350o = jSONObject.optString("fileMd5");
        this.f74351p = jSONObject.optInt("taskSize", 0);
        this.f74352q = jSONObject.optString("extInfo");
        this.f74353r = jSONObject.optString("fileType");
        this.f74354s = jSONObject.optString("appId");
        this.f74355t = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f74356u = jSONObject.optBoolean("downloadInWifi", false);
        this.f74357v = jSONObject.optInt("downloaderType", 0);
        this.f74359x = jSONObject.optBoolean("useDownloaderWidget", false);
        this.f74358w = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE);
        this.f74360y = jSONObject.optString("alterUrl");
        this.f74361z = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74348m = parcel.readString();
        this.f74349n = parcel.readString();
        this.f74350o = parcel.readString();
        this.f74351p = parcel.readLong();
        this.f74352q = parcel.readString();
        this.f74353r = parcel.readString();
        this.f74354s = parcel.readString();
        this.f74355t = parcel.readString();
        this.f74356u = parcel.readInt() == 1;
        this.f74357v = parcel.readInt();
        this.f74361z = parcel.readInt() == 1;
        this.A = parcel.readString();
        this.B = parcel.readLong();
        this.f74358w = parcel.readInt();
        this.f74359x = parcel.readInt() == 1;
        try {
            this.f74347i = new JSONObject(parcel.readString());
        } catch (Exception e16) {
            e16.getMessage();
        }
        this.f74360y = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f74361z;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74344f;
        int i16 = this.f74346h;
        t8 t8Var = this.f74345g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.A) ? "fail" : String.format("fail:%s", this.A)));
            return;
        }
        HashMap map = new HashMap();
        map.put("downloadId", Long.valueOf(this.B));
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        long jB;
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            long j16 = this.f74351p;
            if (j16 > 0 && !eo.i.c(j16)) {
                this.A = "fail_sdcard_has_not_enough_space";
            } else if (x8.K0(this.f74349n)) {
                this.A = "fail_invalid_url";
            } else if (this.f74359x) {
                Context context = a3.f181960a;
                com.tencent.mm.plugin.downloader_app.model.a aVarA = com.tencent.mm.plugin.downloader_app.model.a.a(this.f74347i);
                a2 a2Var = (a2) bv4.n0.c(a2.class);
                r rVar = new r(this);
                ((c2) a2Var).getClass();
                com.tencent.mm.plugin.downloader.model.j1.c(context, aVarA, false, rVar);
            } else {
                m2.j("MicroMsg.JsApiAddDownloadTaskForNative", "runInMainProcess taskUrl:%s md5:%s", this.f74349n, this.f74350o);
                com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
                t0Var.f91787a = this.f74349n;
                t0Var.f91789c = this.f74351p;
                t0Var.f91790d = this.f74348m;
                t0Var.f91791e = this.f74350o;
                t0Var.f91793g = this.f74354s;
                t0Var.f91794h = this.f74355t;
                t0Var.f91795i = true;
                t0Var.f91792f = x8.O(this.f74353r, 1);
                t0Var.f91798l = this.f74358w;
                t0Var.f91803q = this.f74352q;
                t0Var.f91801o = true;
                t0Var.f91788b = this.f74360y;
                if (this.f74357v == 1) {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
                } else {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
                }
                m2.j("MicroMsg.JsApiAddDownloadTaskForNative", "doAddDownloadTaskStraight, downloadId = " + jB, null);
                if (jB <= 0) {
                    m2.e("MicroMsg.JsApiAddDownloadTaskForNative", "doAddDownloadTaskStraight fail, downloadId = " + jB, null);
                    this.A = "";
                } else {
                    this.f74361z = false;
                    this.B = jB;
                }
            }
        } else {
            this.A = "fail_sdcard_not_ready";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74348m);
        parcel.writeString(this.f74349n);
        parcel.writeString(this.f74350o);
        parcel.writeLong(this.f74351p);
        parcel.writeString(this.f74352q);
        parcel.writeString(this.f74353r);
        parcel.writeString(this.f74354s);
        parcel.writeString(this.f74355t);
        parcel.writeInt(this.f74356u ? 1 : 0);
        parcel.writeInt(this.f74357v);
        parcel.writeInt(this.f74361z ? 1 : 0);
        parcel.writeString(this.A);
        parcel.writeLong(this.B);
        parcel.writeInt(this.f74358w);
        parcel.writeInt(this.f74359x ? 1 : 0);
        JSONObject jSONObject = this.f74347i;
        parcel.writeString(jSONObject != null ? jSONObject.toString() : "");
        parcel.writeString(this.f74360y);
    }

    public JsApiAddDownloadTaskForNative$AddDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
