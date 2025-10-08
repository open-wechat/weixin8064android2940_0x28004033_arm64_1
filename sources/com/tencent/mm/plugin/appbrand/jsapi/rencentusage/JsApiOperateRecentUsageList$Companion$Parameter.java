package com.tencent.mm.plugin.appbrand.jsapi.rencentusage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p61.k;
import p61.m;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/rencentusage/JsApiOperateRecentUsageList$Companion$Parameter", "Landroid/os/Parcelable;", "CREATOR", "p61/m", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class JsApiOperateRecentUsageList$Companion$Parameter implements Parcelable {
    public static final m CREATOR = new m(null);

    /* renamed from: d */
    public final k f77993d;

    /* renamed from: e */
    public final String f77994e;

    /* renamed from: f */
    public final String f77995f;

    /* renamed from: g */
    public final int f77996g;

    public JsApiOperateRecentUsageList$Companion$Parameter(k actionType, String username, String appId, int i16) {
        o.g(actionType, "actionType");
        o.g(username, "username");
        o.g(appId, "appId");
        this.f77993d = actionType;
        this.f77994e = username;
        this.f77995f = appId;
        this.f77996g = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiOperateRecentUsageList$Companion$Parameter)) {
            return false;
        }
        JsApiOperateRecentUsageList$Companion$Parameter jsApiOperateRecentUsageList$Companion$Parameter = (JsApiOperateRecentUsageList$Companion$Parameter) obj;
        return this.f77993d == jsApiOperateRecentUsageList$Companion$Parameter.f77993d && o.b(this.f77994e, jsApiOperateRecentUsageList$Companion$Parameter.f77994e) && o.b(this.f77995f, jsApiOperateRecentUsageList$Companion$Parameter.f77995f) && this.f77996g == jsApiOperateRecentUsageList$Companion$Parameter.f77996g;
    }

    public int hashCode() {
        return (((((this.f77993d.hashCode() * 31) + this.f77994e.hashCode()) * 31) + this.f77995f.hashCode()) * 31) + Integer.hashCode(this.f77996g);
    }

    public String toString() {
        return "Parameter(actionType=" + this.f77993d + ", username=" + this.f77994e + ", appId=" + this.f77995f + ", versionType=" + this.f77996g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f77993d.name());
        parcel.writeString(this.f77994e);
        parcel.writeString(this.f77995f);
        parcel.writeInt(this.f77996g);
    }
}
