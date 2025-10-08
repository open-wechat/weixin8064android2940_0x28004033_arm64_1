package com.tencent.mm.plugin.appbrand.jsapi.page;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import j61.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/page/JsApiNavigateToWC$LaunchArgs", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class JsApiNavigateToWC$LaunchArgs implements Parcelable {
    public static final Parcelable.Creator<JsApiNavigateToWC$LaunchArgs> CREATOR = new v();

    /* renamed from: d */
    public final String f77621d;

    /* renamed from: e */
    public final Bundle f77622e;

    /* renamed from: f */
    public final AppBrandInitConfigWC f77623f;

    /* renamed from: g */
    public final Integer f77624g;

    /* renamed from: h */
    public final String f77625h;

    public JsApiNavigateToWC$LaunchArgs(String url, Bundle singlePageUiParams, AppBrandInitConfigWC oldConfig, Integer num, String str) {
        o.g(url, "url");
        o.g(singlePageUiParams, "singlePageUiParams");
        o.g(oldConfig, "oldConfig");
        this.f77621d = url;
        this.f77622e = singlePageUiParams;
        this.f77623f = oldConfig;
        this.f77624g = num;
        this.f77625h = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiNavigateToWC$LaunchArgs)) {
            return false;
        }
        JsApiNavigateToWC$LaunchArgs jsApiNavigateToWC$LaunchArgs = (JsApiNavigateToWC$LaunchArgs) obj;
        return o.b(this.f77621d, jsApiNavigateToWC$LaunchArgs.f77621d) && o.b(this.f77622e, jsApiNavigateToWC$LaunchArgs.f77622e) && o.b(this.f77623f, jsApiNavigateToWC$LaunchArgs.f77623f) && o.b(this.f77624g, jsApiNavigateToWC$LaunchArgs.f77624g) && o.b(this.f77625h, jsApiNavigateToWC$LaunchArgs.f77625h);
    }

    public int hashCode() {
        int iHashCode = ((((this.f77621d.hashCode() * 31) + this.f77622e.hashCode()) * 31) + this.f77623f.hashCode()) * 31;
        Integer num = this.f77624g;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f77625h;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "LaunchArgs(url=" + this.f77621d + ", singlePageUiParams=" + this.f77622e + ", oldConfig=" + this.f77623f + ", scene=" + this.f77624g + ", sceneNote=" + this.f77625h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        int iIntValue;
        o.g(out, "out");
        out.writeString(this.f77621d);
        out.writeBundle(this.f77622e);
        out.writeParcelable(this.f77623f, i16);
        Integer num = this.f77624g;
        if (num == null) {
            iIntValue = 0;
        } else {
            out.writeInt(1);
            iIntValue = num.intValue();
        }
        out.writeInt(iIntValue);
        out.writeString(this.f77625h);
    }
}
