package com.tencent.liteav.videoproducer.capture;

import java.util.Comparator;

/* loaded from: classes13.dex */
final /* synthetic */ class e implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    private static final e f28607a = new e();

    private e() {
    }

    public static Comparator a() {
        return f28607a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((com.tencent.liteav.videoproducer.a.a) obj).f28521b - ((com.tencent.liteav.videoproducer.a.a) obj2).f28521b;
    }
}
