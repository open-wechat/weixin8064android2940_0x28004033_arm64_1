package com.tencent.mm.plugin.fav.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vz1.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/fav/api/DoFavoriteData;", "Landroid/os/Parcelable;", "CREATOR", "vz1/c", "fav-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class DoFavoriteData implements Parcelable {
    public static final c CREATOR = new c(null);

    /* renamed from: d */
    public String f94685d;

    /* renamed from: e */
    public String f94686e;

    /* renamed from: f */
    public String f94687f;

    /* renamed from: g */
    public String f94688g;

    /* renamed from: h */
    public String f94689h;

    /* renamed from: i */
    public String f94690i;

    /* renamed from: m */
    public String f94691m;

    /* renamed from: n */
    public String f94692n;

    /* renamed from: o */
    public String f94693o;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        String str = this.f94685d;
        if (str == null) {
            o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        parcel.writeString(str);
        String str2 = this.f94686e;
        if (str2 == null) {
            o.o("excerptJson");
            throw null;
        }
        parcel.writeString(str2);
        String str3 = this.f94687f;
        if (str3 == null) {
            o.o("cover");
            throw null;
        }
        parcel.writeString(str3);
        String str4 = this.f94688g;
        if (str4 == null) {
            o.o("initUrl");
            throw null;
        }
        parcel.writeString(str4);
        String str5 = this.f94689h;
        if (str5 == null) {
            o.o("pageKey");
            throw null;
        }
        parcel.writeString(str5);
        String str6 = this.f94690i;
        if (str6 == null) {
            o.o("displayName");
            throw null;
        }
        parcel.writeString(str6);
        String str7 = this.f94691m;
        if (str7 == null) {
            o.o("itemShowTypeStr");
            throw null;
        }
        parcel.writeString(str7);
        String str8 = this.f94692n;
        if (str8 == null) {
            o.o("srcUserName");
            throw null;
        }
        parcel.writeString(str8);
        String str9 = this.f94693o;
        if (str9 != null) {
            parcel.writeString(str9);
        } else {
            o.o("jsUserName");
            throw null;
        }
    }
}
