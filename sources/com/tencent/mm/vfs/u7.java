package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class u7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final u7 f199897d = new u7();

    public u7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AccessLogFileSystem accessLogFileSystem = new AccessLogFileSystem(it, 0, "${logFlags}");
        accessLogFileSystem.f199365d = new m3("${name}");
        return accessLogFileSystem;
    }
}
