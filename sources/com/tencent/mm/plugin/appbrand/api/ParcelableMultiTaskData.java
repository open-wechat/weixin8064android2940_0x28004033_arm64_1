package com.tencent.mm.plugin.appbrand.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.extension.c;
import j11.t0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.r30;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/api/ParcelableMultiTaskData;", "Landroid/os/Parcelable;", "CREATOR", "j11/t0", "protocol-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ParcelableMultiTaskData implements Parcelable {
    public static final t0 CREATOR = new t0(null);

    /* renamed from: d */
    public r30 f70639d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        c.d(this.f70639d, dest);
    }
}
