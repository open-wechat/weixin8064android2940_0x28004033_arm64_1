package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public enum eb {
    ;

    public static void a(int i16, z6 z6Var) {
        b(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(i16), z6Var);
    }

    public static void b(final String str, z6 z6Var) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PrepareQuickAccess", "toast: %s, step:%s", str, z6Var.getClass().getName());
        if (z6Var.d()) {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.eb$$a
                @Override // java.lang.Runnable
                public final void run() {
                    co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, str, 0).show();
                }
            });
        }
    }

    public static eb valueOf(String str) {
        s.e.a(Enum.valueOf(eb.class, str));
        return null;
    }
}
