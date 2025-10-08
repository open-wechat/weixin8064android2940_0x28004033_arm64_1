package com.tencent.mm.feature.appbrand.support;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord", "Lyr/c;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord implements yr.c, Parcelable {
    public static final Parcelable.Creator<AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord> CREATOR = new f();

    /* renamed from: d, reason: collision with root package name */
    public final String f61940d;

    /* renamed from: e, reason: collision with root package name */
    public final yr.d f61941e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f61942f;

    public AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord(String appId, yr.d appType, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(appType, "appType");
        this.f61940d = appId;
        this.f61941e = appType;
        this.f61942f = z16;
    }

    @Override // yr.c
    /* renamed from: a, reason: from getter */
    public boolean getF61942f() {
        return this.f61942f;
    }

    @Override // yr.c
    /* renamed from: b, reason: from getter */
    public String getF61940d() {
        return this.f61940d;
    }

    @Override // yr.c
    /* renamed from: c, reason: from getter */
    public yr.d getF61941e() {
        return this.f61941e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord)) {
            return false;
        }
        AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord = (AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord) obj;
        return kotlin.jvm.internal.o.b(this.f61940d, appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord.f61940d) && this.f61941e == appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord.f61941e && this.f61942f == appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord.f61942f;
    }

    public int hashCode() {
        return (((this.f61940d.hashCode() * 31) + this.f61941e.hashCode()) * 31) + Boolean.hashCode(this.f61942f);
    }

    public String toString() {
        return "ParcelizedAppRecord(appId='" + this.f61940d + "', appType=" + this.f61941e + ", isHeadlessMode=" + this.f61942f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f61940d);
        yr.d dVar = this.f61941e;
        kotlin.jvm.internal.o.g(dVar, "<this>");
        out.writeInt(dVar.ordinal());
        out.writeInt(this.f61942f ? 1 : 0);
    }
}
