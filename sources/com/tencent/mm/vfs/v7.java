package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class v7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final v7 f199904d = new v7();

    public v7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AbstractFileSystem[] abstractFileSystemArr = y7.f199943a;
        long j16 = 7 * 86400000;
        ExpireFileSystem expireFileSystem = new ExpireFileSystem(new QuotaFileSystem(it, 256 * 1048576, 1048576 * 512, j16, true, "${target},${threshold},${expire}"), j16, "${expire}");
        expireFileSystem.a("${name}", q1.f199820a);
        return expireFileSystem;
    }
}
