package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gx.v1;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiPauseDownloadTask$PauseDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiPauseDownloadTask$PauseDownloadTask> CREATOR = new g1();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74425f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74426g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74427h;

    /* renamed from: i, reason: collision with root package name */
    public long f74428i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74429m;

    /* renamed from: n, reason: collision with root package name */
    public String f74430n;

    public JsApiPauseDownloadTask$PauseDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74425f = j0Var;
        this.f74426g = t8Var;
        this.f74427h = i16;
        this.f74428i = jSONObject.optLong("downloadId");
        this.f74429m = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74428i = parcel.readLong();
        this.f74429m = parcel.readInt() == 1;
        this.f74430n = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74429m;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74425f;
        int i16 = this.f74427h;
        t8 t8Var = this.f74426g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74430n) ? "fail" : String.format("fail:%s", this.f74430n)));
        } else {
            t8Var.a(i16, j0Var.o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.JsApiPauseDownloadTask", "doPauseDownloadTask, downloadId = %d", Long.valueOf(this.f74428i));
        if (this.f74428i <= 0) {
            this.f74430n = "downloadId invalid";
        } else {
            hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
            long j16 = this.f74428i;
            ((gx.p1) q1Var).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC == null) {
                this.f74430n = "downloadId invalid";
            } else {
                if (aVarC.field_downloadInWifi) {
                    aVarC.field_downloadInWifi = false;
                    ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
                }
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                this.f74429m = !com.tencent.mm.plugin.downloader.model.r0.i().o(this.f74428i);
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74428i);
        parcel.writeInt(this.f74429m ? 1 : 0);
        parcel.writeString(this.f74430n);
    }

    public JsApiPauseDownloadTask$PauseDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
