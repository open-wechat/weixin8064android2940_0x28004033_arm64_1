package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/downloader/model/CloudGameAppInfoWrapper;", "Landroid/os/Parcelable;", "plugin-downloader_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final /* data */ class CloudGameAppInfoWrapper implements Parcelable {
    public static final Parcelable.Creator<CloudGameAppInfoWrapper> CREATOR = new b();

    /* renamed from: d */
    public final String f91569d;

    /* renamed from: e */
    public final String f91570e;

    /* renamed from: f */
    public final String f91571f;

    /* renamed from: g */
    public final int f91572g;

    /* renamed from: h */
    public final CloudGameAppInfo f91573h;

    public CloudGameAppInfoWrapper(String str, String str2, String str3, int i16, CloudGameAppInfo appInfo) {
        kotlin.jvm.internal.o.g(appInfo, "appInfo");
        this.f91569d = str;
        this.f91570e = str2;
        this.f91571f = str3;
        this.f91572g = i16;
        this.f91573h = appInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudGameAppInfoWrapper)) {
            return false;
        }
        CloudGameAppInfoWrapper cloudGameAppInfoWrapper = (CloudGameAppInfoWrapper) obj;
        return kotlin.jvm.internal.o.b(this.f91569d, cloudGameAppInfoWrapper.f91569d) && kotlin.jvm.internal.o.b(this.f91570e, cloudGameAppInfoWrapper.f91570e) && kotlin.jvm.internal.o.b(this.f91571f, cloudGameAppInfoWrapper.f91571f) && this.f91572g == cloudGameAppInfoWrapper.f91572g && kotlin.jvm.internal.o.b(this.f91573h, cloudGameAppInfoWrapper.f91573h);
    }

    public int hashCode() {
        String str = this.f91569d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f91570e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f91571f;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.f91572g)) * 31) + this.f91573h.hashCode();
    }

    public String toString() {
        return "CloudGameAppInfoWrapper(jumpUrl=" + this.f91569d + ", gameId=" + this.f91570e + ", actId=" + this.f91571f + ", scene=" + this.f91572g + ", appInfo=" + this.f91573h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f91569d);
        out.writeString(this.f91570e);
        out.writeString(this.f91571f);
        out.writeInt(this.f91572g);
        this.f91573h.writeToParcel(out, i16);
    }
}
