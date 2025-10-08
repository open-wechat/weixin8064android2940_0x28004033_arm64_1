package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;

/* loaded from: classes8.dex */
final class AppBrandPrepareTask$PrepareResult implements Parcelable {
    public static final Parcelable.Creator<AppBrandPrepareTask$PrepareResult> CREATOR = new q1();

    /* renamed from: d */
    public o1 f79512d;

    /* renamed from: e */
    public AppBrandLaunchErrorAction f79513e;

    /* renamed from: f */
    public AppBrandSysConfigWC f79514f;

    /* renamed from: g */
    public AppStartupPerformanceReportBundle f79515g;

    /* renamed from: h */
    public int f79516h;

    /* renamed from: i */
    public long f79517i;

    /* renamed from: m */
    public int f79518m;

    /* renamed from: n */
    public String f79519n;

    public AppBrandPrepareTask$PrepareResult() {
        this.f79518m = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "writeToParcel event[%s]", this.f79512d);
        o1 o1Var = this.f79512d;
        parcel.writeInt(o1Var != null ? o1Var.ordinal() + 1 : -1);
        parcel.writeParcelable(this.f79513e, i16);
        parcel.writeParcelable(this.f79514f, i16);
        parcel.writeInt(this.f79516h);
        parcel.writeLong(this.f79517i);
        parcel.writeParcelable(this.f79515g, i16);
        parcel.writeInt(this.f79518m);
        parcel.writeString(this.f79519n);
    }

    public AppBrandPrepareTask$PrepareResult(Parcel parcel) {
        o1 o1Var;
        int i16 = 0;
        this.f79518m = 0;
        int i17 = parcel.readInt();
        o1[] o1VarArrValues = o1.values();
        int length = o1VarArrValues.length;
        while (true) {
            if (i16 >= length) {
                o1Var = null;
                break;
            }
            o1Var = o1VarArrValues[i16];
            if (i17 == o1Var.ordinal() + 1) {
                break;
            } else {
                i16++;
            }
        }
        this.f79512d = o1Var;
        this.f79513e = (AppBrandLaunchErrorAction) parcel.readParcelable(AppBrandLaunchErrorAction.class.getClassLoader());
        this.f79514f = (AppBrandSysConfigWC) parcel.readParcelable(AppBrandSysConfigWC.class.getClassLoader());
        this.f79516h = parcel.readInt();
        this.f79517i = parcel.readLong();
        this.f79515g = (AppStartupPerformanceReportBundle) parcel.readParcelable(AppStartupPerformanceReportBundle.class.getClassLoader());
        this.f79518m = parcel.readInt();
        this.f79519n = parcel.readString();
    }
}
