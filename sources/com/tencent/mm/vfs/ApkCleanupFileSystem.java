package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class ApkCleanupFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<ApkCleanupFileSystem> CREATOR = new h();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199377e;

    public ApkCleanupFileSystem(FileSystem fileSystem) {
        this.f199377e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new i(this, (q2) this.f199377e.b(map));
    }

    public String toString() {
        return "apkClean <- " + this.f199377e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, ApkCleanupFileSystem.class, 1);
        parcel.writeParcelable(this.f199377e, i16);
    }

    public ApkCleanupFileSystem(Parcel parcel) {
        e8.a(parcel, ApkCleanupFileSystem.class, 1);
        this.f199377e = (FileSystem) parcel.readParcelable(ApkCleanupFileSystem.class.getClassLoader());
    }
}
