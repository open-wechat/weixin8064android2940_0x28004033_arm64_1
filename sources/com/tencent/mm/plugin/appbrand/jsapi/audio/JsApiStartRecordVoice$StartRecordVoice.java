package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes8.dex */
class JsApiStartRecordVoice$StartRecordVoice extends MainProcessTask {
    public static final Parcelable.Creator<JsApiStartRecordVoice$StartRecordVoice> CREATOR = new a3();

    /* renamed from: f, reason: collision with root package name */
    public final b3 f74658f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74659g;

    /* renamed from: h, reason: collision with root package name */
    public int f74660h;

    /* renamed from: i, reason: collision with root package name */
    public String f74661i;

    /* renamed from: m, reason: collision with root package name */
    public String f74662m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74663n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f74664o;

    /* renamed from: p, reason: collision with root package name */
    public int f74665p;

    public JsApiStartRecordVoice$StartRecordVoice(b3 b3Var, t8 t8Var, int i16, int i17) {
        this.f74658f = b3Var;
        this.f74659g = t8Var;
        this.f74664o = i16;
        this.f74660h = i17;
        this.f74661i = t8Var.getAppId();
        jt.d1 d1Var = (jt.d1) bv4.n0.c(jt.d1.class);
        String fromuser = this.f74661i;
        ((ht.o0) d1Var).getClass();
        kotlin.jvm.internal.o.g(fromuser, "fromuser");
        String strQ0 = dw0.g1.q0(fromuser, "silk_");
        kotlin.jvm.internal.o.f(strQ0, "genFileName(...)");
        zc1.e0 e0Var = new zc1.e0();
        if (t8Var.getFileSystem().getTempDirectory(e0Var) == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            this.f74662m = new r6((String) e0Var.f443487a, strQ0).o();
        } else {
            this.f74662m = new r6(t8Var.getContext().getCacheDir(), strQ0).o();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74660h = parcel.readInt();
        this.f74661i = parcel.readString();
        this.f74662m = parcel.readString();
        this.f74663n = parcel.readByte() != 0;
        this.f74664o = parcel.readInt();
        this.f74665p = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        if (this.f74665p == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiStartRecordVoice", "fail:record_error", null);
            this.f74659g.a(this.f74660h, this.f74658f.o("fail:record_error"));
            return;
        }
        if (this.f74663n) {
            HashMap map = new HashMap(1);
            zc1.e0 e0Var = new zc1.e0();
            if (this.f74659g.getFileSystem().createTempFileFrom(new r6(this.f74662m), "silk", true, e0Var) == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                map.put("tempFilePath", (String) e0Var.f443487a);
                this.f74659g.a(this.f74660h, this.f74658f.r("ok", map));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiStartRecordVoice", "AppBrandLocalMediaObject obj is null", null);
                map.put("tempFilePath", "");
                this.f74659g.a(this.f74660h, this.f74658f.o("fail"));
            }
        } else {
            this.f74659g.a(this.f74660h, this.f74658f.o("fail"));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartRecordVoice", "runInClientProcess, appId = %s, startRecordOk = %b", this.f74661i, Boolean.valueOf(this.f74663n));
        this.f74658f.D(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        Set set = com.tencent.mm.plugin.appbrand.utils.s0.f85295a;
        zc1.k0.a().postToWorker(new z2(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74660h);
        parcel.writeString(this.f74661i);
        parcel.writeString(this.f74662m);
        parcel.writeByte(this.f74663n ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f74664o);
        parcel.writeInt(this.f74665p);
    }

    public JsApiStartRecordVoice$StartRecordVoice(Parcel parcel) {
        q(parcel);
    }
}
