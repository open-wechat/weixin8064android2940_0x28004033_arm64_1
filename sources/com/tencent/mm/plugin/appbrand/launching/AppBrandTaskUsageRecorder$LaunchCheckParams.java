package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;

/* loaded from: classes8.dex */
final class AppBrandTaskUsageRecorder$LaunchCheckParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandTaskUsageRecorder$LaunchCheckParams> CREATOR = new l2();

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandInitConfigWC f79520d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandStatObject f79521e;

    /* renamed from: f, reason: collision with root package name */
    public final int f79522f;

    /* renamed from: g, reason: collision with root package name */
    public final String f79523g;

    /* renamed from: h, reason: collision with root package name */
    public final QualitySession f79524h;

    /* renamed from: i, reason: collision with root package name */
    public final ICommLibReader f79525i;

    /* renamed from: m, reason: collision with root package name */
    public final String f79526m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f79527n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f79528o;

    public AppBrandTaskUsageRecorder$LaunchCheckParams(AppBrandInitConfigWC appBrandInitConfigWC, AppBrandStatObject appBrandStatObject, int i16, String str, QualitySession qualitySession, ICommLibReader iCommLibReader, String str2, boolean z16, boolean z17) {
        this.f79520d = appBrandInitConfigWC;
        this.f79521e = appBrandStatObject;
        this.f79522f = i16;
        this.f79523g = str;
        this.f79524h = qualitySession;
        this.f79525i = iCommLibReader;
        this.f79526m = str2;
        this.f79527n = z16;
        this.f79528o = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f79520d, i16);
        parcel.writeParcelable(this.f79521e, i16);
        parcel.writeInt(this.f79522f);
        parcel.writeString(this.f79523g);
        parcel.writeParcelable(this.f79524h, i16);
        com.tencent.mm.plugin.appbrand.appstorage.r1.b(this.f79525i, parcel, i16);
        parcel.writeString(this.f79526m);
        parcel.writeByte(this.f79527n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f79528o ? (byte) 1 : (byte) 0);
    }

    public AppBrandTaskUsageRecorder$LaunchCheckParams(Parcel parcel) {
        this.f79520d = (AppBrandInitConfigWC) parcel.readParcelable(AppBrandInitConfigWC.class.getClassLoader());
        this.f79521e = (AppBrandStatObject) parcel.readParcelable(AppBrandStatObject.class.getClassLoader());
        this.f79522f = parcel.readInt();
        this.f79523g = parcel.readString();
        this.f79524h = (QualitySession) parcel.readParcelable(QualitySession.class.getClassLoader());
        this.f79525i = com.tencent.mm.plugin.appbrand.appstorage.r1.a(parcel);
        this.f79526m = parcel.readString();
        this.f79527n = parcel.readByte() > 0;
        this.f79528o = parcel.readByte() > 0;
    }
}
