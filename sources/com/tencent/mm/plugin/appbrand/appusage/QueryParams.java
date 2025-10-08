package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appusage/QueryParams;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/appusage/k6", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class QueryParams implements Parcelable {
    public static final k6 CREATOR = new k6(null);

    /* renamed from: d */
    public final int f71969d;

    /* renamed from: e */
    public final x5 f71970e;

    /* renamed from: f */
    public final int f71971f;

    public QueryParams(int i16, x5 x5Var, int i17) {
        this.f71969d = i16;
        this.f71970e = x5Var;
        this.f71971f = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f71969d);
        x5 x5Var = this.f71970e;
        dest.writeInt(x5Var != null ? x5Var.ordinal() : -1);
        dest.writeInt(this.f71971f);
    }
}
