package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/WxaCommonLibRecordList;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class WxaCommonLibRecordList implements Parcelable {
    public static final Parcelable.Creator<WxaCommonLibRecordList> CREATOR = new w7();

    /* renamed from: d */
    public final List f71027d;

    public WxaCommonLibRecordList(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f71027d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WxaCommonLibRecordList) && kotlin.jvm.internal.o.b(this.f71027d, ((WxaCommonLibRecordList) obj).f71027d);
    }

    public int hashCode() {
        return this.f71027d.hashCode();
    }

    public String toString() {
        return "WxaCommonLibRecordList(list=" + this.f71027d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f71027d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((WxaCommonLibRecord) it.next()).writeToParcel(out, i16);
        }
    }
}
