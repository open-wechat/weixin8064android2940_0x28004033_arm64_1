package com.tencent.mm.plugin.appbrand.report.quality;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class x0 implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public static final x0 f83297d = new x0();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
