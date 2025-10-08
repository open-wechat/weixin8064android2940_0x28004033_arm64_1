package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class k implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final k f27941a = new k();

    private k() {
    }

    public static Callable a() {
        return f27941a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Build.BRAND;
    }
}
