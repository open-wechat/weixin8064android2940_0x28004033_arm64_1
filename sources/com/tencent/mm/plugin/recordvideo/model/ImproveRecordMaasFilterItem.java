package com.tencent.mm.plugin.recordvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import hi3.l;
import hi3.n;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/model/ImproveRecordMaasFilterItem;", "Landroid/os/Parcelable;", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class ImproveRecordMaasFilterItem implements Parcelable {
    public static final Parcelable.Creator<ImproveRecordMaasFilterItem> CREATOR = new n();

    /* renamed from: d */
    public final l f146488d;

    /* renamed from: e */
    public final int f146489e;

    /* renamed from: f */
    public final String f146490f;

    /* renamed from: g */
    public final String f146491g;

    /* renamed from: h */
    public final int f146492h;

    /* renamed from: i */
    public final float f146493i;

    public ImproveRecordMaasFilterItem(l rvType, int i16, String filterName, String filterPath, int i17, float f16) {
        o.g(rvType, "rvType");
        o.g(filterName, "filterName");
        o.g(filterPath, "filterPath");
        this.f146488d = rvType;
        this.f146489e = i16;
        this.f146490f = filterName;
        this.f146491g = filterPath;
        this.f146492h = i17;
        this.f146493i = f16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImproveRecordMaasFilterItem)) {
            return false;
        }
        ImproveRecordMaasFilterItem improveRecordMaasFilterItem = (ImproveRecordMaasFilterItem) obj;
        return this.f146488d == improveRecordMaasFilterItem.f146488d && this.f146489e == improveRecordMaasFilterItem.f146489e && o.b(this.f146490f, improveRecordMaasFilterItem.f146490f) && o.b(this.f146491g, improveRecordMaasFilterItem.f146491g) && this.f146492h == improveRecordMaasFilterItem.f146492h && Float.compare(this.f146493i, improveRecordMaasFilterItem.f146493i) == 0;
    }

    public int hashCode() {
        return (((((((((this.f146488d.hashCode() * 31) + Integer.hashCode(this.f146489e)) * 31) + this.f146490f.hashCode()) * 31) + this.f146491g.hashCode()) * 31) + Integer.hashCode(this.f146492h)) * 31) + Float.hashCode(this.f146493i);
    }

    public String toString() {
        return "ImproveRecordMaasFilterItem(rvType=" + this.f146488d + ", filterType=" + this.f146489e + ", filterName=" + this.f146490f + ", filterPath=" + this.f146491g + ", bgColor=" + this.f146492h + ", intensity=" + this.f146493i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f146488d.name());
        out.writeInt(this.f146489e);
        out.writeString(this.f146490f);
        out.writeString(this.f146491g);
        out.writeInt(this.f146492h);
        out.writeFloat(this.f146493i);
    }

    public /* synthetic */ ImproveRecordMaasFilterItem(l lVar, int i16, String str, String str2, int i17, float f16, int i18, i iVar) {
        this((i18 & 1) != 0 ? l.f261950f : lVar, i16, str, str2, i17, (i18 & 32) != 0 ? 1.0f : f16);
    }
}
