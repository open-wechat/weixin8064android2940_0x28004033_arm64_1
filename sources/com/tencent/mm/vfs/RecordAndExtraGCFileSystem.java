package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes10.dex */
public class RecordAndExtraGCFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<RecordAndExtraGCFileSystem> CREATOR = new x4();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199435e;

    public RecordAndExtraGCFileSystem(FileSystem fileSystem) {
        this.f199435e = fileSystem;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return new z4(this, (q2) this.f199435e.b(map));
    }

    public String toString() {
        return "recordGC <- " + this.f199435e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        e8.t(parcel, RecordAndExtraGCFileSystem.class, 1);
        parcel.writeParcelable(this.f199435e, i16);
    }

    public RecordAndExtraGCFileSystem(Parcel parcel) {
        e8.a(parcel, RecordAndExtraGCFileSystem.class, 1);
        this.f199435e = (FileSystem) parcel.readParcelable(RecordAndExtraGCFileSystem.class.getClassLoader());
    }
}
