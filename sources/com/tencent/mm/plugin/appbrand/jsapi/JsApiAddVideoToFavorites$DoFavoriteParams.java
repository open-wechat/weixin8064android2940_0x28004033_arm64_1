package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiAddVideoToFavorites$DoFavoriteParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final /* data */ class JsApiAddVideoToFavorites$DoFavoriteParams implements Parcelable {
    public static final Parcelable.Creator<JsApiAddVideoToFavorites$DoFavoriteParams> CREATOR = new g3();

    /* renamed from: d */
    public final String f74099d;

    /* renamed from: e */
    public final String f74100e;

    public JsApiAddVideoToFavorites$DoFavoriteParams(String videoPath, String str) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.f74099d = videoPath;
        this.f74100e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiAddVideoToFavorites$DoFavoriteParams)) {
            return false;
        }
        JsApiAddVideoToFavorites$DoFavoriteParams jsApiAddVideoToFavorites$DoFavoriteParams = (JsApiAddVideoToFavorites$DoFavoriteParams) obj;
        return kotlin.jvm.internal.o.b(this.f74099d, jsApiAddVideoToFavorites$DoFavoriteParams.f74099d) && kotlin.jvm.internal.o.b(this.f74100e, jsApiAddVideoToFavorites$DoFavoriteParams.f74100e);
    }

    public int hashCode() {
        int iHashCode = this.f74099d.hashCode() * 31;
        String str = this.f74100e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "DoFavoriteParams(videoPath=" + this.f74099d + ", thumbPath=" + this.f74100e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f74099d);
        out.writeString(this.f74100e);
    }
}
