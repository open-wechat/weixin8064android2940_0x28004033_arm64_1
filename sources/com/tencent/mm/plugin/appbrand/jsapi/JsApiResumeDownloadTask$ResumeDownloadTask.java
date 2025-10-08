package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiResumeDownloadTask$ResumeDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiResumeDownloadTask$ResumeDownloadTask> CREATOR = new yb();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74185f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.t8 f74186g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74187h;

    /* renamed from: i, reason: collision with root package name */
    public long f74188i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74189m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74190n;

    /* renamed from: o, reason: collision with root package name */
    public String f74191o;

    public JsApiResumeDownloadTask$ResumeDownloadTask(j0 j0Var, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74185f = j0Var;
        this.f74186g = t8Var;
        this.f74187h = i16;
        this.f74188i = jSONObject.optLong("downloadId");
        this.f74189m = jSONObject.optBoolean("downloadInWifi", false);
        this.f74190n = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74188i = parcel.readLong();
        this.f74189m = parcel.readByte() == 1;
        this.f74190n = parcel.readInt() == 1;
        this.f74191o = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74190n;
        j0 j0Var = this.f74185f;
        int i16 = this.f74187h;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f74186g;
        if (z16) {
            t8Var.a(i16, j0Var.o(com.tencent.mm.sdk.platformtools.x8.K0(this.f74191o) ? "fail" : String.format("fail:%s", this.f74191o)));
        } else {
            t8Var.a(i16, j0Var.o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiResumeDownloadTask", "doQueryDownloadTask, downloadId = %d", Long.valueOf(this.f74188i));
        if (this.f74188i <= 0) {
            this.f74191o = "downloadId invalid";
        } else {
            hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
            long j16 = this.f74188i;
            ((gx.p1) q1Var).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null) {
                boolean z16 = aVarC.field_downloadInWifi;
                boolean z17 = this.f74189m;
                if (z16 != z17) {
                    aVarC.field_downloadInWifi = z17;
                    ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
                }
            }
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            this.f74190n = !com.tencent.mm.plugin.downloader.model.r0.i().w(this.f74188i);
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74188i);
        parcel.writeByte(this.f74189m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f74190n ? 1 : 0);
        parcel.writeString(this.f74191o);
    }

    public JsApiResumeDownloadTask$ResumeDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
