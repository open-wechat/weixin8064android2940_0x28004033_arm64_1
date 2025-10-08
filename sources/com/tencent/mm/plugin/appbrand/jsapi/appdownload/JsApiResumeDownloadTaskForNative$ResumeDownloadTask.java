package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gx.c2;
import gx.v1;
import hx.a2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsApiResumeDownloadTaskForNative$ResumeDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiResumeDownloadTaskForNative$ResumeDownloadTask> CREATOR = new p1();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74461f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74462g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74463h;

    /* renamed from: i, reason: collision with root package name */
    public long f74464i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74465m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74466n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f74467o;

    /* renamed from: p, reason: collision with root package name */
    public String f74468p;

    public JsApiResumeDownloadTaskForNative$ResumeDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74461f = j0Var;
        this.f74462g = t8Var;
        this.f74463h = i16;
        this.f74464i = jSONObject.optLong("downloadId");
        this.f74466n = jSONObject.optBoolean("useDownloaderWidget", false);
        this.f74465m = jSONObject.optBoolean("downloadInWifi", false);
        this.f74467o = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74464i = parcel.readLong();
        this.f74465m = parcel.readByte() == 1;
        this.f74467o = parcel.readInt() == 1;
        this.f74468p = parcel.readString();
        this.f74466n = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74467o;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74461f;
        int i16 = this.f74463h;
        t8 t8Var = this.f74462g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74468p) ? "fail" : String.format("fail:%s", this.f74468p)));
        } else {
            t8Var.a(i16, j0Var.o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.JsApiResumeDownloadTaskForNative", "doResumeDownloadTask, downloadId = %d", Long.valueOf(this.f74464i));
        long j16 = this.f74464i;
        if (j16 <= 0) {
            this.f74468p = "downloadId invalid";
        } else if (this.f74466n) {
            Context context = a3.f181960a;
            boolean z16 = this.f74465m;
            a2 a2Var = (a2) bv4.n0.c(a2.class);
            o1 o1Var = new o1(this);
            ((c2) a2Var).getClass();
            com.tencent.mm.plugin.downloader.model.j1.f(context, j16, z16, false, false, o1Var);
        } else {
            hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
            long j17 = this.f74464i;
            ((gx.p1) q1Var).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j17);
            if (aVarC != null) {
                aVarC.field_downloadInWifi = false;
                aVarC.field_fromDownloadApp = false;
                aVarC.field_showNotification = true;
                ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
            }
            ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            this.f74467o = !com.tencent.mm.plugin.downloader.model.r0.i().w(this.f74464i);
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74464i);
        parcel.writeByte(this.f74465m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f74467o ? 1 : 0);
        parcel.writeString(this.f74468p);
        parcel.writeInt(this.f74466n ? 1 : 0);
    }

    public JsApiResumeDownloadTaskForNative$ResumeDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
