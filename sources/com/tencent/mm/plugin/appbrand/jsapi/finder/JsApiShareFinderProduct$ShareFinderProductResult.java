package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
final class JsApiShareFinderProduct$ShareFinderProductResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JsApiShareFinderProduct$ShareFinderProductResult> CREATOR = new s0();

    /* renamed from: d */
    public String f76393d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f76393d = parcel.readString();
        m2.j("MicroMsg.Finder.JsApiShareFinderProduct", "readParcel, data = " + this.f76393d, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76393d);
    }
}
