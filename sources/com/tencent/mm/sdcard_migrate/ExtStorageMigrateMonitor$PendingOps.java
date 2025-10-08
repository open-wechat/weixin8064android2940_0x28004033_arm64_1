package com.tencent.mm.sdcard_migrate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
class ExtStorageMigrateMonitor$PendingOps implements Parcelable {
    public static final Parcelable.Creator<ExtStorageMigrateMonitor$PendingOps> CREATOR = new d();

    /* renamed from: d */
    public final List f181855d = Collections.synchronizedList(new ArrayList(16));

    /* renamed from: e */
    public final List f181856e = Collections.synchronizedList(new ArrayList(32));

    public ExtStorageMigrateMonitor$PendingOps(a aVar) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(-33554431);
        List<e> list = this.f181855d;
        parcel.writeInt(list.size());
        for (e eVar : list) {
            parcel.writeLong(eVar.f181857a);
            parcel.writeLong(eVar.f181858b);
            parcel.writeLong(eVar.f181859c);
        }
        List<f> list2 = this.f181856e;
        parcel.writeInt(list2.size());
        for (f fVar : list2) {
            parcel.writeInt(fVar.f181860a);
            parcel.writeString(fVar.f181861b);
            parcel.writeString(fVar.f181862c);
        }
    }
}
