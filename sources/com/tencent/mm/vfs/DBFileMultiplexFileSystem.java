package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/vfs/DBFileMultiplexFileSystem;", "Lcom/tencent/mm/vfs/AbstractFileSystem;", "com/tencent/mm/vfs/g0", "mmkernel_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
final class DBFileMultiplexFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<DBFileMultiplexFileSystem> CREATOR = new f0();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199388e;

    /* renamed from: f, reason: collision with root package name */
    public final FileSystem f199389f;

    public DBFileMultiplexFileSystem(FileSystem dbFs, FileSystem fbFs) {
        kotlin.jvm.internal.o.g(dbFs, "dbFs");
        kotlin.jvm.internal.o.g(fbFs, "fbFs");
        this.f199388e = dbFs;
        this.f199389f = fbFs;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map env) {
        kotlin.jvm.internal.o.g(env, "env");
        Object objB = this.f199388e.b(env);
        kotlin.jvm.internal.o.f(objB, "configure(...)");
        Object objB2 = this.f199389f.b(env);
        kotlin.jvm.internal.o.f(objB2, "configure(...)");
        return new g0(this, (q2) objB, (q2) objB2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        e8.t(dest, DBFileMultiplexFileSystem.class, 1);
        dest.writeParcelable(this.f199388e, i16);
        dest.writeParcelable(this.f199389f, i16);
    }

    public DBFileMultiplexFileSystem(Parcel parcel, kotlin.jvm.internal.i iVar) {
        e8.a(parcel, DBFileMultiplexFileSystem.class, 1);
        Parcelable parcelable = parcel.readParcelable(DBFileMultiplexFileSystem.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable);
        this.f199388e = (FileSystem) parcelable;
        Parcelable parcelable2 = parcel.readParcelable(DBFileMultiplexFileSystem.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable2);
        this.f199389f = (FileSystem) parcelable2;
    }
}
