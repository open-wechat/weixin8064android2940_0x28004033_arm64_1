package com.tencent.mm.plugin.magicbrush.fs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/magicbrush/fs/MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams", "Landroid/os/Parcelable;", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams implements Parcelable {
    public static final Parcelable.Creator<MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams> CREATOR = new u();

    /* renamed from: d */
    public final String f139209d;

    /* renamed from: e */
    public final long f139210e;

    /* renamed from: f */
    public final long f139211f;

    /* renamed from: g */
    public final long f139212g;

    /* renamed from: h */
    public final HashMap f139213h;

    public MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams(String bizName, long j16, long j17, long j18, HashMap storageKey2Path) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(storageKey2Path, "storageKey2Path");
        this.f139209d = bizName;
        this.f139210e = j16;
        this.f139211f = j17;
        this.f139212g = j18;
        this.f139213h = storageKey2Path;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams)) {
            return false;
        }
        MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams magicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams = (MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams) obj;
        return kotlin.jvm.internal.o.b(this.f139209d, magicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams.f139209d) && this.f139210e == magicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams.f139210e && this.f139211f == magicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams.f139211f && this.f139212g == magicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams.f139212g && kotlin.jvm.internal.o.b(this.f139213h, magicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams.f139213h);
    }

    public int hashCode() {
        return (((((((this.f139209d.hashCode() * 31) + Long.hashCode(this.f139210e)) * 31) + Long.hashCode(this.f139211f)) * 31) + Long.hashCode(this.f139212g)) * 31) + this.f139213h.hashCode();
    }

    public String toString() {
        return "CleanupTempFilesOnMBBIzExitParams(bizName=" + this.f139209d + ", minTempSize=" + this.f139210e + ", maxTempSize=" + this.f139211f + ", maxTotalTempSize=" + this.f139212g + ", storageKey2Path=" + this.f139213h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f139209d);
        out.writeLong(this.f139210e);
        out.writeLong(this.f139211f);
        out.writeLong(this.f139212g);
        HashMap map = this.f139213h;
        out.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            out.writeString((String) entry.getKey());
            out.writeString((String) entry.getValue());
        }
    }
}
