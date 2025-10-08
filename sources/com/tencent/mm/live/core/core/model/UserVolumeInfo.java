package com.tencent.mm.live.core.core.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vh0.s;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/live/core/core/model/UserVolumeInfo;", "Landroid/os/Parcelable;", "CREATOR", "vh0/s", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class UserVolumeInfo implements Parcelable {
    public static final s CREATOR = new s(null);

    /* renamed from: d */
    public final String f64559d;

    /* renamed from: e */
    public final int f64560e;

    /* renamed from: f */
    public final int f64561f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserVolumeInfo(Parcel parcel) {
        this("", 0, 0);
        o.g(parcel, "parcel");
        String string = parcel.readString();
        this.f64559d = string != null ? string : "";
        this.f64560e = parcel.readInt();
        this.f64561f = parcel.readInt();
    }

    /* renamed from: a, reason: from getter */
    public final String getF64559d() {
        return this.f64559d;
    }

    /* renamed from: b, reason: from getter */
    public final int getF64560e() {
        return this.f64560e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f64559d);
        parcel.writeInt(this.f64560e);
        parcel.writeInt(this.f64561f);
    }

    public UserVolumeInfo(String userId, int i16, int i17) {
        o.g(userId, "userId");
        this.f64559d = userId;
        this.f64560e = i16;
        this.f64561f = i17;
    }
}
