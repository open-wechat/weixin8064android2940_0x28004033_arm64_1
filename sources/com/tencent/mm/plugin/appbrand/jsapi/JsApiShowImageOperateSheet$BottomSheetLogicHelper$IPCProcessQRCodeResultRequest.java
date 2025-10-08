package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes6.dex */
final class JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest> CREATOR = new nd();

    /* renamed from: d, reason: collision with root package name */
    private JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult f74195d;

    /* renamed from: e, reason: collision with root package name */
    private String f74196e;

    /* renamed from: f, reason: collision with root package name */
    private String f74197f;

    /* renamed from: g, reason: collision with root package name */
    private int f74198g;

    /* renamed from: h, reason: collision with root package name */
    private String f74199h;

    /* renamed from: i, reason: collision with root package name */
    private String f74200i;

    /* renamed from: m, reason: collision with root package name */
    private int f74201m;

    /* renamed from: n, reason: collision with root package name */
    private String f74202n;

    /* renamed from: o, reason: collision with root package name */
    private int f74203o;

    /* renamed from: p, reason: collision with root package name */
    private String f74204p;

    /* renamed from: q, reason: collision with root package name */
    private String f74205q;

    public JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest() {
        this.f74199h = "";
        this.f74200i = "";
        this.f74201m = 0;
        this.f74202n = "";
        this.f74203o = 0;
        this.f74204p = "";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultTask.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean oneShotForeground() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f74195d, i16);
        parcel.writeString(this.f74196e);
        parcel.writeString(this.f74197f);
        parcel.writeInt(this.f74198g);
        parcel.writeInt(this.f74201m);
        parcel.writeString(this.f74199h);
        parcel.writeString(this.f74200i);
        parcel.writeString(this.f74202n);
        parcel.writeInt(this.f74203o);
        parcel.writeString(this.f74204p);
        parcel.writeString(this.f74205q);
    }

    public JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest(Parcel parcel) {
        this.f74199h = "";
        this.f74200i = "";
        this.f74201m = 0;
        this.f74202n = "";
        this.f74203o = 0;
        this.f74204p = "";
        this.f74195d = (JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult) parcel.readParcelable(JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.class.getClassLoader());
        this.f74196e = parcel.readString();
        this.f74197f = parcel.readString();
        this.f74198g = parcel.readInt();
        this.f74201m = parcel.readInt();
        this.f74199h = parcel.readString();
        this.f74200i = parcel.readString();
        this.f74202n = parcel.readString();
        this.f74203o = parcel.readInt();
        this.f74204p = parcel.readString();
        this.f74205q = parcel.readString();
    }
}
