package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Boolean[] f72339d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f72340e;

    /* renamed from: f */
    public final /* synthetic */ View[] f72341f;

    /* renamed from: g */
    public final /* synthetic */ Long[] f72342g;

    public b0(Boolean[] boolArr, com.tencent.mm.plugin.appbrand.page.h7 h7Var, View[] viewArr, Long[] lArr) {
        this.f72339d = boolArr;
        this.f72340e = h7Var;
        this.f72341f = viewArr;
        this.f72342g = lArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f72339d[0].booleanValue()) {
            return;
        }
        c0 c0Var = c0.f72602a;
        ProgressBar progressBarA = (ProgressBar) c0.f72603b.pollFirst();
        if (progressBarA == null) {
            progressBarA = c0Var.a();
        }
        int iB = fi5.d.b(progressBarA.getContext().getResources().getDisplayMetrics().density * 36);
        progressBarA.setLayoutParams(new ViewGroup.LayoutParams(iB, iB));
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f72340e;
        View[] viewArr = this.f72341f;
        Long[] lArr = this.f72342g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntryPageFastLoadHelper", "tryFastLoadEntryPage, show promptView, appId[" + h7Var.T1().f70470m + "] " + h7Var, null);
        viewArr[0] = progressBarA;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        lArr[0] = Long.valueOf(SystemClock.elapsedRealtime());
        h7Var.V.e(progressBarA, 10000L);
        h7Var.T1().m0();
    }
}
