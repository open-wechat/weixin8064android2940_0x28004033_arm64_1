package com.tencent.mm.app;

import com.tencent.xwebsdk.BuildConfig;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class q3$$t0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Integer.valueOf(BuildConfig.SDK_VERSION_CODE);
    }
}
