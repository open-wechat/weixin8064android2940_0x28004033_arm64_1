package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
final class JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam implements Parcelable {
    public static final Parcelable.Creator<JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam> CREATOR = new pd();

    /* renamed from: d */
    public String f74217d;

    /* renamed from: e */
    public String f74218e;

    public JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeParam(Parcel parcel) {
        this.f74217d = parcel.readString();
        this.f74218e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74217d);
        parcel.writeString(this.f74218e);
    }
}
