package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import p20.u;
import tq4.rf;

/* loaded from: classes8.dex */
public class JsApiScanCode$GetA8KeyTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiScanCode$GetA8KeyTask> CREATOR = new o();

    /* renamed from: f, reason: collision with root package name */
    public String f78034f;

    /* renamed from: g, reason: collision with root package name */
    public int f78035g;

    /* renamed from: h, reason: collision with root package name */
    public String f78036h;

    /* renamed from: i, reason: collision with root package name */
    public int f78037i;

    /* renamed from: m, reason: collision with root package name */
    public int f78038m;

    /* renamed from: n, reason: collision with root package name */
    public Runnable f78039n;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78034f = parcel.readString();
        this.f78035g = parcel.readInt();
        this.f78036h = parcel.readString();
        this.f78037i = parcel.readInt();
        this.f78038m = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f78039n;
        if (runnable != null) {
            ((l) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        q20.k kVarAa = ((u) ((q20.j) n0.c(q20.j.class))).aa(this.f78034f, null, 36, 0, this.f78037i, this.f78038m, null, rf.a(), new byte[0]);
        c3.d(((j0) kVarAa).f67210e, new n(this, kVarAa), true);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78034f);
        parcel.writeInt(this.f78035g);
        parcel.writeString(this.f78036h);
        parcel.writeInt(this.f78037i);
        parcel.writeInt(this.f78038m);
    }
}
