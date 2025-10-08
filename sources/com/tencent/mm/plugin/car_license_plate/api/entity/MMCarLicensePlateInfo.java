package com.tencent.mm.plugin.car_license_plate.api.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import yl1.a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;", "Landroid/os/Parcelable;", "plugin-car-license-plate_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class MMCarLicensePlateInfo implements Parcelable {
    public static final Parcelable.Creator<MMCarLicensePlateInfo> CREATOR = new a();

    /* renamed from: d */
    public final ArrayList f89234d;

    /* renamed from: e */
    public String f89235e;

    /* renamed from: f */
    public final boolean f89236f;

    /* renamed from: g */
    public final int f89237g;

    public MMCarLicensePlateInfo(ArrayList plateNoList, String defaultPlateNo, boolean z16, int i16) {
        o.g(plateNoList, "plateNoList");
        o.g(defaultPlateNo, "defaultPlateNo");
        this.f89234d = plateNoList;
        this.f89235e = defaultPlateNo;
        this.f89236f = z16;
        this.f89237g = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMCarLicensePlateInfo)) {
            return false;
        }
        MMCarLicensePlateInfo mMCarLicensePlateInfo = (MMCarLicensePlateInfo) obj;
        return o.b(this.f89234d, mMCarLicensePlateInfo.f89234d) && o.b(this.f89235e, mMCarLicensePlateInfo.f89235e) && this.f89236f == mMCarLicensePlateInfo.f89236f && this.f89237g == mMCarLicensePlateInfo.f89237g;
    }

    public int hashCode() {
        return (((((this.f89234d.hashCode() * 31) + this.f89235e.hashCode()) * 31) + Boolean.hashCode(this.f89236f)) * 31) + Integer.hashCode(this.f89237g);
    }

    public String toString() {
        return "MMCarLicensePlateInfo(plateNoList=" + this.f89234d + ", defaultPlateNo=" + this.f89235e + ", isModifyBanned=" + this.f89236f + ", maxCount=" + this.f89237g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeStringList(this.f89234d);
        out.writeString(this.f89235e);
        out.writeInt(this.f89236f ? 1 : 0);
        out.writeInt(this.f89237g);
    }

    public /* synthetic */ MMCarLicensePlateInfo(ArrayList arrayList, String str, boolean z16, int i16, int i17, i iVar) {
        this((i17 & 1) != 0 ? new ArrayList() : arrayList, (i17 & 2) != 0 ? "" : str, (i17 & 4) != 0 ? false : z16, (i17 & 8) != 0 ? Integer.MAX_VALUE : i16);
    }
}
