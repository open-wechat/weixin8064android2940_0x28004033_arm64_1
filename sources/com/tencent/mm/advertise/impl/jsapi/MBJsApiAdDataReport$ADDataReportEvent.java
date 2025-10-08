package com.tencent.mm.advertise.impl.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/advertise/impl/jsapi/MBJsApiAdDataReport$ADDataReportEvent", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/advertise/impl/jsapi/e", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class MBJsApiAdDataReport$ADDataReportEvent implements Parcelable {
    public static final e CREATOR = new e(null);

    /* renamed from: d */
    public final String f50512d;

    /* renamed from: e */
    public final int f50513e;

    public MBJsApiAdDataReport$ADDataReportEvent(String str, int i16) {
        this.f50512d = str;
        this.f50513e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiAdDataReport$ADDataReportEvent)) {
            return false;
        }
        MBJsApiAdDataReport$ADDataReportEvent mBJsApiAdDataReport$ADDataReportEvent = (MBJsApiAdDataReport$ADDataReportEvent) obj;
        return kotlin.jvm.internal.o.b(this.f50512d, mBJsApiAdDataReport$ADDataReportEvent.f50512d) && this.f50513e == mBJsApiAdDataReport$ADDataReportEvent.f50513e;
    }

    public int hashCode() {
        String str = this.f50512d;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f50513e);
    }

    public String toString() {
        return "ADDataReportEvent(reportStr=" + this.f50512d + ", logId=" + this.f50513e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f50512d);
        parcel.writeInt(this.f50513e);
    }
}
