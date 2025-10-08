package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes8.dex */
class WxaOpenLiteAppBusinessViewRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<WxaOpenLiteAppBusinessViewRequest> CREATOR = new l0();

    /* renamed from: d, reason: collision with root package name */
    public int f76122d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f76123e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f76124f = false;

    /* renamed from: g, reason: collision with root package name */
    public int f76125g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f76126h = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f76127i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f76128m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f76129n = false;

    /* renamed from: o, reason: collision with root package name */
    public String f76130o = null;

    /* renamed from: p, reason: collision with root package name */
    public boolean f76131p = false;

    /* renamed from: q, reason: collision with root package name */
    public int f76132q = 0;

    /* renamed from: r, reason: collision with root package name */
    public float f76133r = 0.0f;

    /* renamed from: s, reason: collision with root package name */
    public String f76134s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f76135t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f76136u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f76137v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f76138w;

    public WxaOpenLiteAppBusinessViewRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return WxaOpenLiteAppBusinessViewTask.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        this.f76122d = parcel.readInt();
        this.f76123e = parcel.readInt() == 1;
        this.f76124f = parcel.readInt() == 1;
        this.f76125g = parcel.readInt();
        this.f76126h = parcel.readInt();
        this.f76127i = parcel.readInt() == 1;
        this.f76128m = parcel.readInt() == 1;
        this.f76129n = parcel.readInt() == 1;
        this.f76130o = parcel.readString();
        this.f76131p = parcel.readInt() == 1;
        this.f76132q = parcel.readInt();
        this.f76133r = parcel.readFloat();
        this.f76134s = parcel.readString();
        this.f76135t = parcel.readString();
        this.f76136u = parcel.readString();
        this.f76137v = parcel.readString();
        this.f76138w = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f76122d);
        parcel.writeInt(this.f76123e ? 1 : 0);
        parcel.writeInt(this.f76124f ? 1 : 0);
        parcel.writeInt(this.f76125g);
        parcel.writeInt(this.f76126h);
        parcel.writeInt(this.f76127i ? 1 : 0);
        parcel.writeInt(this.f76128m ? 1 : 0);
        parcel.writeInt(this.f76129n ? 1 : 0);
        parcel.writeString(this.f76130o);
        parcel.writeInt(this.f76131p ? 1 : 0);
        parcel.writeInt(this.f76132q);
        parcel.writeFloat(this.f76133r);
        parcel.writeString(this.f76134s);
        parcel.writeString(this.f76135t);
        parcel.writeString(this.f76136u);
        parcel.writeString(this.f76137v);
        parcel.writeString(this.f76138w);
    }

    public WxaOpenLiteAppBusinessViewRequest(Parcel parcel) {
        readParcel(parcel);
    }
}
