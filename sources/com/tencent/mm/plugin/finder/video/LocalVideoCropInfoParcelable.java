package com.tencent.mm.plugin.finder.video;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.h24;
import xm2.ga;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/LocalVideoCropInfoParcelable;", "Landroid/os/Parcelable;", "CREATOR", "xm2/ga", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class LocalVideoCropInfoParcelable implements Parcelable {
    public static final ga CREATOR = new ga(null);

    /* renamed from: d */
    public h24 f122985d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        h24 h24Var = this.f122985d;
        if (h24Var != null) {
            o.d(h24Var);
            byte[] byteArray = h24Var.toByteArray();
            dest.writeInt(byteArray.length);
            dest.writeByteArray(byteArray);
        }
    }
}
