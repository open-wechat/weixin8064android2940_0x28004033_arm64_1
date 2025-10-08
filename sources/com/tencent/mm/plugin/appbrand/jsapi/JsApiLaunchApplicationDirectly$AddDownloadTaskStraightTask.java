package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiLaunchApplicationDirectly$AddDownloadTaskStraightTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiLaunchApplicationDirectly$AddDownloadTaskStraightTask> CREATOR = new p7();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74122f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.t8 f74123g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74124h;

    /* renamed from: i, reason: collision with root package name */
    public String f74125i;

    /* renamed from: m, reason: collision with root package name */
    public String f74126m;

    /* renamed from: n, reason: collision with root package name */
    public String f74127n;

    /* renamed from: o, reason: collision with root package name */
    public String f74128o;

    /* renamed from: p, reason: collision with root package name */
    public long f74129p;

    /* renamed from: q, reason: collision with root package name */
    public String f74130q;

    /* renamed from: r, reason: collision with root package name */
    public String f74131r;

    /* renamed from: s, reason: collision with root package name */
    public String f74132s;

    /* renamed from: t, reason: collision with root package name */
    public String f74133t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f74134u;

    /* renamed from: v, reason: collision with root package name */
    public String f74135v;

    /* renamed from: w, reason: collision with root package name */
    public long f74136w;

    public JsApiLaunchApplicationDirectly$AddDownloadTaskStraightTask(j0 j0Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74122f = j0Var;
        this.f74123g = t8Var;
        this.f74124h = i16;
        this.f74125i = jSONObject.optString("taskName");
        this.f74126m = jSONObject.optString("taskUrl");
        this.f74127n = jSONObject.optString("fileMd5");
        this.f74128o = jSONObject.optString("alternativeUrl");
        this.f74129p = jSONObject.optInt("taskSize", 0);
        this.f74130q = jSONObject.optString("extInfo");
        this.f74131r = jSONObject.optString("fileType");
        this.f74132s = jSONObject.optString("appId");
        this.f74133t = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f74134u = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74125i = parcel.readString();
        this.f74126m = parcel.readString();
        this.f74127n = parcel.readString();
        this.f74128o = parcel.readString();
        this.f74129p = parcel.readLong();
        this.f74130q = parcel.readString();
        this.f74131r = parcel.readString();
        this.f74132s = parcel.readString();
        this.f74133t = parcel.readString();
        this.f74134u = parcel.readInt() == 1;
        this.f74135v = parcel.readString();
        this.f74136w = parcel.readLong();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74134u;
        j0 j0Var = this.f74122f;
        int i16 = this.f74124h;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f74123g;
        if (z16) {
            t8Var.a(i16, j0Var.o(com.tencent.mm.sdk.platformtools.x8.K0(this.f74135v) ? "fail" : String.format("fail:%s", this.f74135v)));
            return;
        }
        HashMap map = new HashMap();
        map.put("downloadId", Long.valueOf(this.f74136w));
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            long j16 = this.f74129p;
            if (j16 > 0 && !eo.i.c(j16)) {
                this.f74135v = "fail_sdcard_has_not_enough_space";
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f74126m)) {
                this.f74135v = "fail_invalid_url";
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "runInMainProcess taskUrl:%s md5:%s", this.f74126m, this.f74127n);
                com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
                t0Var.f91787a = this.f74126m;
                t0Var.f91788b = this.f74128o;
                t0Var.f91789c = this.f74129p;
                t0Var.f91790d = this.f74125i;
                t0Var.f91791e = this.f74127n;
                t0Var.f91793g = this.f74132s;
                t0Var.f91794h = this.f74133t;
                t0Var.f91795i = true;
                t0Var.f91792f = com.tencent.mm.sdk.platformtools.x8.O(this.f74131r, 1);
                t0Var.f91798l = TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE;
                t0Var.f91803q = this.f74130q;
                ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                long jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "doAddDownloadTaskStraight, downloadId = " + jB, null);
                if (jB <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplicationDirectly", "doAddDownloadTaskStraight fail, downloadId = " + jB, null);
                    this.f74135v = "";
                } else {
                    this.f74134u = false;
                    this.f74136w = jB;
                }
            }
        } else {
            this.f74135v = "fail_sdcard_not_ready";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74125i);
        parcel.writeString(this.f74126m);
        parcel.writeString(this.f74127n);
        parcel.writeString(this.f74128o);
        parcel.writeLong(this.f74129p);
        parcel.writeString(this.f74130q);
        parcel.writeString(this.f74131r);
        parcel.writeString(this.f74132s);
        parcel.writeString(this.f74133t);
        parcel.writeInt(this.f74134u ? 1 : 0);
        parcel.writeString(this.f74135v);
        parcel.writeLong(this.f74136w);
    }

    public JsApiLaunchApplicationDirectly$AddDownloadTaskStraightTask(Parcel parcel) {
        q(parcel);
    }
}
