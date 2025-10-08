package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiGetWeAppNewTipsInfo$NewTipInfo", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class JsApiGetWeAppNewTipsInfo$NewTipInfo implements Parcelable {
    public static final Parcelable.Creator<JsApiGetWeAppNewTipsInfo$NewTipInfo> CREATOR = new k6();

    /* renamed from: d */
    public final int f74110d;

    /* renamed from: e */
    public final String f74111e;

    /* renamed from: f */
    public final String f74112f;

    /* renamed from: g */
    public final int f74113g;

    /* renamed from: h */
    public final String f74114h;

    public JsApiGetWeAppNewTipsInfo$NewTipInfo(int i16, String title, String iconUrl, int i17, String uniqueId) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(uniqueId, "uniqueId");
        this.f74110d = i16;
        this.f74111e = title;
        this.f74112f = iconUrl;
        this.f74113g = i17;
        this.f74114h = uniqueId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiGetWeAppNewTipsInfo$NewTipInfo)) {
            return false;
        }
        JsApiGetWeAppNewTipsInfo$NewTipInfo jsApiGetWeAppNewTipsInfo$NewTipInfo = (JsApiGetWeAppNewTipsInfo$NewTipInfo) obj;
        return this.f74110d == jsApiGetWeAppNewTipsInfo$NewTipInfo.f74110d && kotlin.jvm.internal.o.b(this.f74111e, jsApiGetWeAppNewTipsInfo$NewTipInfo.f74111e) && kotlin.jvm.internal.o.b(this.f74112f, jsApiGetWeAppNewTipsInfo$NewTipInfo.f74112f) && this.f74113g == jsApiGetWeAppNewTipsInfo$NewTipInfo.f74113g && kotlin.jvm.internal.o.b(this.f74114h, jsApiGetWeAppNewTipsInfo$NewTipInfo.f74114h);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f74110d) * 31) + this.f74111e.hashCode()) * 31) + this.f74112f.hashCode()) * 31) + Integer.hashCode(this.f74113g)) * 31) + this.f74114h.hashCode();
    }

    public String toString() {
        return "NewTipInfo(showType=" + this.f74110d + ", title=" + this.f74111e + ", iconUrl=" + this.f74112f + ", tipsId=" + this.f74113g + ", uniqueId=" + this.f74114h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f74110d);
        out.writeString(this.f74111e);
        out.writeString(this.f74112f);
        out.writeInt(this.f74113g);
        out.writeString(this.f74114h);
    }
}
