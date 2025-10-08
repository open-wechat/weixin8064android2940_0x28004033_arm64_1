package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class AttachmentGCFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<AttachmentGCFileSystem> CREATOR = new m();

    /* renamed from: f, reason: collision with root package name */
    public static boolean f199380f;

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199381e;

    public AttachmentGCFileSystem(FileSystem fileSystem) {
        this.f199381e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new o(this, (q2) this.f199381e.b(map));
    }

    public String toString() {
        return "attachmentGC <- " + this.f199381e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, AttachmentGCFileSystem.class, 1);
        parcel.writeParcelable(this.f199381e, i16);
    }

    public AttachmentGCFileSystem(Parcel parcel) {
        e8.a(parcel, AttachmentGCFileSystem.class, 1);
        this.f199381e = (FileSystem) parcel.readParcelable(AttachmentGCFileSystem.class.getClassLoader());
    }
}
