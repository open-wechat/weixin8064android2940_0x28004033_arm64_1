package com.tencent.mm.udr.api;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import wv4.b;
import wv4.c;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/udr/api/CheckParameterModel;", "Landroid/os/Parcelable;", "udr-common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class CheckParameterModel implements Parcelable {
    public static final Parcelable.Creator<CheckParameterModel> CREATOR = new b();

    /* renamed from: d, reason: collision with root package name */
    public final String f184873d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f184874e;

    /* renamed from: f, reason: collision with root package name */
    public final int f184875f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f184876g;

    public CheckParameterModel(String projectId, ArrayList arrayList, int i16, Map map) {
        o.g(projectId, "projectId");
        this.f184873d = projectId;
        this.f184874e = arrayList;
        this.f184875f = i16;
        this.f184876g = map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckParameterModel)) {
            return false;
        }
        CheckParameterModel checkParameterModel = (CheckParameterModel) obj;
        return o.b(this.f184873d, checkParameterModel.f184873d) && o.b(this.f184874e, checkParameterModel.f184874e) && this.f184875f == checkParameterModel.f184875f && o.b(this.f184876g, checkParameterModel.f184876g);
    }

    public int hashCode() {
        int iHashCode = this.f184873d.hashCode() * 31;
        ArrayList arrayList = this.f184874e;
        int iHashCode2 = (((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + Integer.hashCode(this.f184875f)) * 31;
        Map map = this.f184876g;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        Set setEntrySet;
        StringBuilder sb6 = new StringBuilder("CheckParameterModel(projectId='");
        sb6.append(this.f184873d);
        sb6.append("', nameList=");
        String strE0 = null;
        ArrayList arrayList = this.f184874e;
        sb6.append(arrayList != null ? n0.e0(arrayList, ";", null, null, 0, null, null, 62, null) : null);
        sb6.append(", qos=");
        sb6.append(this.f184875f);
        sb6.append(", paramMap=");
        Map map = this.f184876g;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            strE0 = n0.e0(setEntrySet, null, null, null, 0, null, c.f417636d, 31, null);
        }
        sb6.append(strE0);
        sb6.append(')');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeString(this.f184873d);
        dest.writeList(this.f184874e);
        dest.writeInt(this.f184875f);
        dest.writeMap(this.f184876g);
    }
}
