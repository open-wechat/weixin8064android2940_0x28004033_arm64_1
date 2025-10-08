package com.tencent.mm.plugin.finder.live.model.guide;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wb2.e;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/finder/live/model/guide/VisitorGuideLogic$MMKVObject", "Landroid/os/Parcelable;", "CREATOR", "wb2/e", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class VisitorGuideLogic$MMKVObject implements Parcelable {
    public static final e CREATOR = new e(null);

    /* renamed from: d */
    public long f105859d;

    /* renamed from: e */
    public int f105860e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        try {
            parcel.writeLong(this.f105859d);
            parcel.writeInt(this.f105860e);
        } catch (RuntimeException unused) {
        }
    }
}
