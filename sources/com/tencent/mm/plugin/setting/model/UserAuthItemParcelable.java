package com.tencent.mm.plugin.setting.model;

import android.os.Parcel;
import android.os.Parcelable;
import lp3.y0;

/* loaded from: classes4.dex */
public class UserAuthItemParcelable implements Parcelable {
    public static final Parcelable.Creator<UserAuthItemParcelable> CREATOR = new y0();

    /* renamed from: d */
    public String f150686d;

    /* renamed from: e */
    public String f150687e;

    /* renamed from: f */
    public int f150688f;

    /* renamed from: g */
    public int f150689g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f150686d);
        parcel.writeString(this.f150687e);
        parcel.writeInt(this.f150688f);
        parcel.writeInt(this.f150689g);
    }
}
