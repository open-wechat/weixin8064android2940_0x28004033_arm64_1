package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public final class NullFileSystem extends k4 implements FileSystem {
    public static final Parcelable.Creator<NullFileSystem> CREATOR = new j4(null);

    public NullFileSystem(i4 i4Var) {
    }

    public static q2 f() {
        return (q2) j4.f199699a.f199873a;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "(null)";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this;
    }
}
