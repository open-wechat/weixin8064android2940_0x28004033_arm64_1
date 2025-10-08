package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public final class g0 extends m0 {

    /* renamed from: e */
    public final List f199630e;

    /* renamed from: f */
    public final /* synthetic */ DBFileMultiplexFileSystem f199631f;

    public g0(DBFileMultiplexFileSystem dBFileMultiplexFileSystem, q2 dbFs, q2 fbFs) {
        kotlin.jvm.internal.o.g(dbFs, "dbFs");
        kotlin.jvm.internal.o.g(fbFs, "fbFs");
        this.f199631f = dBFileMultiplexFileSystem;
        this.f199630e = ph5.c0.i(fbFs, dbFs);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199630e;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String path, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        List list = this.f199630e;
        if (i16 != 0 && ph5.v.g(j0.f199694a, path, 0, 0, 6, null) >= 0) {
            return (q2) list.get(1);
        }
        return (q2) list.get(0);
    }

    @Override // com.tencent.mm.vfs.m0
    public Iterable J(String path, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        int iG = ph5.v.g(j0.f199694a, path, 0, 0, 6, null);
        List list = this.f199630e;
        if (iG >= 0) {
            Set setSingleton = Collections.singleton(list.get(1));
            kotlin.jvm.internal.o.f(setSingleton, "singleton(...)");
            return setSingleton;
        }
        Set setSingleton2 = Collections.singleton(list.get(0));
        kotlin.jvm.internal.o.f(setSingleton2, "singleton(...)");
        return setSingleton2;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199631f;
    }
}
