package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
final class JsApiAddToFavorites$IPCFavRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiAddToFavorites$IPCFavRequest> CREATOR = new b3();

    /* renamed from: d, reason: collision with root package name */
    String f74083d;

    /* renamed from: e, reason: collision with root package name */
    String f74084e;

    /* renamed from: f, reason: collision with root package name */
    String f74085f;

    /* renamed from: g, reason: collision with root package name */
    String f74086g;

    /* renamed from: h, reason: collision with root package name */
    int f74087h;

    /* renamed from: i, reason: collision with root package name */
    int f74088i;

    /* renamed from: m, reason: collision with root package name */
    String f74089m;

    /* renamed from: n, reason: collision with root package name */
    String f74090n;

    /* renamed from: o, reason: collision with root package name */
    int f74091o;

    /* renamed from: p, reason: collision with root package name */
    int f74092p;

    /* renamed from: q, reason: collision with root package name */
    int f74093q;

    /* renamed from: r, reason: collision with root package name */
    String f74094r;

    /* renamed from: s, reason: collision with root package name */
    int f74095s;

    /* renamed from: t, reason: collision with root package name */
    boolean f74096t;

    /* renamed from: u, reason: collision with root package name */
    boolean f74097u;

    public JsApiAddToFavorites$IPCFavRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return f3.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean useLandscape() {
        return this.f74096t;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74083d);
        parcel.writeString(this.f74084e);
        parcel.writeString(this.f74085f);
        parcel.writeString(this.f74086g);
        parcel.writeInt(this.f74087h);
        parcel.writeInt(this.f74088i);
        parcel.writeString(this.f74089m);
        parcel.writeString(this.f74090n);
        parcel.writeInt(this.f74091o);
        parcel.writeInt(this.f74092p);
        parcel.writeInt(this.f74093q);
        parcel.writeString(this.f74094r);
        parcel.writeInt(this.f74095s);
        parcel.writeInt(this.f74096t ? 1 : 0);
        parcel.writeByte(this.f74097u ? (byte) 1 : (byte) 0);
    }

    public JsApiAddToFavorites$IPCFavRequest(Parcel parcel) {
        this.f74083d = parcel.readString();
        this.f74084e = parcel.readString();
        this.f74085f = parcel.readString();
        this.f74086g = parcel.readString();
        this.f74087h = parcel.readInt();
        this.f74088i = parcel.readInt();
        this.f74089m = parcel.readString();
        this.f74090n = parcel.readString();
        this.f74091o = parcel.readInt();
        this.f74092p = parcel.readInt();
        this.f74093q = parcel.readInt();
        this.f74094r = parcel.readString();
        this.f74095s = parcel.readInt();
        this.f74096t = parcel.readInt() == 1;
        this.f74097u = parcel.readByte() == 1;
    }
}
