package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode$A8KeyRespData", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class JsApiDetectImageCode$A8KeyRespData implements Parcelable {
    public static final Parcelable.Creator<JsApiDetectImageCode$A8KeyRespData> CREATOR = new a();

    /* renamed from: d */
    public final int f78027d;

    /* renamed from: e */
    public final String f78028e;

    public JsApiDetectImageCode$A8KeyRespData(int i16, String respStr) {
        kotlin.jvm.internal.o.g(respStr, "respStr");
        this.f78027d = i16;
        this.f78028e = respStr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiDetectImageCode$A8KeyRespData)) {
            return false;
        }
        JsApiDetectImageCode$A8KeyRespData jsApiDetectImageCode$A8KeyRespData = (JsApiDetectImageCode$A8KeyRespData) obj;
        return this.f78027d == jsApiDetectImageCode$A8KeyRespData.f78027d && kotlin.jvm.internal.o.b(this.f78028e, jsApiDetectImageCode$A8KeyRespData.f78028e);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f78027d) * 31) + this.f78028e.hashCode();
    }

    public String toString() {
        return "A8KeyRespData(actionCode=" + this.f78027d + ", respStr=" + this.f78028e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f78027d);
        out.writeString(this.f78028e);
    }
}
