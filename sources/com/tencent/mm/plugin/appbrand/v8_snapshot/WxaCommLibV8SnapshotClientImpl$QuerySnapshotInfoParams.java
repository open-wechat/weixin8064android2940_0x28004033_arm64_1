package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/v8_snapshot/WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams implements Parcelable {
    public static final Parcelable.Creator<WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams> CREATOR = new u1();

    /* renamed from: d */
    public final ICommLibReader f85411d;

    /* renamed from: e */
    public final l3 f85412e;

    public WxaCommLibV8SnapshotClientImpl$QuerySnapshotInfoParams(ICommLibReader reader, l3 category) {
        kotlin.jvm.internal.o.g(reader, "reader");
        kotlin.jvm.internal.o.g(category, "category");
        this.f85411d = reader;
        this.f85412e = category;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeParcelable(this.f85411d, i16);
        l3 l3Var = this.f85412e;
        out.writeString(l3Var != null ? l3Var.f85527d : null);
    }
}
