package com.tencent.mm.matrix;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m0 f64718d = new m0();

    public m0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        oh5.g gVar = n0.f64816a;
        Field declaredField = ((Class) ((oh5.n) n0.f64817b).getValue()).getDeclaredField("mAnimationObjs");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(((oh5.n) n0.f64816a).getValue());
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.LinkedHashMap<*, *>{ kotlin.collections.TypeAliasesKt.LinkedHashMap<*, *> }");
        return (LinkedHashMap) obj;
    }
}
