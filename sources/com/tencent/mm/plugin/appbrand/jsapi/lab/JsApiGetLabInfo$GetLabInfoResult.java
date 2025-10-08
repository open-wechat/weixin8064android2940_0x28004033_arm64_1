package com.tencent.mm.plugin.appbrand.jsapi.lab;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
final class JsApiGetLabInfo$GetLabInfoResult implements Parcelable {
    public static final Parcelable.Creator<JsApiGetLabInfo$GetLabInfoResult> CREATOR = new b();

    /* renamed from: d */
    public boolean f76591d;

    /* renamed from: e */
    public boolean f76592e;

    public JsApiGetLabInfo$GetLabInfoResult() {
        this.f76591d = false;
        this.f76592e = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f76591d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76592e ? (byte) 1 : (byte) 0);
    }

    public JsApiGetLabInfo$GetLabInfoResult(Parcel parcel) {
        this.f76591d = false;
        this.f76592e = false;
        this.f76591d = parcel.readByte() != 0;
        this.f76592e = parcel.readByte() != 0;
    }
}
