package com.tencent.liteav.audio2;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
final /* synthetic */ class g implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final e f27797a;

    private g(e eVar) {
        this.f27797a = eVar;
    }

    public static Executor a(e eVar) {
        return new g(eVar);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f27797a.f27793h.a(runnable);
    }
}
