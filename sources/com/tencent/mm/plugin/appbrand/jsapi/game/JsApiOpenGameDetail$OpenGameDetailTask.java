package com.tencent.mm.plugin.appbrand.jsapi.game;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.ipc.v;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.sdk.platformtools.m2;
import vt2.l1;

/* loaded from: classes8.dex */
class JsApiOpenGameDetail$OpenGameDetailTask extends v {

    public static final class OpenGameDetailRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
        public static final Parcelable.Creator<OpenGameDetailRequest> CREATOR = new d();

        /* renamed from: d, reason: collision with root package name */
        public String f76455d;

        /* renamed from: e, reason: collision with root package name */
        public String f76456e;

        /* renamed from: f, reason: collision with root package name */
        public String f76457f;

        /* renamed from: g, reason: collision with root package name */
        public String f76458g;

        public OpenGameDetailRequest() {
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
        public boolean forcePortrait() {
            return true;
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
        public Class<? extends v> getTaskClass() {
            return JsApiOpenGameDetail$OpenGameDetailTask.class;
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
        public void readParcel(Parcel parcel) {
            this.f76455d = parcel.readString();
            this.f76456e = parcel.readString();
            this.f76457f = parcel.readString();
            this.f76458g = parcel.readString();
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f76455d);
            parcel.writeString(this.f76456e);
            parcel.writeString(this.f76457f);
            parcel.writeString(this.f76458g);
        }

        public OpenGameDetailRequest(Parcel parcel) {
            readParcel(parcel);
        }
    }

    private JsApiOpenGameDetail$OpenGameDetailTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        OpenGameDetailResult openGameDetailResult = new OpenGameDetailResult();
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof OpenGameDetailRequest)) {
            m2.s("MicroMsg.JsApiOpenGameDetail", "handleRequest, request not instance of OpenGameDetailRequest, finishProcess", null);
            openGameDetailResult.f76459d = false;
            finishProcess(openGameDetailResult);
            return;
        }
        OpenGameDetailRequest openGameDetailRequest = (OpenGameDetailRequest) appBrandProxyUIProcessTask$ProcessRequest;
        String str = openGameDetailRequest.f76455d;
        String str2 = openGameDetailRequest.f76456e;
        String str3 = openGameDetailRequest.f76457f;
        String str4 = openGameDetailRequest.f76458g;
        ((p0) ((l1) n0.c(l1.class))).Ia(getActivityContext(), str, str2, "waapp", str3, str4, new c(this, openGameDetailResult));
    }

    public static final class OpenGameDetailResult extends AppBrandProxyUIProcessTask$ProcessResult {
        public static final Parcelable.Creator<OpenGameDetailResult> CREATOR = new e();

        /* renamed from: d, reason: collision with root package name */
        public boolean f76459d = false;

        /* renamed from: e, reason: collision with root package name */
        public String f76460e;

        /* renamed from: f, reason: collision with root package name */
        public String f76461f;

        public OpenGameDetailResult() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
        public void readParcel(Parcel parcel) {
            this.f76459d = parcel.readInt() == 1;
            this.f76460e = parcel.readString();
            this.f76461f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f76459d ? 1 : 0);
            parcel.writeString(this.f76460e);
            parcel.writeString(this.f76461f);
        }

        public OpenGameDetailResult(Parcel parcel) {
            readParcel(parcel);
        }
    }
}
