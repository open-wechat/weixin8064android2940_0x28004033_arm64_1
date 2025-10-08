package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
public final class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f79973d;

    public o2(kotlinx.coroutines.q qVar) {
        this.f79973d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.q qVar = this.f79973d;
        if (((kotlinx.coroutines.r) qVar).m()) {
            ((kotlinx.coroutines.r) qVar).d(new TimeoutException());
        }
    }
}
