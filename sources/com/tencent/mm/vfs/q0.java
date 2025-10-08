package com.tencent.mm.vfs;

import java.util.Locale;

/* loaded from: classes10.dex */
public final class q0 extends o8 {

    /* renamed from: f */
    public final q2 f199818f;

    /* renamed from: g */
    public final /* synthetic */ DeleteBlockingFileSystem f199819g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(DeleteBlockingFileSystem deleteBlockingFileSystem, q2 fs5) {
        super(fs5);
        kotlin.jvm.internal.o.g(fs5, "fs");
        this.f199819g = deleteBlockingFileSystem;
        this.f199818f = fs5;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public boolean F(String fromPath, q2 toFS, String toPath) {
        kotlin.jvm.internal.o.g(fromPath, "fromPath");
        kotlin.jvm.internal.o.g(toFS, "toFS");
        kotlin.jvm.internal.o.g(toPath, "toPath");
        String lowerCase = fromPath.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (wk5.i0.w(lowerCase, "android/data/com.tencent.mm/", false)) {
            return super.F(fromPath, toFS, toPath);
        }
        AssertionError assertionError = new AssertionError("File move rejected: " + fromPath + " [" + this.f199818f + "] -> " + toPath + " [" + toFS + ']');
        if (vs4.c.a()) {
            throw assertionError;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.sdk.platformtools.m2.n("VFS.SystemDirectoryBlocker", assertionError, "File move rejected", new Object[0]);
        return false;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean e(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        String lowerCase = path.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (wk5.i0.w(lowerCase, "android/data/com.tencent.mm/", false)) {
            return super.e(path);
        }
        AssertionError assertionError = new AssertionError("File delete rejected: " + path + " [" + this.f199818f + ']');
        if (vs4.c.a()) {
            throw assertionError;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.sdk.platformtools.m2.n("VFS.SystemDirectoryBlocker", assertionError, "File delete rejected", new Object[0]);
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199819g;
    }
}
