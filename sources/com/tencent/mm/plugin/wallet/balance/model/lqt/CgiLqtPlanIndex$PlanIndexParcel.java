package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class CgiLqtPlanIndex$PlanIndexParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanIndex$PlanIndexParcel> CREATOR = new o();

    /* renamed from: d, reason: collision with root package name */
    public int f167551d;

    /* renamed from: e, reason: collision with root package name */
    public String f167552e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f167553f;

    /* renamed from: g, reason: collision with root package name */
    public long f167554g;

    /* renamed from: h, reason: collision with root package name */
    public String f167555h;

    /* renamed from: i, reason: collision with root package name */
    public CgiLqtPlanIndex$BannerParcel f167556i;

    /* renamed from: m, reason: collision with root package name */
    public String f167557m;

    /* renamed from: n, reason: collision with root package name */
    public String f167558n;

    public CgiLqtPlanIndex$PlanIndexParcel() {
        this.f167553f = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f167551d);
        parcel.writeString(this.f167552e);
        parcel.writeList(this.f167553f);
        parcel.writeLong(this.f167554g);
        parcel.writeString(this.f167555h);
        parcel.writeParcelable(this.f167556i, i16);
        parcel.writeString(this.f167557m);
        parcel.writeString(this.f167558n);
    }

    public CgiLqtPlanIndex$PlanIndexParcel(Parcel parcel) {
        this.f167553f = new ArrayList();
        this.f167551d = parcel.readInt();
        this.f167552e = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f167553f = arrayList;
        parcel.readList(arrayList, CgiLqtPlanIndex$PlanItemParcel.class.getClassLoader());
        this.f167554g = parcel.readLong();
        this.f167555h = parcel.readString();
        this.f167556i = (CgiLqtPlanIndex$BannerParcel) parcel.readParcelable(CgiLqtPlanIndex$BannerParcel.class.getClassLoader());
        this.f167557m = parcel.readString();
        this.f167558n = parcel.readString();
    }
}
