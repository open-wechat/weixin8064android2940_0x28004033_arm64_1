package com.tencent.mm.minigame.download.mmdownloader;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gx.p1;
import gx.v1;
import hx.q1;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiCancelDownloadTaskForWVA$CancelWVATask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiCancelDownloadTaskForWVA$CancelWVATask> CREATOR = new c();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f65013f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f65014g;

    /* renamed from: h, reason: collision with root package name */
    public final int f65015h;

    /* renamed from: i, reason: collision with root package name */
    public long f65016i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f65017m;

    /* renamed from: n, reason: collision with root package name */
    public String f65018n;

    public JsApiCancelDownloadTaskForWVA$CancelWVATask(j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f65013f = j0Var;
        this.f65014g = t8Var;
        this.f65015h = i16;
        long jOptLong = jSONObject.optLong("downloadId");
        this.f65016i = jOptLong;
        this.f65017m = true;
        m2.j("MicroMsg.WVA.cancelDownloadTaskForWVA", "CancelWVATask:%d", Long.valueOf(jOptLong));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f65016i = parcel.readLong();
        this.f65017m = parcel.readInt() == 1;
        this.f65018n = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f65017m;
        j0 j0Var = this.f65013f;
        int i16 = this.f65015h;
        t8 t8Var = this.f65014g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f65018n) ? "fail" : String.format("fail:%s", this.f65018n)));
        } else {
            t8Var.a(i16, j0Var.o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.WVA.cancelDownloadTaskForWVA", "doCancelDownloadTask, downloadId = %d", Long.valueOf(this.f65016i));
        if (this.f65016i <= 0) {
            this.f65018n = "downloadId invalid";
        } else {
            this.f65017m = false;
            q1 q1Var = (q1) n0.c(q1.class);
            long j16 = this.f65016i;
            ((p1) q1Var).getClass();
            os1.a aVarC = m0.c(j16);
            if (aVarC == null || aVarC.field_status != 3) {
                ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                r0.i().t(this.f65016i);
            } else {
                m2.j("MicroMsg.WVA.cancelDownloadTaskForWVA", "canceldownloadtask, path: %s", aVarC.field_filePath);
                w6.h(aVarC.field_filePath);
                q1 q1Var2 = (q1) n0.c(q1.class);
                String str = aVarC.field_downloadUrl;
                ((p1) q1Var2).getClass();
                m0.j(str);
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f65016i);
        parcel.writeInt(this.f65017m ? 1 : 0);
        parcel.writeString(this.f65018n);
    }

    public JsApiCancelDownloadTaskForWVA$CancelWVATask(Parcel parcel) {
        q(parcel);
    }
}
