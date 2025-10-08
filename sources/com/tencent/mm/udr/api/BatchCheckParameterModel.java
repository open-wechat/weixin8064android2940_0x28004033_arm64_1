package com.tencent.mm.udr.api;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wv4.a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/udr/api/BatchCheckParameterModel;", "Landroid/os/Parcelable;", "udr-common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class BatchCheckParameterModel implements Parcelable {
    public static final Parcelable.Creator<BatchCheckParameterModel> CREATOR = new a();

    /* renamed from: d */
    public final ArrayList f184869d;

    /* renamed from: e */
    public final Map f184870e;

    /* renamed from: f */
    public final int f184871f;

    /* renamed from: g */
    public final Map f184872g;

    public BatchCheckParameterModel(ArrayList projectIdList, Map map, int i16, Map map2) {
        o.g(projectIdList, "projectIdList");
        this.f184869d = projectIdList;
        this.f184870e = map;
        this.f184871f = i16;
        this.f184872g = map2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchCheckParameterModel)) {
            return false;
        }
        BatchCheckParameterModel batchCheckParameterModel = (BatchCheckParameterModel) obj;
        return o.b(this.f184869d, batchCheckParameterModel.f184869d) && o.b(this.f184870e, batchCheckParameterModel.f184870e) && this.f184871f == batchCheckParameterModel.f184871f && o.b(this.f184872g, batchCheckParameterModel.f184872g);
    }

    public int hashCode() {
        int iHashCode = this.f184869d.hashCode() * 31;
        Map map = this.f184870e;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + Integer.hashCode(this.f184871f)) * 31;
        Map map2 = this.f184872g;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "BatchCheckParameterModel(projectIdList=" + this.f184869d + ", nameMap=" + this.f184870e + ", qos=" + this.f184871f + ", paramMap=" + this.f184872g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeList(this.f184869d);
        dest.writeMap(this.f184870e);
        dest.writeInt(this.f184871f);
        dest.writeMap(this.f184872g);
    }
}
