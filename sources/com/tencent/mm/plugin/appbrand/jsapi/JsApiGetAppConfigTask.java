package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
class JsApiGetAppConfigTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetAppConfigTask> CREATOR = new y5();

    /* renamed from: f, reason: collision with root package name */
    public String f74104f;

    /* renamed from: g, reason: collision with root package name */
    public String f74105g;

    /* renamed from: h, reason: collision with root package name */
    public String f74106h;

    /* renamed from: i, reason: collision with root package name */
    public int f74107i;

    /* renamed from: m, reason: collision with root package name */
    public int f74108m;

    /* renamed from: n, reason: collision with root package name */
    public Runnable f74109n;

    public JsApiGetAppConfigTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74104f = parcel.readString();
        this.f74105g = parcel.readString();
        this.f74106h = parcel.readString();
        this.f74107i = parcel.readInt();
        this.f74108m = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f74109n;
        if (runnable != null) {
            ((v5) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (rg0.j1.b().f345558p) {
            Pair pairX0 = ((q11.b) com.tencent.mm.plugin.appbrand.app.h9.Ma(q11.b.class)).x0("appId", this.f74104f, 4, this.f74108m);
            if (((Boolean) pairX0.first).booleanValue()) {
                o11.f.INSTANCE.b(((Integer) pairX0.second).intValue(), 166);
            }
            h21.g1.a(this.f74104f, this.f74107i, 0, new x5(this), !((Boolean) pairX0.first).booleanValue());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74104f);
        parcel.writeString(this.f74105g);
        parcel.writeString(this.f74106h);
        parcel.writeInt(this.f74107i);
        parcel.writeInt(this.f74108m);
    }

    public JsApiGetAppConfigTask(Parcel parcel) {
        q(parcel);
    }
}
