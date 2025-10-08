package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/contact/JsApiUpdateAppContact$UpdateWxaAttrsTaskParam", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiUpdateAppContact$UpdateWxaAttrsTaskParam implements Parcelable {
    public static final Parcelable.Creator<JsApiUpdateAppContact$UpdateWxaAttrsTaskParam> CREATOR = new s0();

    /* renamed from: d */
    public final String f75774d;

    /* renamed from: e */
    public final String f75775e;

    /* renamed from: f */
    public final boolean f75776f;

    public JsApiUpdateAppContact$UpdateWxaAttrsTaskParam(String str, String str2, boolean z16) {
        this.f75774d = str;
        this.f75775e = str2;
        this.f75776f = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiUpdateAppContact$UpdateWxaAttrsTaskParam)) {
            return false;
        }
        JsApiUpdateAppContact$UpdateWxaAttrsTaskParam jsApiUpdateAppContact$UpdateWxaAttrsTaskParam = (JsApiUpdateAppContact$UpdateWxaAttrsTaskParam) obj;
        return kotlin.jvm.internal.o.b(this.f75774d, jsApiUpdateAppContact$UpdateWxaAttrsTaskParam.f75774d) && kotlin.jvm.internal.o.b(this.f75775e, jsApiUpdateAppContact$UpdateWxaAttrsTaskParam.f75775e) && this.f75776f == jsApiUpdateAppContact$UpdateWxaAttrsTaskParam.f75776f;
    }

    public int hashCode() {
        String str = this.f75774d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f75775e;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f75776f);
    }

    public String toString() {
        return "UpdateWxaAttrsTaskParam(appId=" + this.f75774d + ", username=" + this.f75775e + ", isByAppId=" + this.f75776f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f75774d);
        out.writeString(this.f75775e);
        out.writeInt(this.f75776f ? 1 : 0);
    }
}
