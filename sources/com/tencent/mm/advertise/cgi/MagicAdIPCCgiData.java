package com.tencent.mm.advertise.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import fj.f;
import fj.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/advertise/cgi/MagicAdIPCCgiData;", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class MagicAdIPCCgiData implements Parcelable {
    public static final Parcelable.Creator<MagicAdIPCCgiData> CREATOR = new h();

    /* renamed from: d */
    public final f f50504d;

    /* renamed from: e */
    public final MagicAdIPCCgiPullData f50505e;

    /* renamed from: f */
    public final MagicAdIPCCgiReportData f50506f;

    public MagicAdIPCCgiData(f action, MagicAdIPCCgiPullData magicAdIPCCgiPullData, MagicAdIPCCgiReportData magicAdIPCCgiReportData) {
        o.g(action, "action");
        this.f50504d = action;
        this.f50505e = magicAdIPCCgiPullData;
        this.f50506f = magicAdIPCCgiReportData;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagicAdIPCCgiData)) {
            return false;
        }
        MagicAdIPCCgiData magicAdIPCCgiData = (MagicAdIPCCgiData) obj;
        return this.f50504d == magicAdIPCCgiData.f50504d && o.b(this.f50505e, magicAdIPCCgiData.f50505e) && o.b(this.f50506f, magicAdIPCCgiData.f50506f);
    }

    public int hashCode() {
        int iHashCode = this.f50504d.hashCode() * 31;
        MagicAdIPCCgiPullData magicAdIPCCgiPullData = this.f50505e;
        int iHashCode2 = (iHashCode + (magicAdIPCCgiPullData == null ? 0 : magicAdIPCCgiPullData.hashCode())) * 31;
        MagicAdIPCCgiReportData magicAdIPCCgiReportData = this.f50506f;
        return iHashCode2 + (magicAdIPCCgiReportData != null ? magicAdIPCCgiReportData.hashCode() : 0);
    }

    public String toString() {
        return "MagicAdIPCCgiData(action=" + this.f50504d + ", pullData=" + this.f50505e + ", reportData=" + this.f50506f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f50504d.name());
        MagicAdIPCCgiPullData magicAdIPCCgiPullData = this.f50505e;
        if (magicAdIPCCgiPullData == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            magicAdIPCCgiPullData.writeToParcel(out, i16);
        }
        MagicAdIPCCgiReportData magicAdIPCCgiReportData = this.f50506f;
        if (magicAdIPCCgiReportData == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            magicAdIPCCgiReportData.writeToParcel(out, i16);
        }
    }

    public /* synthetic */ MagicAdIPCCgiData(f fVar, MagicAdIPCCgiPullData magicAdIPCCgiPullData, MagicAdIPCCgiReportData magicAdIPCCgiReportData, int i16, i iVar) {
        this(fVar, (i16 & 2) != 0 ? null : magicAdIPCCgiPullData, (i16 & 4) != 0 ? null : magicAdIPCCgiReportData);
    }
}
