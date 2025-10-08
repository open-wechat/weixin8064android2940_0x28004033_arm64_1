package com.tencent.mm.plugin.account.gatewayreg;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uz0.p;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/gatewayreg/GetMobileReqData;", "Landroid/os/Parcelable;", "CREATOR", "uz0/p", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class GetMobileReqData implements Parcelable {
    public static final p CREATOR = new p(null);

    /* renamed from: d */
    public final GateWayRespData f68950d;

    /* renamed from: e */
    public final String f68951e;

    public GetMobileReqData(GateWayRespData reqData, String data) {
        o.g(reqData, "reqData");
        o.g(data, "data");
        this.f68950d = reqData;
        this.f68951e = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetMobileReqData)) {
            return false;
        }
        GetMobileReqData getMobileReqData = (GetMobileReqData) obj;
        return o.b(this.f68950d, getMobileReqData.f68950d) && o.b(this.f68951e, getMobileReqData.f68951e);
    }

    public int hashCode() {
        return (this.f68950d.hashCode() * 31) + this.f68951e.hashCode();
    }

    public String toString() {
        return "GetMobileReqData(reqData=" + this.f68950d + ", data=" + this.f68951e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        this.f68950d.writeToParcel(parcel, i16);
        parcel.writeString(this.f68951e);
    }
}
