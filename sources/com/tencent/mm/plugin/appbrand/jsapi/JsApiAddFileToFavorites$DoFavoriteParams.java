package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/JsApiAddFileToFavorites$DoFavoriteParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
final /* data */ class JsApiAddFileToFavorites$DoFavoriteParams implements Parcelable {
    public static final Parcelable.Creator<JsApiAddFileToFavorites$DoFavoriteParams> CREATOR = new b2();

    /* renamed from: d */
    public final String f74075d;

    /* renamed from: e */
    public final String f74076e;

    /* renamed from: f */
    public final String f74077f;

    public JsApiAddFileToFavorites$DoFavoriteParams(String filePath, String str, String str2) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.f74075d = filePath;
        this.f74076e = str;
        this.f74077f = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiAddFileToFavorites$DoFavoriteParams)) {
            return false;
        }
        JsApiAddFileToFavorites$DoFavoriteParams jsApiAddFileToFavorites$DoFavoriteParams = (JsApiAddFileToFavorites$DoFavoriteParams) obj;
        return kotlin.jvm.internal.o.b(this.f74075d, jsApiAddFileToFavorites$DoFavoriteParams.f74075d) && kotlin.jvm.internal.o.b(this.f74076e, jsApiAddFileToFavorites$DoFavoriteParams.f74076e) && kotlin.jvm.internal.o.b(this.f74077f, jsApiAddFileToFavorites$DoFavoriteParams.f74077f);
    }

    public int hashCode() {
        int iHashCode = this.f74075d.hashCode() * 31;
        String str = this.f74076e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f74077f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DoFavoriteParams(filePath=" + this.f74075d + ", fileExt=" + this.f74076e + ", fileName=" + this.f74077f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f74075d);
        out.writeString(this.f74076e);
        out.writeString(this.f74077f);
    }
}
