package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.view.View;
import android.widget.ProgressBar;

/* loaded from: classes6.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Boolean[] f86916d;

    /* renamed from: e */
    public final /* synthetic */ Long[] f86917e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f86918f;

    /* renamed from: g */
    public final /* synthetic */ View[] f86919g;

    public z(Boolean[] boolArr, Long[] lArr, com.tencent.mm.plugin.appbrand.page.h7 h7Var, View[] viewArr) {
        this.f86916d = boolArr;
        this.f86917e = lArr;
        this.f86918f = h7Var;
        this.f86919g = viewArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f86916d[0] = Boolean.TRUE;
        if (this.f86917e[0].longValue() > 0) {
            long jLongValue = this.f86917e[0].longValue();
            StringBuilder sb6 = new StringBuilder("tryFastLoadEntryPage, onReady called with promptView shown, appId[");
            sb6.append(this.f86918f.T1().f70470m);
            sb6.append("], time diff: ");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - jLongValue);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntryPageFastLoadHelper", sb6.toString(), null);
        }
        View view = this.f86919g[0];
        if (view != null) {
            com.tencent.mm.plugin.appbrand.ui.t5.c(view);
            ProgressBar progressBar = view instanceof ProgressBar ? (ProgressBar) view : null;
            if (progressBar != null) {
                c0.f72603b.add(progressBar);
            }
        }
    }
}
