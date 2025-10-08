package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class JsApiChooseMedia$ChooseRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiChooseMedia$ChooseRequest> CREATOR = new l3();

    /* renamed from: d, reason: collision with root package name */
    String f76804d;

    /* renamed from: e, reason: collision with root package name */
    boolean f76805e;

    /* renamed from: f, reason: collision with root package name */
    boolean f76806f;

    /* renamed from: g, reason: collision with root package name */
    boolean f76807g;

    /* renamed from: h, reason: collision with root package name */
    boolean f76808h;

    /* renamed from: i, reason: collision with root package name */
    boolean f76809i;

    /* renamed from: m, reason: collision with root package name */
    boolean f76810m;

    /* renamed from: n, reason: collision with root package name */
    int f76811n;

    /* renamed from: o, reason: collision with root package name */
    int f76812o;

    /* renamed from: p, reason: collision with root package name */
    boolean f76813p;

    /* renamed from: q, reason: collision with root package name */
    boolean f76814q;

    /* renamed from: r, reason: collision with root package name */
    boolean f76815r;

    /* renamed from: s, reason: collision with root package name */
    int f76816s;

    public JsApiChooseMedia$ChooseRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return w3.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public String getUIAlias() {
        return "GalleryChooseMedia";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean oneShotForeground() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f76804d = parcel.readString();
        this.f76805e = parcel.readByte() != 0;
        this.f76806f = parcel.readByte() != 0;
        this.f76807g = parcel.readByte() != 0;
        this.f76808h = parcel.readByte() != 0;
        this.f76809i = parcel.readByte() != 0;
        this.f76810m = parcel.readByte() != 0;
        this.f76811n = parcel.readInt();
        this.f76812o = parcel.readInt();
        this.f76813p = parcel.readByte() != 0;
        this.f76814q = parcel.readByte() != 0;
        this.f76815r = parcel.readByte() != 0;
        this.f76816s = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76804d);
        parcel.writeByte(this.f76805e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76806f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76807g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76808h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76809i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76810m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f76811n);
        parcel.writeInt(this.f76812o);
        parcel.writeByte(this.f76813p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76814q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76815r ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f76816s);
    }

    public JsApiChooseMedia$ChooseRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
