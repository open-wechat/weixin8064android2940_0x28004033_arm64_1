package com.tencent.mm.plugin.account.gatewayreg;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uz0.q;
import wq4.gc4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/gatewayreg/GetMobileRespData;", "Landroid/os/Parcelable;", "CREATOR", "uz0/q", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class GetMobileRespData implements Parcelable {
    public static final q CREATOR = new q(null);

    /* renamed from: d */
    public final GetMobileReqData f68952d;

    /* renamed from: e */
    public final gc4 f68953e;

    /* renamed from: f */
    public final String f68954f;

    /* renamed from: g */
    public final boolean f68955g;

    public GetMobileRespData(GetMobileReqData reqData, gc4 gc4Var, String msgId, boolean z16) {
        o.g(reqData, "reqData");
        o.g(msgId, "msgId");
        this.f68952d = reqData;
        this.f68953e = gc4Var;
        this.f68954f = msgId;
        this.f68955g = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetMobileRespData)) {
            return false;
        }
        GetMobileRespData getMobileRespData = (GetMobileRespData) obj;
        return o.b(this.f68952d, getMobileRespData.f68952d) && o.b(this.f68953e, getMobileRespData.f68953e) && o.b(this.f68954f, getMobileRespData.f68954f) && this.f68955g == getMobileRespData.f68955g;
    }

    public int hashCode() {
        int iHashCode = this.f68952d.hashCode() * 31;
        gc4 gc4Var = this.f68953e;
        return ((((iHashCode + (gc4Var == null ? 0 : gc4Var.hashCode())) * 31) + this.f68954f.hashCode()) * 31) + Boolean.hashCode(this.f68955g);
    }

    public String toString() {
        return "GetMobileRespData(reqData=" + this.f68952d + ", mobileInfo=" + this.f68953e + ", msgId=" + this.f68954f + ", canRetry=" + this.f68955g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        String string;
        o.g(parcel, "parcel");
        this.f68952d.writeToParcel(parcel, i16);
        gc4 gc4Var = this.f68953e;
        if (gc4Var == null || (string = gc4Var.toJSON().toString()) == null) {
            string = "";
        }
        parcel.writeString(string);
        parcel.writeString(this.f68954f);
        parcel.writeInt(this.f68955g ? 1 : 0);
    }
}
