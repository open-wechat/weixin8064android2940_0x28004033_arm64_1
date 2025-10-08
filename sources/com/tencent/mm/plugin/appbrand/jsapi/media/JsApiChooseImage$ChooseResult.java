package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import java.util.ArrayList;

/* loaded from: classes8.dex */
final class JsApiChooseImage$ChooseResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JsApiChooseImage$ChooseResult> CREATOR = new t2();

    /* renamed from: d, reason: collision with root package name */
    public int f76802d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f76803e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f76802d = parcel.readInt();
        this.f76803e = parcel.createTypedArrayList(AppBrandLocalMediaObject.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f76802d);
        parcel.writeTypedList(this.f76803e);
    }
}
