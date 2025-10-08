package com.tencent.mm.plugin.appbrand.tipsmsg;

import android.os.Parcel;
import android.os.Parcelable;
import ic1.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/tipsmsg/TipsIPCData;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class TipsIPCData implements Parcelable {
    public static final Parcelable.Creator<TipsIPCData> CREATOR = new i();

    /* renamed from: d */
    public final TipsMsgInfo f84018d;

    /* renamed from: e */
    public final boolean f84019e;

    public TipsIPCData(TipsMsgInfo info, boolean z16) {
        o.g(info, "info");
        this.f84018d = info;
        this.f84019e = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TipsIPCData)) {
            return false;
        }
        TipsIPCData tipsIPCData = (TipsIPCData) obj;
        return o.b(this.f84018d, tipsIPCData.f84018d) && this.f84019e == tipsIPCData.f84019e;
    }

    public int hashCode() {
        return (this.f84018d.hashCode() * 31) + Boolean.hashCode(this.f84019e);
    }

    public String toString() {
        return "TipsIPCData(info=" + this.f84018d + ", isAdd=" + this.f84019e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.f84018d, i16);
        out.writeInt(this.f84019e ? 1 : 0);
    }
}
