package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class h implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final h f27938a = new h();

    private h() {
    }

    public static Callable a() {
        return f27938a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Build.SUPPORTED_ABIS;
    }
}
