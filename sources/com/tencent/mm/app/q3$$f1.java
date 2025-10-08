package com.tencent.mm.app;

import android.os.Process;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class q3$$f1 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        return z.f51272c + "(" + Process.myPid() + ")";
    }
}
