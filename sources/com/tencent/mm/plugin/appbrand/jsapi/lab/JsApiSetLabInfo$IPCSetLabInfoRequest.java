package com.tencent.mm.plugin.appbrand.jsapi.lab;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
final class JsApiSetLabInfo$IPCSetLabInfoRequest implements Parcelable {
    public static final Parcelable.Creator<JsApiSetLabInfo$IPCSetLabInfoRequest> CREATOR = new g();

    /* renamed from: d */
    public final String f76593d;

    /* renamed from: e */
    public final boolean f76594e;

    public JsApiSetLabInfo$IPCSetLabInfoRequest(String str, boolean z16) {
        this.f76593d = str;
        this.f76594e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76593d);
        parcel.writeByte(this.f76594e ? (byte) 1 : (byte) 0);
    }

    public JsApiSetLabInfo$IPCSetLabInfoRequest(Parcel parcel) {
        this.f76593d = parcel.readString();
        this.f76594e = parcel.readByte() != 0;
    }
}
