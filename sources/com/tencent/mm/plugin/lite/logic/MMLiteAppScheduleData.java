package com.tencent.mm.plugin.lite.logic;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class MMLiteAppScheduleData implements Parcelable {
    public static final Parcelable.Creator<MMLiteAppScheduleData> CREATOR = new r2();

    /* renamed from: d */
    public int f135268d;

    /* renamed from: e */
    public int f135269e;

    /* renamed from: f */
    public String f135270f;

    /* renamed from: g */
    public String f135271g;

    /* renamed from: h */
    public boolean f135272h;

    /* renamed from: i */
    public int f135273i;

    /* renamed from: m */
    public long f135274m;

    /* renamed from: n */
    public long f135275n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f135268d);
        parcel.writeInt(this.f135269e);
        parcel.writeString(this.f135270f);
        parcel.writeString(this.f135271g);
        parcel.writeByte(this.f135272h ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f135273i);
        parcel.writeLong(this.f135274m);
        parcel.writeLong(this.f135275n);
    }
}
