package com.tencent.mm.plugin.setting.model;

import android.os.Parcel;
import android.os.Parcelable;
import lp3.n0;

/* loaded from: classes9.dex */
public class SwitchAccountModel implements Parcelable {
    public static final Parcelable.Creator<SwitchAccountModel> CREATOR = new n0();

    /* renamed from: d */
    public final String f150679d;

    /* renamed from: e */
    public final String f150680e;

    /* renamed from: f */
    public final String f150681f;

    /* renamed from: g */
    public final String f150682g;

    /* renamed from: h */
    public final int f150683h;

    /* renamed from: i */
    public final String f150684i;

    /* renamed from: m */
    public String f150685m;

    public SwitchAccountModel(String str, String str2, String str3, String str4, int i16, String str5, String str6) {
        this.f150679d = str;
        this.f150680e = str2;
        this.f150681f = str3;
        this.f150682g = str4;
        this.f150683h = i16;
        this.f150684i = str5;
        this.f150685m = str6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f150679d);
        parcel.writeString(this.f150680e);
        parcel.writeString(this.f150681f);
        parcel.writeString(this.f150682g);
        parcel.writeInt(this.f150683h);
        parcel.writeString(this.f150684i);
        parcel.writeString(this.f150685m);
    }
}
