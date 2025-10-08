package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final /* synthetic */ class q3$$m0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        return String.valueOf(Thread.currentThread().getContextClassLoader());
    }
}
