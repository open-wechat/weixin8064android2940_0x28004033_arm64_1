package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet", "Landroid/os/Parcelable;", "plugin-luggage-wechat-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet implements Parcelable {
    public static final Parcelable.Creator<JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet> CREATOR = new g0();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f75457d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75458e;

    /* renamed from: f, reason: collision with root package name */
    public final IPCString f75459f;

    public JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet(boolean z16, String errMsg, IPCString extraData) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        this.f75457d = z16;
        this.f75458e = errMsg;
        this.f75459f = extraData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet)) {
            return false;
        }
        JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet = (JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet) obj;
        return this.f75457d == jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.f75457d && kotlin.jvm.internal.o.b(this.f75458e, jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.f75458e) && kotlin.jvm.internal.o.b(this.f75459f, jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.f75459f);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f75457d) * 31) + this.f75458e.hashCode()) * 31) + this.f75459f.hashCode();
    }

    public String toString() {
        return "IPCBizPublishImageAppBrandRet(isSuc=" + this.f75457d + ", errMsg=" + this.f75458e + ", extraData=" + this.f75459f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f75457d ? 1 : 0);
        out.writeString(this.f75458e);
        out.writeParcelable(this.f75459f, i16);
    }
}
