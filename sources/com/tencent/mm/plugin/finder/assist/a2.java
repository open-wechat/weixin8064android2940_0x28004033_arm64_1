package com.tencent.mm.plugin.finder.assist;

import java.util.List;

/* loaded from: classes9.dex */
public final class a2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a2 f96508a = new a2();

    /* renamed from: b, reason: collision with root package name */
    public static final z1 f96509b;

    /* renamed from: c, reason: collision with root package name */
    public static final List f96510c;

    static {
        z1 z1Var = new z1(1253L, 37L, "Finder_UploadBigFileConfig");
        f96509b = z1Var;
        f96510c = ph5.b0.c(z1Var);
    }

    public final void a(z1 config) {
        kotlin.jvm.internal.o.g(config, "config");
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        kotlin.jvm.internal.o.d(r4VarG);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = config.f97241c;
        r4VarG.putLong(str, jCurrentTimeMillis);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCrashChecker", "mark " + str, null);
    }
}
