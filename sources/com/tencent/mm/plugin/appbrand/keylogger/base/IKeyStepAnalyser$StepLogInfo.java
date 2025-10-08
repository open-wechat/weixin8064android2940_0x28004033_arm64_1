package com.tencent.mm.plugin.appbrand.keylogger.base;

import android.os.Parcel;
import android.os.Parcelable;
import y81.d;

/* loaded from: classes8.dex */
public final class IKeyStepAnalyser$StepLogInfo implements Parcelable {
    public static final Parcelable.Creator<IKeyStepAnalyser$StepLogInfo> CREATOR = new d();

    /* renamed from: d */
    public long f79263d;

    /* renamed from: e */
    public String f79264e;

    /* renamed from: f */
    public String f79265f;

    /* renamed from: g */
    public boolean f79266g;

    /* renamed from: h */
    public String f79267h;

    /* renamed from: i */
    public String f79268i;

    /* renamed from: m */
    public long f79269m;

    public IKeyStepAnalyser$StepLogInfo() {
        this.f79269m = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f79263d);
        parcel.writeString(this.f79264e);
        parcel.writeString(this.f79265f);
        parcel.writeByte(this.f79266g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f79267h);
        parcel.writeString(this.f79268i);
        parcel.writeLong(this.f79269m);
    }

    public IKeyStepAnalyser$StepLogInfo(Parcel parcel) {
        this.f79269m = -1L;
        this.f79263d = parcel.readLong();
        this.f79264e = parcel.readString();
        this.f79265f = parcel.readString();
        this.f79266g = parcel.readByte() != 0;
        this.f79267h = parcel.readString();
        this.f79268i = parcel.readString();
        this.f79269m = parcel.readLong();
    }
}
