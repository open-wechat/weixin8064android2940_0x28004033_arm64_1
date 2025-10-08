package com.tencent.mm.advertise.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import dj.e0;
import fj.j;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/advertise/cgi/MagicAdIPCCgiReportData;", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class MagicAdIPCCgiReportData implements Parcelable {
    public static final Parcelable.Creator<MagicAdIPCCgiReportData> CREATOR = new j();

    /* renamed from: d */
    public final e0 f50508d;

    /* renamed from: e */
    public final String f50509e;

    /* renamed from: f */
    public final byte[] f50510f;

    /* renamed from: g */
    public final Integer f50511g;

    public MagicAdIPCCgiReportData(e0 reportType, String aid, byte[] adsInfo, Integer num) {
        o.g(reportType, "reportType");
        o.g(aid, "aid");
        o.g(adsInfo, "adsInfo");
        this.f50508d = reportType;
        this.f50509e = aid;
        this.f50510f = adsInfo;
        this.f50511g = num;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(MagicAdIPCCgiReportData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData");
        MagicAdIPCCgiReportData magicAdIPCCgiReportData = (MagicAdIPCCgiReportData) obj;
        return this.f50508d == magicAdIPCCgiReportData.f50508d && o.b(this.f50509e, magicAdIPCCgiReportData.f50509e) && Arrays.equals(this.f50510f, magicAdIPCCgiReportData.f50510f) && o.b(this.f50511g, magicAdIPCCgiReportData.f50511g);
    }

    public int hashCode() {
        int iHashCode = ((((this.f50508d.hashCode() * 31) + this.f50509e.hashCode()) * 31) + Arrays.hashCode(this.f50510f)) * 31;
        Integer num = this.f50511g;
        return iHashCode + (num != null ? num.intValue() : 0);
    }

    public String toString() {
        return "MagicAdIPCCgiReportData(reportType=" + this.f50508d + ", aid=" + this.f50509e + ", adsInfo=" + Arrays.toString(this.f50510f) + ", rejectReason=" + this.f50511g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        int iIntValue;
        o.g(out, "out");
        out.writeString(this.f50508d.name());
        out.writeString(this.f50509e);
        out.writeByteArray(this.f50510f);
        Integer num = this.f50511g;
        if (num == null) {
            iIntValue = 0;
        } else {
            out.writeInt(1);
            iIntValue = num.intValue();
        }
        out.writeInt(iIntValue);
    }
}
