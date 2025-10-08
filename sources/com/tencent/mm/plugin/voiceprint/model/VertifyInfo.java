package com.tencent.mm.plugin.voiceprint.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import xc4.r;

/* loaded from: classes15.dex */
public class VertifyInfo implements Parcelable {
    public static final Parcelable.Creator<VertifyInfo> CREATOR = new r();

    /* renamed from: d, reason: collision with root package name */
    public int f166096d;

    /* renamed from: e, reason: collision with root package name */
    public int f166097e;

    /* renamed from: f, reason: collision with root package name */
    public String f166098f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f166099g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f166100h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f166101i = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f166102m = "";

    /* renamed from: n, reason: collision with root package name */
    public boolean f166103n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f166104o = false;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f166096d);
        parcel.writeInt(this.f166097e);
        parcel.writeInt(this.f166100h);
        parcel.writeInt(this.f166101i);
        String str = this.f166098f;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.f166099g;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = this.f166102m;
        parcel.writeString(str3 != null ? str3 : "");
        parcel.writeInt(this.f166103n ? 1 : 0);
        parcel.writeInt(this.f166104o ? 1 : 0);
    }
}
