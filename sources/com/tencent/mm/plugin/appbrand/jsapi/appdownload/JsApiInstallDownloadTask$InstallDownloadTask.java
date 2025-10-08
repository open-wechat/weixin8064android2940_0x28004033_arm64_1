package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import org.json.JSONObject;

/* loaded from: classes9.dex */
class JsApiInstallDownloadTask$InstallDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiInstallDownloadTask$InstallDownloadTask> CREATOR = new l0();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74403f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74404g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74405h;

    /* renamed from: i, reason: collision with root package name */
    public long f74406i;

    /* renamed from: m, reason: collision with root package name */
    public String f74407m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74408n;

    /* renamed from: o, reason: collision with root package name */
    public String f74409o;

    public JsApiInstallDownloadTask$InstallDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, JSONObject jSONObject) {
        this.f74403f = j0Var;
        this.f74404g = lVar;
        this.f74405h = i16;
        this.f74406i = jSONObject.optLong("downloadId");
        this.f74407m = jSONObject.optString("appId");
        this.f74408n = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74406i = parcel.readLong();
        this.f74407m = parcel.readString();
        this.f74408n = parcel.readInt() == 1;
        this.f74409o = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74408n;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74403f;
        int i16 = this.f74405h;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74404g;
        if (z16) {
            lVar.a(i16, j0Var.o(x8.K0(this.f74409o) ? "fail" : String.format("fail:%s", this.f74409o)));
        } else {
            lVar.a(i16, j0Var.o("ok"));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.JsApiInstallDownloadTask", "doInstallDownloadTask, downloadId = %d", Long.valueOf(this.f74406i));
        if (x8.K0(this.f74407m)) {
            hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
            long j16 = this.f74406i;
            ((gx.p1) q1Var).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
            if (aVarC != null && aVarC.field_status == 3 && w6.k(aVarC.field_filePath)) {
                hx.f1 f1Var = (hx.f1) bv4.n0.c(hx.f1.class);
                long j17 = aVarC.field_downloadId;
                k0 k0Var = new k0(this);
                ((gx.a) f1Var).getClass();
                rs1.l.a(j17, false, k0Var);
            }
        } else {
            hx.q1 q1Var2 = (hx.q1) bv4.n0.c(hx.q1.class);
            String str = this.f74407m;
            ((gx.p1) q1Var2).getClass();
            os1.a aVarD = com.tencent.mm.plugin.downloader.model.m0.d(str);
            if (aVarD != null && aVarD.field_status == 3 && w6.k(aVarD.field_filePath)) {
                hx.f1 f1Var2 = (hx.f1) bv4.n0.c(hx.f1.class);
                long j18 = aVarD.field_downloadId;
                j0 j0Var = new j0(this);
                ((gx.a) f1Var2).getClass();
                rs1.l.a(j18, false, j0Var);
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74406i);
        parcel.writeString(this.f74407m);
        parcel.writeInt(this.f74408n ? 1 : 0);
        parcel.writeString(this.f74409o);
    }

    public JsApiInstallDownloadTask$InstallDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
