package com.tencent.mm.matrix;

import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final h f64705d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws NoSuchFieldException, SecurityException {
        oh5.g gVar = i.f64708a;
        Field declaredField = ((Class) ((oh5.n) i.f64708a).getValue()).getDeclaredField("mContext");
        declaredField.setAccessible(true);
        return declaredField;
    }
}
