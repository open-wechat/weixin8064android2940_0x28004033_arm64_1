package com.tencent.mm.pluginsdk.model.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class ReportUtil$ReportArgs implements Parcelable {
    public static final Parcelable.Creator<ReportUtil$ReportArgs> CREATOR = new c5();

    /* renamed from: d */
    public String f178579d;

    /* renamed from: e */
    public int f178580e;

    /* renamed from: f */
    public String f178581f;

    /* renamed from: g */
    public String f178582g;

    /* renamed from: h */
    public int f178583h;

    public ReportUtil$ReportArgs(Parcel parcel, b5 b5Var) {
        this.f178579d = parcel.readString();
        this.f178580e = parcel.readInt();
        this.f178581f = parcel.readString();
        this.f178582g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178579d);
        parcel.writeInt(this.f178580e);
        parcel.writeString(this.f178581f);
        parcel.writeString(this.f178582g);
    }
}
