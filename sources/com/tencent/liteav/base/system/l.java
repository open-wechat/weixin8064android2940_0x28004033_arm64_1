package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class l implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final l f27942a = new l();

    private l() {
    }

    public static Callable a() {
        return f27942a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Build.MANUFACTURER;
    }
}
