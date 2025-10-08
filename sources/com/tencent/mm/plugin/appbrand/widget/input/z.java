package com.tencent.mm.plugin.appbrand.widget.input;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f86470d;

    public z(a0 a0Var) {
        this.f86470d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f86470d;
        WeakReference weakReference = a0Var.f86018a.f86339o;
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandInputInvokeHandler", "postDelayed scroll up found page is null", null);
            return;
        }
        c1.b(weakReference).e(a0Var.f86018a.f86340p, false, false);
        p0 p0Var = a0Var.f86018a;
        boolean z16 = x8.f182599a;
        p0Var.f86344t = SystemClock.elapsedRealtime();
    }
}
