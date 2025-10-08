package com.tencent.mm.feature.performance;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: classes11.dex */
public final class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f63661d;

    /* renamed from: e, reason: collision with root package name */
    public final int f63662e;

    /* renamed from: f, reason: collision with root package name */
    public long f63663f;

    public m3(String scope, int i16) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f63661d = scope;
        this.f63662e = i16;
    }

    public final void a() {
        this.f63663f = SystemClock.uptimeMillis();
        l3 l3Var = r4.f63713h;
        ((Handler) ((oh5.n) r4.f63714i).getValue()).postDelayed(this, this.f63662e * 60000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03ef A[Catch: all -> 0x0419, TRY_LEAVE, TryCatch #2 {all -> 0x0419, blocks: (B:89:0x039f, B:91:0x03e7, B:93:0x03ef), top: B:112:0x039f }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x041f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.performance.m3.run():void");
    }
}
