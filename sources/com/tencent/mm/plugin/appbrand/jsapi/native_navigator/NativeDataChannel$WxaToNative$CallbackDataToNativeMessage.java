package com.tencent.mm.plugin.appbrand.jsapi.native_navigator;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import t51.p;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/native_navigator/NativeDataChannel$WxaToNative$CallbackDataToNativeMessage", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class NativeDataChannel$WxaToNative$CallbackDataToNativeMessage implements Parcelable {
    public static final Parcelable.Creator<NativeDataChannel$WxaToNative$CallbackDataToNativeMessage> CREATOR = new p();

    /* renamed from: d */
    public final String f77515d;

    /* renamed from: e */
    public final String f77516e;

    public NativeDataChannel$WxaToNative$CallbackDataToNativeMessage(String appId, String data) {
        o.g(appId, "appId");
        o.g(data, "data");
        this.f77515d = appId;
        this.f77516e = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeDataChannel$WxaToNative$CallbackDataToNativeMessage)) {
            return false;
        }
        NativeDataChannel$WxaToNative$CallbackDataToNativeMessage nativeDataChannel$WxaToNative$CallbackDataToNativeMessage = (NativeDataChannel$WxaToNative$CallbackDataToNativeMessage) obj;
        return o.b(this.f77515d, nativeDataChannel$WxaToNative$CallbackDataToNativeMessage.f77515d) && o.b(this.f77516e, nativeDataChannel$WxaToNative$CallbackDataToNativeMessage.f77516e);
    }

    public int hashCode() {
        return (this.f77515d.hashCode() * 31) + this.f77516e.hashCode();
    }

    public String toString() {
        return "CallbackDataToNativeMessage(appId=" + this.f77515d + ", data=" + this.f77516e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f77515d);
        out.writeString(this.f77516e);
    }
}
