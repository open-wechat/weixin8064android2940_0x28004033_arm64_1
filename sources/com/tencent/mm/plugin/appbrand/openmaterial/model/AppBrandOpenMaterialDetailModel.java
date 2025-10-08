package com.tencent.mm.plugin.appbrand.openmaterial.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import ta1.b;

/* loaded from: classes6.dex */
public class AppBrandOpenMaterialDetailModel implements Parcelable {
    public static final Parcelable.Creator<AppBrandOpenMaterialDetailModel> CREATOR = new b();

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandOpenMaterialModel f81213d;

    /* renamed from: e, reason: collision with root package name */
    public final List f81214e;

    /* renamed from: f, reason: collision with root package name */
    public final float f81215f;

    /* renamed from: g, reason: collision with root package name */
    public final String f81216g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f81217h;

    /* renamed from: i, reason: collision with root package name */
    public final String f81218i;

    /* renamed from: m, reason: collision with root package name */
    public final List f81219m;

    public AppBrandOpenMaterialDetailModel(String str, int i16, String str2, String str3, String str4, List list, float f16, String str5, boolean z16, String str6, List list2) {
        this.f81213d = new AppBrandOpenMaterialModel(str, i16, str2, str3, str4);
        this.f81214e = list;
        this.f81215f = f16;
        this.f81216g = str5;
        this.f81217h = z16;
        this.f81218i = str6;
        this.f81219m = list2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = (AppBrandOpenMaterialDetailModel) obj;
        return Float.compare(appBrandOpenMaterialDetailModel.f81215f, this.f81215f) == 0 && this.f81213d.equals(appBrandOpenMaterialDetailModel.f81213d) && this.f81214e.equals(appBrandOpenMaterialDetailModel.f81214e) && this.f81216g.equals(appBrandOpenMaterialDetailModel.f81216g);
    }

    public int hashCode() {
        return Objects.hash(this.f81213d, this.f81214e, Float.valueOf(this.f81215f), this.f81216g);
    }

    public String toString() {
        return "AppBrandOpenMaterialDetailModel{model=" + this.f81213d + ", categories='" + Arrays.toString(this.f81214e.toArray()) + "', score=" + this.f81215f + ", functionDesc='" + this.f81216g + "', needUnstatedPopup='" + this.f81217h + "', materialWording='" + this.f81218i + "', suffixList='" + Arrays.toString(this.f81219m.toArray()) + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        this.f81213d.writeToParcel(parcel, i16);
        parcel.writeStringList(this.f81214e);
        parcel.writeFloat(this.f81215f);
        parcel.writeString(this.f81216g);
        parcel.writeByte(this.f81217h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f81218i);
        parcel.writeStringList(this.f81219m);
    }

    public AppBrandOpenMaterialDetailModel(Parcel parcel) {
        this.f81213d = new AppBrandOpenMaterialModel(parcel);
        ArrayList arrayList = new ArrayList();
        this.f81214e = arrayList;
        parcel.readStringList(arrayList);
        this.f81215f = parcel.readFloat();
        String string = parcel.readString();
        boolean z16 = x8.f182599a;
        this.f81216g = string == null ? "" : string;
        this.f81217h = parcel.readByte() != 0;
        this.f81218i = parcel.readString();
        ArrayList arrayList2 = new ArrayList();
        this.f81219m = arrayList2;
        parcel.readStringList(arrayList2);
    }
}
