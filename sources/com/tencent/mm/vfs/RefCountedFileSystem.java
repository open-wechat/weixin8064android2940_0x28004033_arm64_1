package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.stubs.logger.Log;
import java.util.Map;

/* loaded from: classes10.dex */
public class RefCountedFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<RefCountedFileSystem> CREATOR = new b5();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199436e;

    /* renamed from: f, reason: collision with root package name */
    public final long f199437f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f199438g;

    public RefCountedFileSystem(FileSystem fileSystem, long j16, boolean z16) {
        this.f199436e = fileSystem;
        this.f199437f = j16;
        this.f199438g = z16;
    }

    public static String c(String str) {
        return ".ref/d/" + str;
    }

    public static boolean d(String str) {
        if (!str.startsWith(".ref")) {
            return false;
        }
        if (str.length() != 4 && str.charAt(4) != '/') {
            return false;
        }
        Log.w("VFS.RefCountedFileSystem", "Internal path referenced, something shall be wrong: ".concat(str));
        return true;
    }

    public static String e(String str) {
        return ".ref/c/" + str;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        q2 q2Var = (q2) this.f199436e.b(map);
        return q2Var == NullFileSystem.f() ? q2Var : new g5(this, q2Var, map);
    }

    public boolean equals(Object obj) {
        if (obj instanceof RefCountedFileSystem) {
            if (this.f199436e.equals(((RefCountedFileSystem) obj).f199436e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return RefCountedFileSystem.class.hashCode() ^ this.f199436e.hashCode();
    }

    public String toString() {
        return "refCount <- " + this.f199436e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, RefCountedFileSystem.class, 2);
        parcel.writeParcelable(this.f199436e, i16);
        parcel.writeLong(this.f199437f);
        parcel.writeByte(this.f199438g ? (byte) 1 : (byte) 0);
    }

    public RefCountedFileSystem(Parcel parcel) {
        e8.a(parcel, RefCountedFileSystem.class, 2);
        FileSystem fileSystem = (FileSystem) parcel.readParcelable(getClass().getClassLoader());
        this.f199436e = fileSystem;
        if (fileSystem != null) {
            this.f199437f = parcel.readLong();
            this.f199438g = parcel.readByte() != 0;
            return;
        }
        throw new IllegalArgumentException("Wrong wrapped filesystem.");
    }
}
