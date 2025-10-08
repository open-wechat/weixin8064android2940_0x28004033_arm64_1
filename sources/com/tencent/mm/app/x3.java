package com.tencent.mm.app;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes11.dex */
public abstract class x3 {

    /* renamed from: a, reason: collision with root package name */
    public static final ScheduledExecutorService f51253a = Executors.newScheduledThreadPool(2, new w3());

    public static void a(Runnable runnable) {
        f51253a.execute(runnable);
    }
}
