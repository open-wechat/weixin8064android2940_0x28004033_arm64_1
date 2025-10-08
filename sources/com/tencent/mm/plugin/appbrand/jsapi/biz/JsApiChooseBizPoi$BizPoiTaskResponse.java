package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiTaskResponse", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiChooseBizPoi$BizPoiTaskResponse implements Parcelable {
    public static final Parcelable.Creator<JsApiChooseBizPoi$BizPoiTaskResponse> CREATOR = new f();

    /* renamed from: d */
    public final Boolean f75448d;

    /* renamed from: e */
    public final Boolean f75449e;

    /* renamed from: f */
    public final String f75450f;

    /* renamed from: g */
    public final String f75451g;

    /* renamed from: h */
    public final String f75452h;

    /* renamed from: i */
    public final Double f75453i;

    /* renamed from: m */
    public final Double f75454m;

    /* renamed from: n */
    public final String f75455n;

    /* renamed from: o */
    public final String f75456o;

    public JsApiChooseBizPoi$BizPoiTaskResponse(Boolean bool, Boolean bool2, String str, String str2, String str3, Double d16, Double d17, String str4, String str5) {
        this.f75448d = bool;
        this.f75449e = bool2;
        this.f75450f = str;
        this.f75451g = str2;
        this.f75452h = str3;
        this.f75453i = d16;
        this.f75454m = d17;
        this.f75455n = str4;
        this.f75456o = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiChooseBizPoi$BizPoiTaskResponse)) {
            return false;
        }
        JsApiChooseBizPoi$BizPoiTaskResponse jsApiChooseBizPoi$BizPoiTaskResponse = (JsApiChooseBizPoi$BizPoiTaskResponse) obj;
        return kotlin.jvm.internal.o.b(this.f75448d, jsApiChooseBizPoi$BizPoiTaskResponse.f75448d) && kotlin.jvm.internal.o.b(this.f75449e, jsApiChooseBizPoi$BizPoiTaskResponse.f75449e) && kotlin.jvm.internal.o.b(this.f75450f, jsApiChooseBizPoi$BizPoiTaskResponse.f75450f) && kotlin.jvm.internal.o.b(this.f75451g, jsApiChooseBizPoi$BizPoiTaskResponse.f75451g) && kotlin.jvm.internal.o.b(this.f75452h, jsApiChooseBizPoi$BizPoiTaskResponse.f75452h) && kotlin.jvm.internal.o.b(this.f75453i, jsApiChooseBizPoi$BizPoiTaskResponse.f75453i) && kotlin.jvm.internal.o.b(this.f75454m, jsApiChooseBizPoi$BizPoiTaskResponse.f75454m) && kotlin.jvm.internal.o.b(this.f75455n, jsApiChooseBizPoi$BizPoiTaskResponse.f75455n) && kotlin.jvm.internal.o.b(this.f75456o, jsApiChooseBizPoi$BizPoiTaskResponse.f75456o);
    }

    public int hashCode() {
        Boolean bool = this.f75448d;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f75449e;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.f75450f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75451g;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75452h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d16 = this.f75453i;
        int iHashCode6 = (iHashCode5 + (d16 == null ? 0 : d16.hashCode())) * 31;
        Double d17 = this.f75454m;
        int iHashCode7 = (iHashCode6 + (d17 == null ? 0 : d17.hashCode())) * 31;
        String str4 = this.f75455n;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f75456o;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "BizPoiTaskResponse(isUserCancel=" + this.f75448d + ", ignorePoiSelect=" + this.f75449e + ", poiId=" + this.f75450f + ", name=" + this.f75451g + ", address=" + this.f75452h + ", latitude=" + this.f75453i + ", longitude=" + this.f75454m + ", districtId=" + this.f75455n + ", content=" + this.f75456o + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        Boolean bool = this.f75448d;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.f75449e;
        if (bool2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        out.writeString(this.f75450f);
        out.writeString(this.f75451g);
        out.writeString(this.f75452h);
        Double d16 = this.f75453i;
        if (d16 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeDouble(d16.doubleValue());
        }
        Double d17 = this.f75454m;
        if (d17 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeDouble(d17.doubleValue());
        }
        out.writeString(this.f75455n);
        out.writeString(this.f75456o);
    }
}
