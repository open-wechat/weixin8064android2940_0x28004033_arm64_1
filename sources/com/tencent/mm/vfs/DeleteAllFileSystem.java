package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class DeleteAllFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<DeleteAllFileSystem> CREATOR = new n0();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199390e;

    public DeleteAllFileSystem(FileSystem fileSystem) {
        this.f199390e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new o0(this, (q2) this.f199390e.b(map));
    }

    public boolean equals(Object obj) {
        if (obj instanceof DeleteAllFileSystem) {
            if (this.f199390e.equals(((DeleteAllFileSystem) obj).f199390e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return DeleteAllFileSystem.class.hashCode() ^ this.f199390e.hashCode();
    }

    public String toString() {
        return "delete <- " + this.f199390e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, StatisticsFileSystem.class, 1);
        parcel.writeParcelable(this.f199390e, i16);
    }

    public DeleteAllFileSystem(Parcel parcel) {
        e8.a(parcel, StatisticsFileSystem.class, 1);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199390e = fileSystem;
        if (fileSystem == null) {
            throw new IllegalArgumentException("Wrong wrapped filesystem.");
        }
    }
}
