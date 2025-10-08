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
class JsApiPauseDownloadTaskForNative$PauseDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiPauseDownloadTaskForNative$PauseDownloadTask> CREATOR = new i1();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74431f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74432g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74433h;

    /* renamed from: i, reason: collision with root package name */
    public long f74434i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74435m;

    /* renamed from: n, reason: collision with root package name */
    public String f74436n;

    public JsApiPauseDownloadTaskForNative$PauseDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74431f = j0Var;
        this.f74432g = t8Var;
        this.f74433h = i16;
        this.f74434i = jSONObject.optLong("downloadId");
        this.f74435m = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74434i = parcel.readLong();
        this.f74435m = parcel.readInt() == 1;
        this.f74436n = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74435m;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74431f;
        int i16 = this.f74433h;
        t8 t8Var = this.f74432g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74436n) ? "fail" : String.format("fail:%s", this.f74436n)));
        } else {
            t8Var.a(i16, j0Var.o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.JsApiPauseDownloadTaskForNative", "doPauseDownloadTask, downloadId = %d", Long.valueOf(this.f74434i));
        if (this.f74434i <= 0) {
            this.f74436n = "downloadId invalid";
        } else {
            hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
            long j16 = this.f74434i;
            ((gx.p1) q1Var).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC == null) {
                this.f74436n = "downloadId invalid";
            } else {
                if (aVarC.field_downloadInWifi) {
                    aVarC.field_downloadInWifi = false;
                    ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
                }
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                this.f74435m = !com.tencent.mm.plugin.downloader.model.r0.i().o(this.f74434i);
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74434i);
        parcel.writeInt(this.f74435m ? 1 : 0);
        parcel.writeString(this.f74436n);
    }

    public JsApiPauseDownloadTaskForNative$PauseDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
