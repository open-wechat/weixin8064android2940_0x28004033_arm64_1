package com.tencent.mm.plugin.wepkg.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class WePkgDiffInfo implements Parcelable {
    public static final Parcelable.Creator<WePkgDiffInfo> CREATOR = new n();

    /* renamed from: d */
    public String f178119d;

    /* renamed from: e */
    public String f178120e;

    /* renamed from: f */
    public String f178121f;

    /* renamed from: g */
    public String f178122g;

    /* renamed from: h */
    public String f178123h;

    /* renamed from: i */
    public String f178124i;

    /* renamed from: m */
    public int f178125m;

    /* renamed from: n */
    public int f178126n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178119d);
        parcel.writeString(this.f178120e);
        parcel.writeString(this.f178121f);
        parcel.writeString(this.f178122g);
        parcel.writeString(this.f178123h);
        parcel.writeString(this.f178124i);
        parcel.writeInt(this.f178125m);
        parcel.writeInt(this.f178126n);
    }
}
