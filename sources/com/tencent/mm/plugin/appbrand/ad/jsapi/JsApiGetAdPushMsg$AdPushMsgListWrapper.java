package com.tencent.mm.plugin.appbrand.ad.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/ad/jsapi/JsApiGetAdPushMsg$AdPushMsgListWrapper", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class JsApiGetAdPushMsg$AdPushMsgListWrapper implements Parcelable {
    public static final Parcelable.Creator<JsApiGetAdPushMsg$AdPushMsgListWrapper> CREATOR = new o();

    /* renamed from: d */
    public final List f70578d;

    /* renamed from: e */
    public final boolean f70579e;

    public JsApiGetAdPushMsg$AdPushMsgListWrapper(List msgDataList, boolean z16) {
        kotlin.jvm.internal.o.g(msgDataList, "msgDataList");
        this.f70578d = msgDataList;
        this.f70579e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsApiGetAdPushMsg$AdPushMsgListWrapper)) {
            return false;
        }
        JsApiGetAdPushMsg$AdPushMsgListWrapper jsApiGetAdPushMsg$AdPushMsgListWrapper = (JsApiGetAdPushMsg$AdPushMsgListWrapper) obj;
        return kotlin.jvm.internal.o.b(this.f70578d, jsApiGetAdPushMsg$AdPushMsgListWrapper.f70578d) && this.f70579e == jsApiGetAdPushMsg$AdPushMsgListWrapper.f70579e;
    }

    public int hashCode() {
        return (this.f70578d.hashCode() * 31) + Boolean.hashCode(this.f70579e);
    }

    public String toString() {
        return "AdPushMsgListWrapper(msgDataList=" + this.f70578d + ", status=" + this.f70579e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f70578d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable((Parcelable) it.next(), i16);
        }
        out.writeInt(this.f70579e ? 1 : 0);
    }
}
