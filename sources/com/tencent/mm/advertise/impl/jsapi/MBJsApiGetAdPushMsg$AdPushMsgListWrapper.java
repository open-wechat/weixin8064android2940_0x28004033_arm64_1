package com.tencent.mm.advertise.impl.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/advertise/impl/jsapi/MBJsApiGetAdPushMsg$AdPushMsgListWrapper", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class MBJsApiGetAdPushMsg$AdPushMsgListWrapper implements Parcelable {
    public static final Parcelable.Creator<MBJsApiGetAdPushMsg$AdPushMsgListWrapper> CREATOR = new p();

    /* renamed from: d */
    public final List f50516d;

    /* renamed from: e */
    public final boolean f50517e;

    public MBJsApiGetAdPushMsg$AdPushMsgListWrapper(List msgDataList, boolean z16) {
        kotlin.jvm.internal.o.g(msgDataList, "msgDataList");
        this.f50516d = msgDataList;
        this.f50517e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiGetAdPushMsg$AdPushMsgListWrapper)) {
            return false;
        }
        MBJsApiGetAdPushMsg$AdPushMsgListWrapper mBJsApiGetAdPushMsg$AdPushMsgListWrapper = (MBJsApiGetAdPushMsg$AdPushMsgListWrapper) obj;
        return kotlin.jvm.internal.o.b(this.f50516d, mBJsApiGetAdPushMsg$AdPushMsgListWrapper.f50516d) && this.f50517e == mBJsApiGetAdPushMsg$AdPushMsgListWrapper.f50517e;
    }

    public int hashCode() {
        return (this.f50516d.hashCode() * 31) + Boolean.hashCode(this.f50517e);
    }

    public String toString() {
        return "AdPushMsgListWrapper(msgDataList=" + this.f50516d + ", status=" + this.f50517e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f50516d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable((Parcelable) it.next(), i16);
        }
        out.writeInt(this.f50517e ? 1 : 0);
    }
}
