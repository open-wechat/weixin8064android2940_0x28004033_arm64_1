package com.tencent.mm.plugin.appbrand.report;

import android.os.Build;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x f83330d = new x();

    public x() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Build.MANUFACTURER + '-' + vn.w0.m();
    }
}
