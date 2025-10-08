package com.tencent.liteav.base.system;

import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class g implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final g f27937a = new g();

    private g() {
    }

    public static Callable a() {
        return f27937a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return q.a(LiteavSystemInfo.sAppPackageName.a());
    }
}
