package com.tencent.mm.app;

import java.util.concurrent.Callable;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public final /* synthetic */ class q3$$a0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (XWalkEnvironment.p()) {
            return Integer.valueOf(XWalkEnvironment.k());
        }
        return -1;
    }
}
