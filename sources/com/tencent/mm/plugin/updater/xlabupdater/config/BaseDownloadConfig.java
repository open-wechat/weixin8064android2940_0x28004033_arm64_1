package com.tencent.mm.plugin.updater.xlabupdater.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qa4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/updater/xlabupdater/config/BaseDownloadConfig;", "Landroid/os/Parcelable;", "CREATOR", "qa4/a", "plugin-updater_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class BaseDownloadConfig implements Parcelable {
    public static final a CREATOR = new a(null);

    /* renamed from: d */
    public final String f165448d;

    /* renamed from: e */
    public final String f165449e;

    public BaseDownloadConfig(Parcel parcel) {
        o.g(parcel, "parcel");
        this.f165448d = "";
        this.f165449e = "";
        String string = parcel.readString();
        this.f165448d = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f165449e = string2 != null ? string2 : "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f165448d);
        parcel.writeString(this.f165449e);
    }
}
