package com.tencent.mm.plugin.appbrand.openmaterial.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ta1.a;

/* loaded from: classes6.dex */
public class AppBrandOpenMaterialCollection implements Parcelable {
    public static final Parcelable.Creator<AppBrandOpenMaterialCollection> CREATOR = new a();

    /* renamed from: d */
    public final MaterialModel f81207d;

    /* renamed from: e */
    public final MultiSelectMaterialModel f81208e;

    /* renamed from: f */
    public final List f81209f;

    /* renamed from: g */
    public final List f81210g;

    /* renamed from: h */
    public long f81211h;

    /* renamed from: i */
    public String f81212i;

    public AppBrandOpenMaterialCollection(MaterialModel materialModel, List list, List list2) {
        this.f81207d = materialModel;
        this.f81208e = new MultiSelectMaterialModel(new ArrayList());
        this.f81209f = new ArrayList(list);
        this.f81210g = new ArrayList(list2);
    }

    public static AppBrandOpenMaterialCollection a(MaterialModel materialModel) {
        return new AppBrandOpenMaterialCollection(materialModel, Collections.emptyList(), Collections.emptyList());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppBrandOpenMaterialCollection{cacheTime=" + this.f81211h + ",materialModel=" + this.f81207d + ", appBrandOpenMaterialModels=" + Arrays.toString(this.f81209f.toArray()) + ", appBrandOpenMaterialDetailModels=" + Arrays.toString(this.f81210g.toArray()) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f81207d, i16);
        parcel.writeTypedList(this.f81209f);
        parcel.writeTypedList(this.f81210g);
        parcel.writeParcelable(this.f81208e, i16);
        parcel.writeLong(this.f81211h);
        parcel.writeString(this.f81212i);
    }

    public AppBrandOpenMaterialCollection(Parcel parcel) {
        MaterialModel materialModel = (MaterialModel) parcel.readParcelable(MaterialModel.class.getClassLoader());
        this.f81207d = materialModel == null ? new MaterialModel("", "", "") : materialModel;
        List listCreateTypedArrayList = parcel.createTypedArrayList(AppBrandOpenMaterialModel.CREATOR);
        this.f81209f = listCreateTypedArrayList == null ? Collections.emptyList() : listCreateTypedArrayList;
        List listCreateTypedArrayList2 = parcel.createTypedArrayList(AppBrandOpenMaterialDetailModel.CREATOR);
        this.f81210g = listCreateTypedArrayList2 == null ? Collections.emptyList() : listCreateTypedArrayList2;
        this.f81208e = (MultiSelectMaterialModel) parcel.readParcelable(MultiSelectMaterialModel.class.getClassLoader());
        this.f81211h = parcel.readLong();
        this.f81212i = parcel.readString();
    }
}
