package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import wq4.ih6;
import wq4.jh6;

/* loaded from: classes4.dex */
class JsApiUploadWeRunData$UploadMiniAppStepTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiUploadWeRunData$UploadMiniAppStepTask> CREATOR = new fe();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74225f;

    /* renamed from: g, reason: collision with root package name */
    public final l f74226g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74227h;

    /* renamed from: i, reason: collision with root package name */
    public int f74228i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f74229m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74230n;

    /* renamed from: o, reason: collision with root package name */
    public String f74231o;

    public JsApiUploadWeRunData$UploadMiniAppStepTask(j0 j0Var, l lVar, int i16, int i17, boolean z16) {
        this.f74225f = j0Var;
        this.f74226g = lVar;
        this.f74227h = i16;
        this.f74228i = i17;
        this.f74229m = z16;
        this.f74231o = lVar.getAppId();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74228i = parcel.readInt();
        this.f74229m = parcel.readByte() != 0;
        this.f74230n = parcel.readByte() != 0;
        this.f74231o = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74230n;
        j0 j0Var = this.f74225f;
        int i16 = this.f74227h;
        l lVar = this.f74226g;
        if (z16) {
            lVar.a(i16, j0Var.o("ok"));
        } else {
            lVar.a(i16, j0Var.o("fail"));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        long jA = nt0.kc.a();
        long j16 = jA / 1000;
        if (jA == 0) {
            jA = System.currentTimeMillis();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ih6 ih6Var = new ih6();
        lVar.f66574a = ih6Var;
        lVar.f66575b = new jh6();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/uploadminiappstep";
        lVar.f66577d = 1949;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ih6Var.f401593d = this.f74231o;
        ih6Var.f401594e = this.f74228i;
        ih6Var.f401595f = this.f74229m;
        ih6Var.f401596g = (int) (jA / 1000);
        com.tencent.mm.modelbase.c3.d(lVar.a(), new ee(this), true);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74228i);
        parcel.writeByte(this.f74229m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f74230n ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f74231o);
    }

    public JsApiUploadWeRunData$UploadMiniAppStepTask(Parcel parcel) {
        q(parcel);
    }
}
