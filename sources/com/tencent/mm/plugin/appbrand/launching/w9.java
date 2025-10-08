package com.tencent.mm.plugin.appbrand.launching;

import java.io.IOException;

/* loaded from: classes8.dex */
public final class w9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModularizingPkgBatchLoadTransaction$IPCCallArgs f80427d;

    public w9(ModularizingPkgBatchLoadTransaction$IPCCallArgs modularizingPkgBatchLoadTransaction$IPCCallArgs) {
        this.f80427d = modularizingPkgBatchLoadTransaction$IPCCallArgs;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.f80427d.f79587n.close();
    }
}
