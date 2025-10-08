package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
final class JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult implements Parcelable {
    public static final Parcelable.Creator<JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult> CREATOR = new qd();

    /* renamed from: d */
    public String f74219d;

    /* renamed from: e */
    public String f74220e;

    /* renamed from: f */
    public int f74221f;

    /* renamed from: g */
    public int f74222g;

    public JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult(Parcel parcel) {
        this.f74219d = parcel.readString();
        this.f74220e = parcel.readString();
        this.f74221f = parcel.readInt();
        this.f74222g = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74219d);
        parcel.writeString(this.f74220e);
        parcel.writeInt(this.f74221f);
        parcel.writeInt(this.f74222g);
    }
}
