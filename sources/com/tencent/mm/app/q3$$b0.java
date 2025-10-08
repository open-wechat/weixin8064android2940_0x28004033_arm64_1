package com.tencent.mm.app;

import java.util.concurrent.Callable;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public final /* synthetic */ class q3$$b0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Boolean.valueOf(XWalkEnvironment.e());
    }
}
