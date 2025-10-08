package com.tencent.mm.plugin.fav.api;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vz1.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/fav/api/DelFavoriteData;", "Landroid/os/Parcelable;", "CREATOR", "vz1/b", "fav-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class DelFavoriteData implements Parcelable {
    public static final b CREATOR = new b(null);

    /* renamed from: d */
    public String f94678d;

    /* renamed from: e */
    public String f94679e;

    /* renamed from: f */
    public String f94680f;

    /* renamed from: g */
    public String f94681g;

    /* renamed from: h */
    public String f94682h;

    /* renamed from: i */
    public String f94683i;

    /* renamed from: m */
    public String f94684m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        String str = this.f94678d;
        if (str == null) {
            o.o("excerptKeys");
            throw null;
        }
        parcel.writeString(str);
        String str2 = this.f94679e;
        if (str2 == null) {
            o.o("pageKey");
            throw null;
        }
        parcel.writeString(str2);
        String str3 = this.f94680f;
        if (str3 == null) {
            o.o("initUrl");
            throw null;
        }
        parcel.writeString(str3);
        String str4 = this.f94681g;
        if (str4 == null) {
            o.o("srcDisplayName");
            throw null;
        }
        parcel.writeString(str4);
        String str5 = this.f94682h;
        if (str5 == null) {
            o.o("itemShowTypeStr");
            throw null;
        }
        parcel.writeString(str5);
        String str6 = this.f94683i;
        if (str6 == null) {
            o.o("srcUserName");
            throw null;
        }
        parcel.writeString(str6);
        String str7 = this.f94684m;
        if (str7 != null) {
            parcel.writeString(str7);
        } else {
            o.o("jsUserName");
            throw null;
        }
    }
}
