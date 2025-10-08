package com.tencent.mm.plugin.gif;

import android.os.SystemClock;

/* loaded from: classes14.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f133665d;

    public f(k kVar) {
        this.f133665d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f133665d;
        if ((kVar.f133671d || kVar.f133684t == 0) && SystemClock.uptimeMillis() >= kVar.A) {
            kVar.f133689y = System.currentTimeMillis();
            kVar.I = true;
            kVar.invalidateSelf();
            x xVar = kVar.F;
            if (xVar != null) {
                xVar.invalidate();
            }
        }
    }
}
