package com.tencent.mm.plugin.gif;

import android.os.SystemClock;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f133719d;

    public q(u uVar) {
        this.f133719d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f133719d;
        if (uVar.f133725e) {
            return;
        }
        if ((uVar.f133724d || uVar.f133742y == 0) && SystemClock.uptimeMillis() >= uVar.F) {
            uVar.D = System.currentTimeMillis();
            uVar.K = true;
            uVar.invalidateSelf();
        }
    }
}
