package com.tencent.mm.feature.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zx.g0;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCUserTicket", "Landroid/os/Parcelable;", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class SelectContactEcsActionHandler$IPCUserTicket implements Parcelable {
    public static final Parcelable.Creator<SelectContactEcsActionHandler$IPCUserTicket> CREATOR = new g0();

    /* renamed from: d */
    public final String f62202d;

    /* renamed from: e */
    public final String f62203e;

    public SelectContactEcsActionHandler$IPCUserTicket(String userName, String str) {
        o.g(userName, "userName");
        this.f62202d = userName;
        this.f62203e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectContactEcsActionHandler$IPCUserTicket)) {
            return false;
        }
        SelectContactEcsActionHandler$IPCUserTicket selectContactEcsActionHandler$IPCUserTicket = (SelectContactEcsActionHandler$IPCUserTicket) obj;
        return o.b(this.f62202d, selectContactEcsActionHandler$IPCUserTicket.f62202d) && o.b(this.f62203e, selectContactEcsActionHandler$IPCUserTicket.f62203e);
    }

    public int hashCode() {
        int iHashCode = this.f62202d.hashCode() * 31;
        String str = this.f62203e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "IPCUserTicket(userName=" + this.f62202d + ", ticket=" + this.f62203e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f62202d);
        out.writeString(this.f62203e);
    }
}
