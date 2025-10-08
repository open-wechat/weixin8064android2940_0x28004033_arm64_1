package com.tencent.liteav.base.system;

import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class e implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final e f27935a = new e();

    private e() {
    }

    public static Callable a() {
        return f27935a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return a.b();
    }
}
