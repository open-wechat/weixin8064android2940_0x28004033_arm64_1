package com.tencent.mm.app;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final /* synthetic */ class q3$$f implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String str2 = vj0.a.f383346f;
        if (str == null) {
            return null;
        }
        return str.equals(str2) ? str : String.format("%s(%s)", str, str2);
    }
}
