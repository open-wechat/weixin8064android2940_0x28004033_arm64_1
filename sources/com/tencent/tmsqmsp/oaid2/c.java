package com.tencent.tmsqmsp.oaid2;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Executor f202168a = Executors.newSingleThreadExecutor(new x0());

    public static void a(Runnable runnable) {
        if (runnable != null) {
            f202168a.execute(runnable);
        }
    }
}
