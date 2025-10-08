package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/fakenative/JsApiRemoveSplashScreenshot$RemoveParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final /* data */ class JsApiRemoveSplashScreenshot$RemoveParams implements Parcelable {
    public static final Parcelable.Creator<JsApiRemoveSplashScreenshot$RemoveParams> CREATOR = new n();

    /* renamed from: d */
    public final String f76113d;

    /* renamed from: e */
    public final int f76114e;

    public JsApiRemoveSplashScreenshot$RemoveParams(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f76113d = appId;
        this.f76114e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiRemoveSplashScreenshot$RemoveParams)) {
            return false;
        }
        JsApiRemoveSplashScreenshot$RemoveParams jsApiRemoveSplashScreenshot$RemoveParams = (JsApiRemoveSplashScreenshot$RemoveParams) obj;
        return kotlin.jvm.internal.o.b(this.f76113d, jsApiRemoveSplashScreenshot$RemoveParams.f76113d) && this.f76114e == jsApiRemoveSplashScreenshot$RemoveParams.f76114e;
    }

    public int hashCode() {
        return (this.f76113d.hashCode() * 31) + Integer.hashCode(this.f76114e);
    }

    public String toString() {
        return "RemoveParams(appId=" + this.f76113d + ", versionType=" + this.f76114e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f76113d);
        out.writeInt(this.f76114e);
    }
}
