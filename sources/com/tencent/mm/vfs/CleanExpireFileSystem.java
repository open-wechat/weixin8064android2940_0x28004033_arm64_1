package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class CleanExpireFileSystem extends ExpireFileSystem {
    public static final Parcelable.Creator<CleanExpireFileSystem> CREATOR = new s();

    /* renamed from: i, reason: collision with root package name */
    public final long f199382i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f199383m;

    public CleanExpireFileSystem(Parcel parcel) {
        super(parcel);
        e8.a(parcel, CleanExpireFileSystem.class, 2);
        this.f199383m = parcel.readByte() != 0;
        this.f199382i = this.f199396f;
    }

    @Override // com.tencent.mm.vfs.ExpireFileSystem, com.tencent.mm.vfs.a0
    /* renamed from: c */
    public q2 b(Map map) {
        return new t(this, (q2) this.f199395e.b(map), map);
    }

    @Override // com.tencent.mm.vfs.ExpireFileSystem
    public String toString() {
        return "CleanExpire [" + this.f199395e.toString() + "]";
    }

    @Override // com.tencent.mm.vfs.ExpireFileSystem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        e8.t(parcel, CleanExpireFileSystem.class, 2);
        parcel.writeByte(this.f199383m ? (byte) 1 : (byte) 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CleanExpireFileSystem(FileSystem fileSystem, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("CleanExpireFileSystem");
        long j17 = r4VarH.getLong("CleanExpireCurrentExpireTime", 0L);
        if (j17 <= 0 || j17 > j16) {
            r4VarH.y("CleanExpireCurrentExpireTime", j16);
        } else {
            j16 = j17;
        }
        super(fileSystem, j16);
        this.f199382i = j16;
        this.f199383m = z16;
    }
}
