package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final x7 f199929d = new x7();

    public x7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AbstractFileSystem[] abstractFileSystemArr = y7.f199943a;
        return new QuotaFileSystem(it, 256 * 1048576, 1048576 * 512, 90 * 86400000, true, "${target},${threshold},${expire}");
    }
}
