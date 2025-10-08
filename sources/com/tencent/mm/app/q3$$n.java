package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final /* synthetic */ class q3$$n implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = com.tencent.mm.sdk.platformtools.z.f182618c;
        String str2 = vj0.a.f383345e;
        if (str == null) {
            return null;
        }
        return str.equals(str2) ? str : String.format("%s(%s)", str, str2);
    }
}
