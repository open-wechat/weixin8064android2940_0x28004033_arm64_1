package com.tencent.mm.plugin.appbrand.report;

import android.os.Build;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f82728d = new a0();

    public a0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return "android-" + Build.VERSION.SDK_INT;
    }
}
