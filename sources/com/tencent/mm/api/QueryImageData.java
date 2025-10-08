package com.tencent.mm.api;

import android.os.Parcel;
import android.os.Parcelable;
import vj.s9;

/* loaded from: classes4.dex */
public class QueryImageData implements Parcelable {
    public static final Parcelable.Creator<QueryImageData> CREATOR = new s9();

    /* renamed from: d */
    public final long f50555d;

    /* renamed from: e */
    public final long f50556e;

    /* renamed from: f */
    public final String f50557f;

    /* renamed from: g */
    public final String f50558g;

    /* renamed from: h */
    public String f50559h;

    /* renamed from: i */
    public String f50560i;

    /* renamed from: m */
    public String f50561m;

    /* renamed from: n */
    public final String f50562n;

    public QueryImageData(Parcel parcel) {
        this.f50559h = "";
        this.f50560i = "";
        this.f50561m = "";
        this.f50562n = "";
        this.f50555d = parcel.readLong();
        this.f50556e = parcel.readLong();
        this.f50557f = parcel.readString();
        this.f50558g = parcel.readString();
        this.f50559h = parcel.readString();
        this.f50560i = parcel.readString();
        this.f50561m = parcel.readString();
        this.f50562n = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f50555d);
        parcel.writeLong(this.f50556e);
        parcel.writeString(this.f50557f);
        parcel.writeString(this.f50558g);
        parcel.writeString(this.f50559h);
        parcel.writeString(this.f50560i);
        parcel.writeString(this.f50561m);
        parcel.writeString(this.f50562n);
    }

    public QueryImageData(long j16, long j17, String str, String str2, String str3) {
        this.f50559h = "";
        this.f50560i = "";
        this.f50561m = "";
        this.f50562n = "";
        this.f50555d = j17;
        this.f50556e = j16;
        this.f50557f = str2;
        this.f50558g = str3;
        this.f50562n = str;
    }

    public QueryImageData(long j16, long j17, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f50562n = "";
        this.f50555d = j17;
        this.f50556e = j16;
        this.f50557f = str2;
        this.f50558g = str3;
        this.f50559h = str4;
        this.f50560i = str5;
        this.f50561m = str6;
        this.f50562n = str;
    }
}
