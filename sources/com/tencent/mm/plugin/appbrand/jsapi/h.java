package com.tencent.mm.plugin.appbrand.jsapi;

import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: d, reason: collision with root package name */
    public String f76479d;

    public h() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public final String k() {
        Field field;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f76479d)) {
            try {
                Class<?> cls = getClass();
                try {
                    try {
                        field = (Field) hn5.b.a(cls.getField("NAME"));
                    } catch (NoSuchFieldException e16) {
                        Class<?> superclass = cls;
                        do {
                            try {
                                field = (Field) hn5.b.a(superclass.getDeclaredField("NAME"));
                            } catch (NoSuchFieldException unused) {
                                superclass = superclass.getSuperclass();
                            }
                        } while (superclass != null);
                        throw new hn5.c(e16);
                    }
                    this.f76479d = (String) new hn5.b(field.getType(), field.get(cls)).f263458b;
                } catch (Exception e17) {
                    throw new hn5.c(e17);
                }
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.BaseJsApi", "getName exp = %s", com.tencent.mm.sdk.platformtools.c4.c(e18));
            }
        }
        return this.f76479d;
    }
}
