package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class VideoGCFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<VideoGCFileSystem> CREATOR = new f8();

    /* renamed from: f, reason: collision with root package name */
    public static boolean f199444f;

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199445e;

    public VideoGCFileSystem(FileSystem fileSystem) {
        this.f199445e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new h8(this, (q2) this.f199445e.b(map));
    }

    public String toString() {
        return "videoGC <- " + this.f199445e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, VideoGCFileSystem.class, 1);
        parcel.writeParcelable(this.f199445e, i16);
    }

    public VideoGCFileSystem(Parcel parcel) {
        e8.a(parcel, VideoGCFileSystem.class, 1);
        this.f199445e = (FileSystem) parcel.readParcelable(VideoGCFileSystem.class.getClassLoader());
    }
}
