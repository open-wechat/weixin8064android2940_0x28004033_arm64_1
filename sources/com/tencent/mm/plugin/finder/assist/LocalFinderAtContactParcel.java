package com.tencent.mm.plugin.finder.assist;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/assist/LocalFinderAtContactParcel;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/finder/assist/e9", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class LocalFinderAtContactParcel implements Parcelable {
    public static final e9 CREATOR = new e9(null);

    /* renamed from: d */
    public String f96496d;

    /* renamed from: e */
    public String f96497e;

    /* renamed from: f */
    public String f96498f;

    /* renamed from: g */
    public byte[] f96499g;

    /* renamed from: h */
    public long f96500h;

    /* renamed from: i */
    public int f96501i;

    /* renamed from: m */
    public int f96502m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f96496d);
        parcel.writeString(this.f96497e);
        parcel.writeString(this.f96498f);
        parcel.writeByteArray(this.f96499g);
        parcel.writeLong(this.f96500h);
        parcel.writeInt(this.f96501i);
        parcel.writeInt(this.f96502m);
    }
}
