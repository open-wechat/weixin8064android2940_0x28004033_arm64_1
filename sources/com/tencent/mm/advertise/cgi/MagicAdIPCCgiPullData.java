package com.tencent.mm.advertise.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import fj.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/advertise/cgi/MagicAdIPCCgiPullData;", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class MagicAdIPCCgiPullData implements Parcelable {
    public static final Parcelable.Creator<MagicAdIPCCgiPullData> CREATOR = new i();

    /* renamed from: d */
    public final String f50507d;

    public MagicAdIPCCgiPullData(String posIds) {
        o.g(posIds, "posIds");
        this.f50507d = posIds;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MagicAdIPCCgiPullData) && o.b(this.f50507d, ((MagicAdIPCCgiPullData) obj).f50507d);
    }

    public int hashCode() {
        return this.f50507d.hashCode();
    }

    public String toString() {
        return "MagicAdIPCCgiPullData(posIds=" + this.f50507d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f50507d);
    }
}
