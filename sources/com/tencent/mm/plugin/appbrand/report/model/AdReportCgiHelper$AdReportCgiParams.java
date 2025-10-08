package com.tencent.mm.plugin.appbrand.report.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
final class AdReportCgiHelper$AdReportCgiParams implements Parcelable {
    public static final Parcelable.Creator<AdReportCgiHelper$AdReportCgiParams> CREATOR = new c();

    /* renamed from: d */
    public int f82829d;

    /* renamed from: e */
    public String f82830e;

    public AdReportCgiHelper$AdReportCgiParams(Parcel parcel) {
        this.f82829d = parcel.readInt();
        this.f82830e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f82829d);
        parcel.writeString(this.f82830e);
    }
}
