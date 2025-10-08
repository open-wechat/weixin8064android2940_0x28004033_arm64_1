package com.tencent.liteav.base;

import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
final /* synthetic */ class a implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private static final a f27810a = new a();

    private a() {
    }

    public static Callable a() {
        return f27810a;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return PathUtils.setPrivateDataDirectorySuffixInternal();
    }
}
