package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class JsApiChooseMultiMedia$ChooseRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiChooseMultiMedia$ChooseRequest> CREATOR = new f4();

    /* renamed from: d, reason: collision with root package name */
    String f76820d;

    /* renamed from: e, reason: collision with root package name */
    int f76821e;

    /* renamed from: f, reason: collision with root package name */
    double f76822f;

    /* renamed from: g, reason: collision with root package name */
    double f76823g;

    /* renamed from: h, reason: collision with root package name */
    String f76824h;

    /* renamed from: i, reason: collision with root package name */
    double f76825i;

    /* renamed from: m, reason: collision with root package name */
    boolean f76826m;

    /* renamed from: n, reason: collision with root package name */
    boolean f76827n;

    /* renamed from: o, reason: collision with root package name */
    int f76828o;

    /* renamed from: p, reason: collision with root package name */
    boolean f76829p;

    /* renamed from: q, reason: collision with root package name */
    boolean f76830q;

    /* renamed from: r, reason: collision with root package name */
    int f76831r;

    /* renamed from: s, reason: collision with root package name */
    boolean f76832s;

    public JsApiChooseMultiMedia$ChooseRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return m4.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public String getUIAlias() {
        return "GalleryChooseMultiMedia";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean oneShotForeground() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f76820d = parcel.readString();
        this.f76821e = parcel.readInt();
        this.f76822f = parcel.readDouble();
        this.f76823g = parcel.readDouble();
        this.f76824h = parcel.readString();
        this.f76825i = parcel.readDouble();
        this.f76826m = parcel.readByte() != 0;
        this.f76827n = parcel.readByte() != 0;
        this.f76828o = parcel.readInt();
        this.f76829p = parcel.readByte() != 0;
        this.f76830q = parcel.readByte() != 0;
        this.f76831r = parcel.readInt();
        this.f76832s = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76820d);
        parcel.writeInt(this.f76821e);
        parcel.writeDouble(this.f76822f);
        parcel.writeDouble(this.f76823g);
        parcel.writeString(this.f76824h);
        parcel.writeDouble(this.f76825i);
        parcel.writeByte(this.f76826m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76827n ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f76828o);
        parcel.writeByte(this.f76829p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76830q ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f76831r);
        parcel.writeByte(this.f76832s ? (byte) 1 : (byte) 0);
    }

    public JsApiChooseMultiMedia$ChooseRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
