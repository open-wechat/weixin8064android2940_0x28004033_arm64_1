package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final /* synthetic */ class q3$$n0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String strA = fh0.a.a();
        return strA.length() > 1024 ? strA.substring(0, 1024) : strA;
    }
}
