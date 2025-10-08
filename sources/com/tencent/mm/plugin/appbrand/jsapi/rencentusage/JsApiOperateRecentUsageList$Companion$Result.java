package com.tencent.mm.plugin.appbrand.jsapi.rencentusage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import p61.l;
import p61.n;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiOperateRecentUsageList$Companion$Result", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiOperateRecentUsageList$Companion$Result implements Parcelable {
    public static final Parcelable.Creator<JsApiOperateRecentUsageList$Companion$Result> CREATOR = new n();

    /* renamed from: g */
    public static final JsApiOperateRecentUsageList$Companion$Result f77997g = new JsApiOperateRecentUsageList$Companion$Result(true, l.f324591e, null, 4, null);

    /* renamed from: h */
    public static final JsApiOperateRecentUsageList$Companion$Result f77998h = new JsApiOperateRecentUsageList$Companion$Result(false, l.f324592f, null, 4, null);

    /* renamed from: d */
    public final boolean f77999d;

    /* renamed from: e */
    public final l f78000e;

    /* renamed from: f */
    public final String f78001f;

    public JsApiOperateRecentUsageList$Companion$Result(boolean z16, l errorCode, String errorMsg) {
        o.g(errorCode, "errorCode");
        o.g(errorMsg, "errorMsg");
        this.f77999d = z16;
        this.f78000e = errorCode;
        this.f78001f = errorMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiOperateRecentUsageList$Companion$Result)) {
            return false;
        }
        JsApiOperateRecentUsageList$Companion$Result jsApiOperateRecentUsageList$Companion$Result = (JsApiOperateRecentUsageList$Companion$Result) obj;
        return this.f77999d == jsApiOperateRecentUsageList$Companion$Result.f77999d && this.f78000e == jsApiOperateRecentUsageList$Companion$Result.f78000e && o.b(this.f78001f, jsApiOperateRecentUsageList$Companion$Result.f78001f);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f77999d) * 31) + this.f78000e.hashCode()) * 31) + this.f78001f.hashCode();
    }

    public String toString() {
        return "Result(success=" + this.f77999d + ", errorCode=" + this.f78000e + ", errorMsg=" + this.f78001f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeByte(this.f77999d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f78000e.name());
        parcel.writeString(this.f78001f);
    }

    public /* synthetic */ JsApiOperateRecentUsageList$Companion$Result(boolean z16, l lVar, String str, int i16, i iVar) {
        this(z16, lVar, (i16 & 4) != 0 ? "" : str);
    }
}
