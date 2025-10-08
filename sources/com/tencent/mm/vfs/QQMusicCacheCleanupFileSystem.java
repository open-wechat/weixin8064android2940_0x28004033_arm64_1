package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class QQMusicCacheCleanupFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<QQMusicCacheCleanupFileSystem> CREATOR = new o4();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199425e;

    public QQMusicCacheCleanupFileSystem(FileSystem fileSystem) {
        this.f199425e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new q4(this, (q2) this.f199425e.b(map));
    }

    public String toString() {
        return "qqMusicCacheGC <- " + this.f199425e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, QQMusicCacheCleanupFileSystem.class, 1);
        parcel.writeParcelable(this.f199425e, i16);
    }

    public QQMusicCacheCleanupFileSystem(Parcel parcel) {
        e8.a(parcel, QQMusicCacheCleanupFileSystem.class, 1);
        this.f199425e = (FileSystem) parcel.readParcelable(QQMusicCacheCleanupFileSystem.class.getClassLoader());
    }
}
