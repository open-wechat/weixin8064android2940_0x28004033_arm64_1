package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/vfs/DeleteBlockingFileSystem;", "Lcom/tencent/mm/vfs/AbstractFileSystem;", "com/tencent/mm/vfs/q0", "mmkernel_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class DeleteBlockingFileSystem extends AbstractFileSystem {
    public static final Parcelable.Creator<DeleteBlockingFileSystem> CREATOR = new p0();

    /* renamed from: e, reason: collision with root package name */
    public final FileSystem f199391e;

    public DeleteBlockingFileSystem(FileSystem fs5) {
        kotlin.jvm.internal.o.g(fs5, "fs");
        this.f199391e = fs5;
    }

    @Override // com.tencent.mm.vfs.a0
    public Object b(Map env) {
        kotlin.jvm.internal.o.g(env, "env");
        Object objB = this.f199391e.b(env);
        kotlin.jvm.internal.o.f(objB, "configure(...)");
        return new q0(this, (q2) objB);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        e8.t(dest, DeleteBlockingFileSystem.class, 1);
        dest.writeParcelable(this.f199391e, i16);
    }

    public DeleteBlockingFileSystem(Parcel parcel, kotlin.jvm.internal.i iVar) {
        e8.a(parcel, DeleteBlockingFileSystem.class, 1);
        Parcelable parcelable = parcel.readParcelable(DeleteBlockingFileSystem.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable);
        this.f199391e = (FileSystem) parcelable;
    }
}
