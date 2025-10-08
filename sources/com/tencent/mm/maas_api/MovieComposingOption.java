package com.tencent.mm.maas_api;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zj0.v0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/maas_api/MovieComposingOption;", "Landroid/os/Parcelable;", "maas-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MovieComposingOption implements Parcelable {
    public static final Parcelable.Creator<MovieComposingOption> CREATOR = new v0();

    /* renamed from: d */
    public final boolean f64646d;

    /* renamed from: e */
    public final boolean f64647e;

    public MovieComposingOption(boolean z16, boolean z17) {
        this.f64646d = z16;
        this.f64647e = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f64646d ? 1 : 0);
        out.writeInt(this.f64647e ? 1 : 0);
    }
}
