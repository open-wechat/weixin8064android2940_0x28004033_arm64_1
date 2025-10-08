package com.tencent.mm.plugin.webview.modeltools;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.ApduEngineFuncEvent;

/* loaded from: classes6.dex */
class NFCIPCHelper$NFCEventTransfer implements Parcelable {
    public static final Parcelable.Creator<NFCIPCHelper$NFCEventTransfer> CREATOR = new u();

    /* renamed from: d, reason: collision with root package name */
    public final int f173176d;

    /* renamed from: e, reason: collision with root package name */
    public final String f173177e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f173178f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f173179g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f173180h;

    public NFCIPCHelper$NFCEventTransfer(ApduEngineFuncEvent apduEngineFuncEvent) {
        dl.o oVar = apduEngineFuncEvent.f51321g;
        this.f173176d = oVar.f213724a;
        this.f173177e = oVar.f213726c;
        this.f173178f = oVar.f213727d;
        this.f173179g = oVar.f213728e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f173176d);
        parcel.writeString(this.f173177e);
        parcel.writeByte(this.f173178f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f173179g ? (byte) 1 : (byte) 0);
        parcel.writeBundle(this.f173180h);
    }

    public NFCIPCHelper$NFCEventTransfer(Parcel parcel) {
        this.f173176d = parcel.readInt();
        this.f173177e = parcel.readString();
        this.f173178f = parcel.readByte() != 0;
        this.f173179g = parcel.readByte() != 0;
        this.f173180h = parcel.readBundle(getClass().getClassLoader());
    }
}
