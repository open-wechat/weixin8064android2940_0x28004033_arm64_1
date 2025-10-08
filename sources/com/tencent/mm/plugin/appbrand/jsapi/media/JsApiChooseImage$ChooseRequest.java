package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class JsApiChooseImage$ChooseRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiChooseImage$ChooseRequest> CREATOR = new s2();

    /* renamed from: d, reason: collision with root package name */
    String f76795d;

    /* renamed from: e, reason: collision with root package name */
    int f76796e;

    /* renamed from: f, reason: collision with root package name */
    boolean f76797f;

    /* renamed from: g, reason: collision with root package name */
    boolean f76798g;

    /* renamed from: h, reason: collision with root package name */
    boolean f76799h;

    /* renamed from: i, reason: collision with root package name */
    boolean f76800i;

    /* renamed from: m, reason: collision with root package name */
    boolean f76801m = true;

    public JsApiChooseImage$ChooseRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return b3.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public String getUIAlias() {
        return "GalleryChooseImage";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean oneShotForeground() {
        if (this.f76801m) {
            return true;
        }
        this.f76801m = true;
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f76795d = parcel.readString();
        this.f76796e = parcel.readInt();
        this.f76797f = parcel.readByte() != 0;
        this.f76798g = parcel.readByte() != 0;
        this.f76799h = parcel.readByte() != 0;
        this.f76800i = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76795d);
        parcel.writeInt(this.f76796e);
        parcel.writeByte(this.f76797f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76798g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76799h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76800i ? (byte) 1 : (byte) 0);
    }

    public JsApiChooseImage$ChooseRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
