package com.tencent.mm.advertise.impl.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/advertise/impl/jsapi/MBJsApiClearAdPushMsg$RequestType", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class MBJsApiClearAdPushMsg$RequestType implements Parcelable {
    public static final Parcelable.Creator<MBJsApiClearAdPushMsg$RequestType> CREATOR = new j();

    /* renamed from: d */
    public final String f50514d;

    /* renamed from: e */
    public final String f50515e;

    public MBJsApiClearAdPushMsg$RequestType(String slotid, String bizName) {
        kotlin.jvm.internal.o.g(slotid, "slotid");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        this.f50514d = slotid;
        this.f50515e = bizName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiClearAdPushMsg$RequestType)) {
            return false;
        }
        MBJsApiClearAdPushMsg$RequestType mBJsApiClearAdPushMsg$RequestType = (MBJsApiClearAdPushMsg$RequestType) obj;
        return kotlin.jvm.internal.o.b(this.f50514d, mBJsApiClearAdPushMsg$RequestType.f50514d) && kotlin.jvm.internal.o.b(this.f50515e, mBJsApiClearAdPushMsg$RequestType.f50515e);
    }

    public int hashCode() {
        return (this.f50514d.hashCode() * 31) + this.f50515e.hashCode();
    }

    public String toString() {
        return "RequestType(slotid=" + this.f50514d + ", bizName=" + this.f50515e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f50514d);
        out.writeString(this.f50515e);
    }
}
