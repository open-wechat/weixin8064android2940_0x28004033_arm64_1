package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
final class JsApiChooseMedia$ChooseResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JsApiChooseMedia$ChooseResult> CREATOR = new m3();

    /* renamed from: d */
    public int f76817d;

    /* renamed from: e */
    public String f76818e;

    /* renamed from: f */
    public String f76819f;

    public JsApiChooseMedia$ChooseResult(Parcel parcel) {
        readParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f76817d = parcel.readInt();
        this.f76818e = parcel.readString();
        this.f76819f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f76817d);
        parcel.writeString(this.f76818e);
        parcel.writeString(this.f76819f);
    }
}
