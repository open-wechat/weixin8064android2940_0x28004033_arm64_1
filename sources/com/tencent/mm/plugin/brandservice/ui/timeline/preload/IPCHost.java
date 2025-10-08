package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/timeline/preload/IPCHost;", "Landroid/os/Parcelable;", "Lwe0/a;", "CREATOR", "com/tencent/mm/plugin/brandservice/ui/timeline/preload/v", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class IPCHost implements Parcelable, we0.a {
    public static final v CREATOR = new v(null);

    /* renamed from: d */
    public String[] f88813d;

    public IPCHost(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String[] hosts = parcel.createStringArray();
        kotlin.jvm.internal.o.g(hosts, "hosts");
        this.f88813d = hosts;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeStringArray(this.f88813d);
    }
}
