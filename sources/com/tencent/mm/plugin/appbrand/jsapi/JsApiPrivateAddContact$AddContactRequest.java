package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class JsApiPrivateAddContact$AddContactRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiPrivateAddContact$AddContactRequest> CREATOR = new ya();

    /* renamed from: d, reason: collision with root package name */
    String f74171d;

    /* renamed from: e, reason: collision with root package name */
    int f74172e;

    /* renamed from: f, reason: collision with root package name */
    int f74173f;

    public JsApiPrivateAddContact$AddContactRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return bb.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f74171d = parcel.readString();
        this.f74172e = parcel.readInt();
        this.f74173f = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74171d);
        parcel.writeInt(this.f74172e);
        parcel.writeInt(this.f74173f);
    }

    public JsApiPrivateAddContact$AddContactRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
