package com.tencent.mm.plugin.appbrand.report;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class AppBrandRecommendStatObj implements Parcelable {
    public static final Parcelable.Creator<AppBrandRecommendStatObj> CREATOR = new r0();

    /* renamed from: d */
    public final String f82699d;

    /* renamed from: e */
    public final String f82700e;

    /* renamed from: f */
    public final String f82701f;

    /* renamed from: g */
    public final String f82702g;

    /* renamed from: h */
    public final String f82703h;

    /* renamed from: i */
    public final String f82704i;

    /* renamed from: m */
    public final int f82705m;

    /* renamed from: n */
    public final String f82706n;

    /* renamed from: o */
    public final int f82707o;

    /* renamed from: p */
    public final float f82708p;

    /* renamed from: q */
    public final float f82709q;

    /* renamed from: r */
    public final long f82710r;

    public AppBrandRecommendStatObj(Parcel parcel) {
        this.f82699d = parcel.readString();
        this.f82700e = parcel.readString();
        this.f82701f = parcel.readString();
        this.f82702g = parcel.readString();
        this.f82703h = parcel.readString();
        this.f82704i = parcel.readString();
        this.f82705m = parcel.readInt();
        this.f82706n = parcel.readString();
        this.f82707o = parcel.readInt();
        this.f82708p = parcel.readFloat();
        this.f82709q = parcel.readFloat();
        this.f82710r = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppBrandRecommendStatObj{username=" + this.f82699d + ", recommend_id='" + this.f82700e + "', strategy_info=" + this.f82701f + ", appid='" + this.f82702g + "', page_path=" + this.f82703h + ", page_param=" + this.f82704i + ", card_type=" + this.f82705m + ", pass_str=" + this.f82706n + ", position=" + this.f82707o + ", longitude=" + this.f82708p + ", latitude=" + this.f82709q + ", sessionId=" + this.f82710r + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f82699d);
        parcel.writeString(this.f82700e);
        parcel.writeString(this.f82701f);
        parcel.writeString(this.f82702g);
        parcel.writeString(this.f82703h);
        parcel.writeString(this.f82704i);
        parcel.writeInt(this.f82705m);
        parcel.writeString(this.f82706n);
        parcel.writeInt(this.f82707o);
        parcel.writeFloat(this.f82708p);
        parcel.writeFloat(this.f82709q);
        parcel.writeLong(this.f82710r);
    }
}
