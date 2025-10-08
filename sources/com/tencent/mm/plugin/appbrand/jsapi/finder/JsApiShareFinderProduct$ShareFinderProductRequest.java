package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes.dex */
final class JsApiShareFinderProduct$ShareFinderProductRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiShareFinderProduct$ShareFinderProductRequest> CREATOR = new r0();

    /* renamed from: d, reason: collision with root package name */
    public String f76392d = null;

    public JsApiShareFinderProduct$ShareFinderProductRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return JsApiShareFinderProduct$ShareFinderProductTask.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f76392d = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76392d);
    }

    public JsApiShareFinderProduct$ShareFinderProductRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
