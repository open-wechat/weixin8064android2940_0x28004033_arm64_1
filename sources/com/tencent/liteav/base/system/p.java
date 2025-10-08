package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class p implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final p f27946a = new p();

    private p() {
    }

    public static Callable a() {
        return f27946a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Build.BOARD;
    }
}
