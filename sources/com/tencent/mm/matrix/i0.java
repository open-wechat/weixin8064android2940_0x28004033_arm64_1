package com.tencent.mm.matrix;

import java.lang.reflect.Field;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f64711d = new i0();

    public i0() {
        super(0);
    }

    @Override // di5.a
    public final Object invoke() throws NoSuchFieldException, SecurityException {
        Field declaredField = Class.forName("android.view.InsetsController").getDeclaredField("PROMOTION");
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }
}
