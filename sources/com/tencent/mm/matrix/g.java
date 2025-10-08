package com.tencent.mm.matrix;

import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final g f64703d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public final Object invoke() throws NoSuchFieldException, SecurityException {
        oh5.g gVar = i.f64708a;
        Field declaredField = ((Class) ((oh5.n) i.f64708a).getValue()).getDeclaredField("sInstance");
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }
}
