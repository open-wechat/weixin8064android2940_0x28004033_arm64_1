package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode$CheckWXAppInfoData", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class JsApiDetectImageCode$CheckWXAppInfoData implements Parcelable {
    public static final Parcelable.Creator<JsApiDetectImageCode$CheckWXAppInfoData> CREATOR = new f();

    /* renamed from: d */
    public final String f78030d;

    /* renamed from: e */
    public final int f78031e;

    /* renamed from: f */
    public final int f78032f;

    public JsApiDetectImageCode$CheckWXAppInfoData(String result, int i16, int i17) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f78030d = result;
        this.f78031e = i16;
        this.f78032f = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiDetectImageCode$CheckWXAppInfoData)) {
            return false;
        }
        JsApiDetectImageCode$CheckWXAppInfoData jsApiDetectImageCode$CheckWXAppInfoData = (JsApiDetectImageCode$CheckWXAppInfoData) obj;
        return kotlin.jvm.internal.o.b(this.f78030d, jsApiDetectImageCode$CheckWXAppInfoData.f78030d) && this.f78031e == jsApiDetectImageCode$CheckWXAppInfoData.f78031e && this.f78032f == jsApiDetectImageCode$CheckWXAppInfoData.f78032f;
    }

    public int hashCode() {
        return (((this.f78030d.hashCode() * 31) + Integer.hashCode(this.f78031e)) * 31) + Integer.hashCode(this.f78032f);
    }

    public String toString() {
        return "CheckWXAppInfoData(result=" + this.f78030d + ", codeType=" + this.f78031e + ", codeVersion=" + this.f78032f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f78030d);
        out.writeInt(this.f78031e);
        out.writeInt(this.f78032f);
    }
}
