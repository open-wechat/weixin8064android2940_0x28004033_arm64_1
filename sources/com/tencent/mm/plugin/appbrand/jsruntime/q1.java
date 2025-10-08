package com.tencent.mm.plugin.appbrand.jsruntime;

/* loaded from: classes8.dex */
public final class q1 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79119d;

    public q1(int i16) {
        this.f79119d = i16;
    }

    @Override // di5.p
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer invoke(String rootDir, com.tencent.mm.vfs.x1 dir) throws NumberFormatException {
        int i16;
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        kotlin.jvm.internal.o.g(dir, "dir");
        Iterable<com.tencent.mm.vfs.x1> iterableD = dir.d();
        int i17 = 0;
        if (iterableD != null) {
            for (com.tencent.mm.vfs.x1 x1Var : iterableD) {
                try {
                    String name = x1Var.f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    String strSubstring = name.substring(1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    wk5.a.a(10);
                    i16 = Integer.parseInt(strSubstring, 10);
                } catch (NumberFormatException unused) {
                    i16 = -1;
                }
                if (i16 == this.f79119d) {
                    x1Var.a();
                    i17++;
                }
            }
        }
        return Integer.valueOf(i17);
    }
}
