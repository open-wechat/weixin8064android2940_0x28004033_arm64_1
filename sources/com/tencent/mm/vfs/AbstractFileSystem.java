package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public abstract class AbstractFileSystem implements FileSystem {

    /* renamed from: d */
    public x5 f199365d = null;

    public AbstractFileSystem a(String str, v5 v5Var) {
        this.f199365d = v5Var == null ? null : new d3(str, v5Var);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
