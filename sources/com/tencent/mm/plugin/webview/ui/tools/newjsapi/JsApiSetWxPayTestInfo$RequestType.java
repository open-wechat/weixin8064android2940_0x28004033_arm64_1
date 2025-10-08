package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiSetWxPayTestInfo$RequestType", "Landroid/os/Parcelable;", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class JsApiSetWxPayTestInfo$RequestType implements Parcelable {
    public static final Parcelable.Creator<JsApiSetWxPayTestInfo$RequestType> CREATOR = new va();

    /* renamed from: d */
    public final String f175852d;

    /* renamed from: e */
    public final String f175853e;

    /* renamed from: f */
    public final String f175854f;

    public JsApiSetWxPayTestInfo$RequestType(String str, String str2, String str3) {
        this.f175852d = str;
        this.f175853e = str2;
        this.f175854f = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiSetWxPayTestInfo$RequestType)) {
            return false;
        }
        JsApiSetWxPayTestInfo$RequestType jsApiSetWxPayTestInfo$RequestType = (JsApiSetWxPayTestInfo$RequestType) obj;
        return kotlin.jvm.internal.o.b(this.f175852d, jsApiSetWxPayTestInfo$RequestType.f175852d) && kotlin.jvm.internal.o.b(this.f175853e, jsApiSetWxPayTestInfo$RequestType.f175853e) && kotlin.jvm.internal.o.b(this.f175854f, jsApiSetWxPayTestInfo$RequestType.f175854f);
    }

    public int hashCode() {
        String str = this.f175852d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f175853e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f175854f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RequestType(ipLong=" + this.f175852d + ", ipShort=" + this.f175853e + ", ipPay=" + this.f175854f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f175852d);
        out.writeString(this.f175853e);
        out.writeString(this.f175854f);
    }
}
