package com.tencent.liteav.base.system;

import android.os.Build;
import java.util.concurrent.Callable;

/* loaded from: classes14.dex */
final /* synthetic */ class m implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final m f27943a = new m();

    private m() {
    }

    public static Callable a() {
        return f27943a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Build.HARDWARE;
    }
}
