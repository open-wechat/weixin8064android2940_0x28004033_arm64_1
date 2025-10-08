package com.tencent.mm.plugin.appbrand.appstorage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/appstorage/AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams> CREATOR = new g0();

    /* renamed from: d */
    public final String f71714d;

    /* renamed from: e */
    public final long f71715e;

    /* renamed from: f */
    public final long f71716f;

    /* renamed from: g */
    public final long f71717g;

    /* renamed from: h */
    public final HashMap f71718h;

    /* renamed from: i */
    public final boolean f71719i;

    /* renamed from: m */
    public final long f71720m;

    /* renamed from: n */
    public final int f71721n;

    /* renamed from: o */
    public final long f71722o;

    /* renamed from: p */
    public final boolean f71723p;

    /* renamed from: q */
    public final Map f71724q;

    public AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams(String appId, long j16, long j17, long j18, HashMap storageKey2Path, boolean z16, long j19, int i16, long j26, boolean z17, Map supportRuntimeSpaceStaticsMap) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(storageKey2Path, "storageKey2Path");
        kotlin.jvm.internal.o.g(supportRuntimeSpaceStaticsMap, "supportRuntimeSpaceStaticsMap");
        this.f71714d = appId;
        this.f71715e = j16;
        this.f71716f = j17;
        this.f71717g = j18;
        this.f71718h = storageKey2Path;
        this.f71719i = z16;
        this.f71720m = j19;
        this.f71721n = i16;
        this.f71722o = j26;
        this.f71723p = z17;
        this.f71724q = supportRuntimeSpaceStaticsMap;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams)) {
            return false;
        }
        AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams appBrandStorageQuotaManager$CleanupTempFilesOnExitParams = (AppBrandStorageQuotaManager$CleanupTempFilesOnExitParams) obj;
        return kotlin.jvm.internal.o.b(this.f71714d, appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71714d) && this.f71715e == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71715e && this.f71716f == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71716f && this.f71717g == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71717g && kotlin.jvm.internal.o.b(this.f71718h, appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71718h) && this.f71719i == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71719i && this.f71720m == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71720m && this.f71721n == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71721n && this.f71722o == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71722o && this.f71723p == appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71723p && kotlin.jvm.internal.o.b(this.f71724q, appBrandStorageQuotaManager$CleanupTempFilesOnExitParams.f71724q);
    }

    public int hashCode() {
        return (((((((((((((((((((this.f71714d.hashCode() * 31) + Long.hashCode(this.f71715e)) * 31) + Long.hashCode(this.f71716f)) * 31) + Long.hashCode(this.f71717g)) * 31) + this.f71718h.hashCode()) * 31) + Boolean.hashCode(this.f71719i)) * 31) + Long.hashCode(this.f71720m)) * 31) + Integer.hashCode(this.f71721n)) * 31) + Long.hashCode(this.f71722o)) * 31) + Boolean.hashCode(this.f71723p)) * 31) + this.f71724q.hashCode();
    }

    public String toString() {
        return "CleanupTempFilesOnExitParams(appId=" + this.f71714d + ", minTempSize=" + this.f71715e + ", maxTempSize=" + this.f71716f + ", maxTotalTempSize=" + this.f71717g + ", storageKey2Path=" + this.f71718h + ", report=" + this.f71719i + ", appVersion=" + this.f71720m + ", appState=" + this.f71721n + ", appType=" + this.f71722o + ", storageSpaceStatisticsEnable=" + this.f71723p + ", supportRuntimeSpaceStaticsMap=" + this.f71724q + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f71714d);
        out.writeLong(this.f71715e);
        out.writeLong(this.f71716f);
        out.writeLong(this.f71717g);
        HashMap map = this.f71718h;
        out.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            out.writeString((String) entry.getKey());
            out.writeString((String) entry.getValue());
        }
        out.writeInt(this.f71719i ? 1 : 0);
        out.writeLong(this.f71720m);
        out.writeInt(this.f71721n);
        out.writeLong(this.f71722o);
        out.writeInt(this.f71723p ? 1 : 0);
        Map map2 = this.f71724q;
        out.writeInt(map2.size());
        for (Map.Entry entry2 : map2.entrySet()) {
            out.writeString((String) entry2.getKey());
            out.writeStringList((List) entry2.getValue());
        }
    }
}
