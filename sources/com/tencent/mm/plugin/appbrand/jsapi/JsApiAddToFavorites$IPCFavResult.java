package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
final class JsApiAddToFavorites$IPCFavResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JsApiAddToFavorites$IPCFavResult> CREATOR = new c3();

    /* renamed from: d */
    public int f74098d;

    public JsApiAddToFavorites$IPCFavResult(Parcel parcel) {
        this.f74098d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f74098d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74098d);
    }
}
