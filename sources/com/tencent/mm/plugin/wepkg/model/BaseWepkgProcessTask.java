package com.tencent.mm.plugin.wepkg.model;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes6.dex */
public abstract class BaseWepkgProcessTask extends MainProcessTask {

    /* renamed from: f, reason: collision with root package name */
    public boolean f178117f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f178118g = false;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public final void q(Parcel parcel) {
        this.f178117f = parcel.readByte() != 0;
        this.f178118g = parcel.readByte() != 0;
        x(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f178117f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f178118g ? (byte) 1 : (byte) 0);
        y(parcel, i16);
    }

    public abstract void x(Parcel parcel);

    public abstract void y(Parcel parcel, int i16);
}
