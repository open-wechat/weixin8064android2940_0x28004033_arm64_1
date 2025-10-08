package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
class CgiLqtPlanIndex$PlanItemParcel implements Parcelable {
    public static final Parcelable.Creator<CgiLqtPlanIndex$PlanItemParcel> CREATOR = new p();

    /* renamed from: d */
    public int f167559d;

    /* renamed from: e */
    public long f167560e;

    /* renamed from: f */
    public String f167561f;

    /* renamed from: g */
    public String f167562g;

    /* renamed from: h */
    public String f167563h;

    /* renamed from: i */
    public String f167564i;

    /* renamed from: m */
    public CgiLqtPlanIndex$TransTipsItemParcel f167565m;

    /* renamed from: n */
    public CgiLqtPlanIndex$MoreRecordsParcel f167566n;

    /* renamed from: o */
    public CgiLqtPlanIndex$MngPlanItemParcel f167567o;

    /* renamed from: p */
    public int f167568p;

    /* renamed from: q */
    public int f167569q;

    /* renamed from: r */
    public String f167570r;

    /* renamed from: s */
    public String f167571s;

    /* renamed from: t */
    public String f167572t;

    public CgiLqtPlanIndex$PlanItemParcel(Parcel parcel) {
        this.f167559d = parcel.readInt();
        this.f167560e = parcel.readLong();
        this.f167561f = parcel.readString();
        this.f167562g = parcel.readString();
        this.f167563h = parcel.readString();
        this.f167564i = parcel.readString();
        this.f167565m = (CgiLqtPlanIndex$TransTipsItemParcel) parcel.readParcelable(CgiLqtPlanIndex$TransTipsItemParcel.class.getClassLoader());
        this.f167566n = (CgiLqtPlanIndex$MoreRecordsParcel) parcel.readParcelable(CgiLqtPlanIndex$MoreRecordsParcel.class.getClassLoader());
        this.f167567o = (CgiLqtPlanIndex$MngPlanItemParcel) parcel.readParcelable(CgiLqtPlanIndex$MngPlanItemParcel.class.getClassLoader());
        this.f167568p = parcel.readInt();
        this.f167569q = parcel.readInt();
        this.f167570r = parcel.readString();
        this.f167571s = parcel.readString();
        this.f167572t = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f167559d);
        parcel.writeLong(this.f167560e);
        parcel.writeString(this.f167561f);
        parcel.writeString(this.f167562g);
        parcel.writeString(this.f167563h);
        parcel.writeString(this.f167564i);
        parcel.writeParcelable(this.f167565m, i16);
        parcel.writeParcelable(this.f167566n, i16);
        parcel.writeParcelable(this.f167567o, i16);
        parcel.writeInt(this.f167568p);
        parcel.writeInt(this.f167569q);
        parcel.writeString(this.f167570r);
        parcel.writeString(this.f167571s);
        parcel.writeString(this.f167572t);
    }
}
