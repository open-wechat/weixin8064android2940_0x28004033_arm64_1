package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class n implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final n f27944a = new n();

    private n() {
    }

    public static Callable a() {
        return f27944a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Build.VERSION.RELEASE;
    }
}
