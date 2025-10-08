package com.tencent.mm.plugin.account.gatewayreg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.protobuf.g;
import kotlin.Metadata;
import uz0.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/gatewayreg/GateWayRespData;", "Landroid/os/Parcelable;", "CREATOR", "uz0/o", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class GateWayRespData implements Parcelable {
    public static final o CREATOR = new o(null);

    /* renamed from: d */
    public final int f68943d;

    /* renamed from: e */
    public final int f68944e;

    /* renamed from: f */
    public final String f68945f;

    /* renamed from: g */
    public final String f68946g;

    /* renamed from: h */
    public final g f68947h;

    /* renamed from: i */
    public final int f68948i;

    /* renamed from: m */
    public final int f68949m;

    public GateWayRespData(int i16, int i17, String str, String str2, g gVar, int i18, int i19) {
        this.f68943d = i16;
        this.f68944e = i17;
        this.f68945f = str;
        this.f68946g = str2;
        this.f68947h = gVar;
        this.f68948i = i18;
        this.f68949m = i19;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GateWayRespData)) {
            return false;
        }
        GateWayRespData gateWayRespData = (GateWayRespData) obj;
        return this.f68943d == gateWayRespData.f68943d && this.f68944e == gateWayRespData.f68944e && kotlin.jvm.internal.o.b(this.f68945f, gateWayRespData.f68945f) && kotlin.jvm.internal.o.b(this.f68946g, gateWayRespData.f68946g) && kotlin.jvm.internal.o.b(this.f68947h, gateWayRespData.f68947h) && this.f68948i == gateWayRespData.f68948i && this.f68949m == gateWayRespData.f68949m;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f68943d) * 31) + Integer.hashCode(this.f68944e)) * 31;
        String str = this.f68945f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f68946g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        g gVar = this.f68947h;
        return ((((iHashCode3 + (gVar != null ? gVar.hashCode() : 0)) * 31) + Integer.hashCode(this.f68948i)) * 31) + Integer.hashCode(this.f68949m);
    }

    public String toString() {
        return "GateWayRespData(channel=" + this.f68943d + ", channelCarrierType=" + this.f68944e + ", uplinkUrl=" + this.f68945f + ", msgId=" + this.f68946g + ", respSpamInfo=" + this.f68947h + ", reqUrlExpiredTime=" + this.f68948i + ", getMobileExpiredTime=" + this.f68949m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(this.f68943d);
        parcel.writeInt(this.f68944e);
        parcel.writeString(this.f68945f);
        parcel.writeString(this.f68946g);
        parcel.writeInt(this.f68948i);
        parcel.writeInt(this.f68949m);
    }
}
