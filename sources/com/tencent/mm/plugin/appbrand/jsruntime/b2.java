package com.tencent.mm.plugin.appbrand.jsruntime;

/* loaded from: classes8.dex */
public final class b2 implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79065d;

    public b2(int i16) {
        this.f79065d = i16;
    }

    @Override // di5.q
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer invoke(String appId, String rootDir, com.tencent.mm.vfs.x1 dir) throws NumberFormatException {
        int i16;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        kotlin.jvm.internal.o.g(dir, "dir");
        Iterable<com.tencent.mm.vfs.x1> iterableD = dir.d();
        int i17 = 0;
        if (iterableD != null) {
            int i18 = 0;
            for (com.tencent.mm.vfs.x1 x1Var : iterableD) {
                String name = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                String name2 = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name2, "name");
                if (wk5.n0.y(name2, ".", false)) {
                    kotlin.jvm.internal.o.f(name2, "name");
                    name = (String) wk5.n0.b0(name2, new String[]{"."}, false, 0, 6, null).get(0);
                }
                try {
                    String strSubstring = name.substring(1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    wk5.a.a(10);
                    i16 = Integer.parseInt(strSubstring, 10);
                } catch (NumberFormatException unused) {
                    i16 = -1;
                }
                if (i16 == this.f79065d) {
                    x1Var.a();
                    i18++;
                }
            }
            i17 = i18;
        }
        return Integer.valueOf(i17);
    }
}
