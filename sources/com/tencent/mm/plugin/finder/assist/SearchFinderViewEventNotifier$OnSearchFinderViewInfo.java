package com.tencent.mm.plugin.finder.assist;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/finder/assist/SearchFinderViewEventNotifier$OnSearchFinderViewInfo", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/finder/assist/o9", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SearchFinderViewEventNotifier$OnSearchFinderViewInfo implements Parcelable {
    public static final o9 CREATOR = new o9(null);

    /* renamed from: d */
    public String f96503d;

    /* renamed from: e */
    public String f96504e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f96503d);
        parcel.writeString(this.f96504e);
    }
}
