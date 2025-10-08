package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class o implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final o f27945a = new o();

    private o() {
    }

    public static Callable a() {
        return f27945a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }
}
