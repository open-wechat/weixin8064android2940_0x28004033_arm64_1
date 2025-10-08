package com.tencent.mm.plugin.appbrand.jsapi.op_report;

import android.os.Parcel;
import android.os.Parcelable;
import h61.a;

/* loaded from: classes8.dex */
public final class AppBrandOpReportLogic$AppBrandOnOpReportStartEvent implements Parcelable {
    public static final Parcelable.Creator<AppBrandOpReportLogic$AppBrandOnOpReportStartEvent> CREATOR = new a();

    /* renamed from: d */
    public String f77606d;

    public AppBrandOpReportLogic$AppBrandOnOpReportStartEvent(Parcel parcel) {
        this.f77606d = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f77606d);
    }
}
