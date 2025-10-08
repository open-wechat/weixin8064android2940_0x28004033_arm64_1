package com.tencent.mm.advertise.impl.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/advertise/impl/jsapi/MBJsApiGetAdPushMsg$RequestType", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class MBJsApiGetAdPushMsg$RequestType implements Parcelable {
    public static final Parcelable.Creator<MBJsApiGetAdPushMsg$RequestType> CREATOR = new r();

    /* renamed from: d */
    public final String f50518d;

    /* renamed from: e */
    public final String f50519e;

    public MBJsApiGetAdPushMsg$RequestType(String slotid, String bizName) {
        kotlin.jvm.internal.o.g(slotid, "slotid");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        this.f50518d = slotid;
        this.f50519e = bizName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiGetAdPushMsg$RequestType)) {
            return false;
        }
        MBJsApiGetAdPushMsg$RequestType mBJsApiGetAdPushMsg$RequestType = (MBJsApiGetAdPushMsg$RequestType) obj;
        return kotlin.jvm.internal.o.b(this.f50518d, mBJsApiGetAdPushMsg$RequestType.f50518d) && kotlin.jvm.internal.o.b(this.f50519e, mBJsApiGetAdPushMsg$RequestType.f50519e);
    }

    public int hashCode() {
        return (this.f50518d.hashCode() * 31) + this.f50519e.hashCode();
    }

    public String toString() {
        return "RequestType(slotid=" + this.f50518d + ", bizName=" + this.f50519e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f50518d);
        out.writeString(this.f50519e);
    }
}
