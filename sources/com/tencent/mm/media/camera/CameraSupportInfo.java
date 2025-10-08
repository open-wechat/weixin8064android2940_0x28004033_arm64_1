package com.tencent.mm.media.camera;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ql0.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/media/camera/CameraSupportInfo;", "Landroid/os/Parcelable;", "CREATOR", "ql0/b", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final /* data */ class CameraSupportInfo implements Parcelable {
    public static final b CREATOR = new b(null);

    /* renamed from: d */
    public String f64848d;

    /* renamed from: e */
    public int f64849e;

    /* renamed from: f */
    public int f64850f;

    /* renamed from: g */
    public String f64851g;

    public CameraSupportInfo(String id6, int i16, int i17, String str) {
        o.g(id6, "id");
        o.g(str, "str");
        this.f64848d = id6;
        this.f64849e = i16;
        this.f64850f = i17;
        this.f64851g = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraSupportInfo)) {
            return false;
        }
        CameraSupportInfo cameraSupportInfo = (CameraSupportInfo) obj;
        return o.b(this.f64848d, cameraSupportInfo.f64848d) && this.f64849e == cameraSupportInfo.f64849e && this.f64850f == cameraSupportInfo.f64850f && o.b(this.f64851g, cameraSupportInfo.f64851g);
    }

    public int hashCode() {
        return (((((this.f64848d.hashCode() * 31) + Integer.hashCode(this.f64849e)) * 31) + Integer.hashCode(this.f64850f)) * 31) + this.f64851g.hashCode();
    }

    public String toString() {
        return "CameraSupportInfo(id=" + this.f64848d + ", lensFacing=" + this.f64849e + ", level=" + this.f64850f + ", str=" + this.f64851g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f64848d);
        parcel.writeInt(this.f64849e);
        parcel.writeInt(this.f64850f);
        parcel.writeString(this.f64851g);
    }

    public /* synthetic */ CameraSupportInfo(String str, int i16, int i17, String str2, int i18, i iVar) {
        this((i18 & 1) != 0 ? "" : str, (i18 & 2) != 0 ? -1 : i16, (i18 & 4) != 0 ? -1 : i17, (i18 & 8) != 0 ? "" : str2);
    }
}
