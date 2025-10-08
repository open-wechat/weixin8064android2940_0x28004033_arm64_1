package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class SampleTask1 extends MainProcessTask {
    public static final Parcelable.Creator<SampleTask1> CREATOR = new v0();

    /* renamed from: f, reason: collision with root package name */
    public String f73978f;

    /* renamed from: g, reason: collision with root package name */
    public String f73979g;

    public SampleTask1(String str) {
        this.f73978f = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f73978f = parcel.readString();
        this.f73979g = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        m2.e("SampleTask", this.f73979g, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.e("SampleTask", this.f73978f, null);
        this.f73979g = "String from Main Process";
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73978f);
        parcel.writeString(this.f73979g);
    }

    public SampleTask1(Parcel parcel) {
        q(parcel);
    }
}
