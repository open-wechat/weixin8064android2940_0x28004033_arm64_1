package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class w7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final w7 f199915d = new w7();

    public w7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AbstractFileSystem[] abstractFileSystemArr = y7.f199943a;
        ExpireFileSystem expireFileSystem = new ExpireFileSystem(it, 7 * 86400000, "${expire}");
        expireFileSystem.a("${name}", q1.f199820a);
        return expireFileSystem;
    }
}
