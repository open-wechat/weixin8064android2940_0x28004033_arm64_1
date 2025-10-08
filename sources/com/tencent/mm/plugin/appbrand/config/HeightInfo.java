package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.g2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HeightInfo;", "Landroid/os/Parcelable;", "CREATOR", "h21/g2", "data-model_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class HeightInfo implements Parcelable {
    public static final g2 CREATOR = new g2(null);

    /* renamed from: d */
    public final int f72971d;

    /* renamed from: e */
    public final int f72972e;

    public HeightInfo(int i16, int i17) {
        this.f72971d = i16;
        this.f72972e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "HeightInfo(currentHeight=" + this.f72971d + ", initialHeight=" + this.f72972e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(this.f72971d);
        parcel.writeInt(this.f72972e);
    }
}
