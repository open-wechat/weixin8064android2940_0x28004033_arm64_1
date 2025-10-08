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
class JsApiAddDownloadTask$AddDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAddDownloadTask$AddDownloadTask> CREATOR = new p();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74327f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74328g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74329h;

    /* renamed from: i, reason: collision with root package name */
    public String f74330i;

    /* renamed from: m, reason: collision with root package name */
    public String f74331m;

    /* renamed from: n, reason: collision with root package name */
    public String f74332n;

    /* renamed from: o, reason: collision with root package name */
    public long f74333o;

    /* renamed from: p, reason: collision with root package name */
    public String f74334p;

    /* renamed from: q, reason: collision with root package name */
    public String f74335q;

    /* renamed from: r, reason: collision with root package name */
    public String f74336r;

    /* renamed from: s, reason: collision with root package name */
    public String f74337s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f74338t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f74339u;

    /* renamed from: v, reason: collision with root package name */
    public int f74340v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f74341w;

    /* renamed from: x, reason: collision with root package name */
    public String f74342x;

    /* renamed from: y, reason: collision with root package name */
    public long f74343y;

    public JsApiAddDownloadTask$AddDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74327f = j0Var;
        this.f74328g = t8Var;
        this.f74329h = i16;
        this.f74330i = jSONObject.optString("taskName");
        this.f74331m = jSONObject.optString("taskUrl");
        this.f74332n = jSONObject.optString("fileMd5");
        this.f74333o = jSONObject.optInt("taskSize", 0);
        this.f74334p = jSONObject.optString("extInfo");
        this.f74335q = jSONObject.optString("fileType");
        this.f74336r = jSONObject.optString("appId");
        this.f74337s = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f74338t = jSONObject.optBoolean("downloadInWifi", false);
        this.f74339u = jSONObject.optBoolean("showNotification", false);
        this.f74340v = jSONObject.optInt("downloaderType", 0);
        this.f74341w = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74330i = parcel.readString();
        this.f74331m = parcel.readString();
        this.f74332n = parcel.readString();
        this.f74333o = parcel.readLong();
        this.f74334p = parcel.readString();
        this.f74335q = parcel.readString();
        this.f74336r = parcel.readString();
        this.f74337s = parcel.readString();
        this.f74338t = parcel.readByte() == 1;
        this.f74339u = parcel.readByte() == 1;
        this.f74340v = parcel.readInt();
        this.f74341w = parcel.readInt() == 1;
        this.f74342x = parcel.readString();
        this.f74343y = parcel.readLong();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f74341w;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74327f;
        int i16 = this.f74329h;
        t8 t8Var = this.f74328g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74342x) ? "fail" : String.format("fail:%s", this.f74342x)));
            return;
        }
        HashMap map = new HashMap();
        map.put("downloadId", Long.valueOf(this.f74343y));
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        long jB;
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            long j16 = this.f74333o;
            if (j16 > 0 && !eo.i.c(j16)) {
                this.f74342x = "fail_sdcard_has_not_enough_space";
            } else if (x8.K0(this.f74331m)) {
                this.f74342x = "fail_invalid_url";
            } else {
                m2.j("MicroMsg.JsApiAddDownloadTask", "runInMainProcess taskUrl:%s md5:%s", this.f74331m, this.f74332n);
                com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
                t0Var.f91787a = this.f74331m;
                t0Var.f91789c = this.f74333o;
                t0Var.f91790d = this.f74330i;
                t0Var.f91791e = this.f74332n;
                t0Var.f91793g = this.f74336r;
                t0Var.f91794h = this.f74337s;
                t0Var.f91795i = true;
                t0Var.f91792f = x8.O(this.f74335q, 1);
                t0Var.f91798l = TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE;
                t0Var.f91803q = this.f74334p;
                t0Var.f91796j = this.f74339u;
                t0Var.f91800n = this.f74338t;
                t0Var.f91795i = false;
                t0Var.f91801o = true;
                if (this.f74340v == 1) {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
                } else {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
                }
                m2.j("MicroMsg.JsApiAddDownloadTask", "doAddDownloadTaskStraight, downloadId = " + jB, null);
                if (jB <= 0) {
                    m2.e("MicroMsg.JsApiAddDownloadTask", "doAddDownloadTaskStraight fail, downloadId = " + jB, null);
                    this.f74342x = "";
                } else {
                    this.f74341w = false;
                    this.f74343y = jB;
                }
            }
        } else {
            this.f74342x = "fail_sdcard_not_ready";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74330i);
        parcel.writeString(this.f74331m);
        parcel.writeString(this.f74332n);
        parcel.writeLong(this.f74333o);
        parcel.writeString(this.f74334p);
        parcel.writeString(this.f74335q);
        parcel.writeString(this.f74336r);
        parcel.writeString(this.f74337s);
        parcel.writeByte(this.f74338t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f74339u ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f74340v);
        parcel.writeInt(this.f74341w ? 1 : 0);
        parcel.writeString(this.f74342x);
        parcel.writeLong(this.f74343y);
    }

    public JsApiAddDownloadTask$AddDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
