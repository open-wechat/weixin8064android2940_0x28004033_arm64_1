package com.tencent.mm.feature.appbrand.support;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap implements Parcelable {
    public static final Parcelable.Creator<AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap> CREATOR = new e();

    /* renamed from: d */
    public final List f61939d;

    public AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap(List processList) {
        kotlin.jvm.internal.o.g(processList, "processList");
        this.f61939d = processList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap) && kotlin.jvm.internal.o.b(this.f61939d, ((AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap) obj).f61939d);
    }

    public int hashCode() {
        return this.f61939d.hashCode();
    }

    public String toString() {
        return "ParcelizedAppProcessListWrap(processList=" + this.f61939d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f61939d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess) it.next()).writeToParcel(out, i16);
        }
    }
}
