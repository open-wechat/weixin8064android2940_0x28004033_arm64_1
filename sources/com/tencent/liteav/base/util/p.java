package com.tencent.liteav.base.util;

import com.tencent.liteav.base.util.l;

/* loaded from: classes13.dex */
final /* synthetic */ class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final l.a f27992a;

    private p(l.a aVar) {
        this.f27992a = aVar;
    }

    public static Runnable a(l.a aVar) {
        return new p(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a aVar = this.f27992a;
        l.this.f27979a.execute(aVar.f27983b);
    }
}
