package com.tencent.mm.plugin.magicbrush.api;

import android.os.Parcel;
import android.os.Parcelable;
import j23.p0;

/* loaded from: classes8.dex */
public class WxaMagicPkgInfo implements Parcelable {
    public static final Parcelable.Creator<WxaMagicPkgInfo> CREATOR = new p0();

    /* renamed from: d */
    public String f139145d;

    /* renamed from: e */
    public String f139146e;

    /* renamed from: f */
    public String f139147f;

    /* renamed from: g */
    public String f139148g;

    /* renamed from: h */
    public String f139149h;

    /* renamed from: i */
    public String f139150i;

    /* renamed from: m */
    public int f139151m;

    /* renamed from: n */
    public String f139152n;

    /* renamed from: o */
    public String f139153o;

    /* renamed from: p */
    public String f139154p;

    /* renamed from: q */
    public long f139155q;

    /* renamed from: r */
    public long f139156r;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WxaMagicPkgInfo{pkgId='" + this.f139145d + "', url='" + this.f139146e + "', md5='" + this.f139147f + "', pkgpath='" + this.f139148g + "', unzippath='" + this.f139149h + "', originalName='" + this.f139150i + "', pkgtype='" + this.f139151m + "', patchId='" + this.f139152n + "', version='" + this.f139153o + "', wxapath='" + this.f139154p + "', updateTime=" + this.f139155q + ", lastUseTime=" + this.f139156r + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f139145d);
        parcel.writeString(this.f139146e);
        parcel.writeString(this.f139147f);
        parcel.writeString(this.f139148g);
        parcel.writeString(this.f139149h);
        parcel.writeString(this.f139150i);
        parcel.writeInt(this.f139151m);
        parcel.writeString(this.f139152n);
        parcel.writeString(this.f139153o);
        parcel.writeString(this.f139154p);
        parcel.writeLong(this.f139155q);
        parcel.writeLong(this.f139156r);
    }
}
