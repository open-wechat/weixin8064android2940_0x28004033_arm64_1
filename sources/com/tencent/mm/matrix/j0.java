package com.tencent.mm.matrix;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final j0 f64712d = new j0();

    public j0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        oh5.g gVar = n0.f64816a;
        Field declaredField = ((Class) ((oh5.n) n0.f64817b).getValue()).getDeclaredField("mAnimationHandles");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(((oh5.n) n0.f64816a).getValue());
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.LinkedHashMap<*, *>{ kotlin.collections.TypeAliasesKt.LinkedHashMap<*, *> }");
        return (LinkedHashMap) obj;
    }
}
