package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
final class JsApiShareCurrentLive$ShareCurrentLiveResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JsApiShareCurrentLive$ShareCurrentLiveResult> CREATOR = new j0();

    /* renamed from: d */
    public String f76385d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f76385d = parcel.readString();
        m2.j("JsApiShareCurrentLive", "readParcel, data = " + this.f76385d, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76385d);
    }
}
