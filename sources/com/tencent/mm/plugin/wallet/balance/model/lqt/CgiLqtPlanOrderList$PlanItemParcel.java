package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class CgiLqtPlanOrderList$PlanItemParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanOrderList$PlanItemParcel> CREATOR = new t();

    /* renamed from: d, reason: collision with root package name */
    public int f167578d;

    /* renamed from: e, reason: collision with root package name */
    public long f167579e;

    /* renamed from: f, reason: collision with root package name */
    public String f167580f;

    /* renamed from: g, reason: collision with root package name */
    public String f167581g;

    /* renamed from: h, reason: collision with root package name */
    public CgiLqtPlanOrderList$MngPlanItemParcel f167582h;

    /* renamed from: i, reason: collision with root package name */
    public int f167583i;

    /* renamed from: m, reason: collision with root package name */
    public int f167584m;

    /* renamed from: n, reason: collision with root package name */
    public String f167585n;

    /* renamed from: o, reason: collision with root package name */
    public String f167586o;

    /* renamed from: p, reason: collision with root package name */
    public String f167587p;

    public CgiLqtPlanOrderList$PlanItemParcel(Parcel parcel) {
        this.f167578d = parcel.readInt();
        this.f167579e = parcel.readLong();
        this.f167580f = parcel.readString();
        this.f167581g = parcel.readString();
        this.f167582h = (CgiLqtPlanOrderList$MngPlanItemParcel) parcel.readParcelable(CgiLqtPlanOrderList$MngPlanItemParcel.class.getClassLoader());
        this.f167583i = parcel.readInt();
        this.f167584m = parcel.readInt();
        this.f167585n = parcel.readString();
        this.f167586o = parcel.readString();
        this.f167587p = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f167578d);
        parcel.writeLong(this.f167579e);
        parcel.writeString(this.f167580f);
        parcel.writeString(this.f167581g);
        parcel.writeParcelable(this.f167582h, i16);
        parcel.writeInt(this.f167583i);
        parcel.writeInt(this.f167584m);
        parcel.writeString(this.f167585n);
        parcel.writeString(this.f167586o);
        parcel.writeString(this.f167587p);
    }
}
