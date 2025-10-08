package com.tencent.liteav.base.system;

import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class f implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final f f27936a = new f();

    private f() {
    }

    public static Callable a() {
        return f27936a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return a.c();
    }
}
