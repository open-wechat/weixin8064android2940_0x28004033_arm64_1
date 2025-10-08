package com.tencent.liteav.base.system;

import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final d f27934a = new d();

    private d() {
    }

    public static Callable a() {
        return f27934a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return a.a();
    }
}
