package com.tencent.mm.plugin.appbrand.report;

import android.os.Build;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z f83338d = new z();

    public z() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return "android-" + Build.MANUFACTURER;
    }
}
