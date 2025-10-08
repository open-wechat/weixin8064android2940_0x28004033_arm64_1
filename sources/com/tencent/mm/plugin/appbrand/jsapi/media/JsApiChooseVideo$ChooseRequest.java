package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class JsApiChooseVideo$ChooseRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiChooseVideo$ChooseRequest> CREATOR = new s4();

    /* renamed from: d, reason: collision with root package name */
    String f76835d;

    /* renamed from: e, reason: collision with root package name */
    int f76836e;

    /* renamed from: f, reason: collision with root package name */
    boolean f76837f;

    /* renamed from: g, reason: collision with root package name */
    boolean f76838g;

    /* renamed from: h, reason: collision with root package name */
    boolean f76839h;

    public JsApiChooseVideo$ChooseRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return x4.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public String getUIAlias() {
        return "GalleryChooseVideo";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean oneShotForeground() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f76835d = parcel.readString();
        this.f76836e = parcel.readInt();
        this.f76837f = parcel.readByte() != 0;
        this.f76838g = parcel.readByte() != 0;
        this.f76839h = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76835d);
        parcel.writeInt(this.f76836e);
        parcel.writeByte(this.f76837f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76838g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76839h ? (byte) 1 : (byte) 0);
    }

    public JsApiChooseVideo$ChooseRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
