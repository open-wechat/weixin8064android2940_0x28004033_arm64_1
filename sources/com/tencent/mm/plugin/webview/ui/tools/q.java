package com.tencent.mm.plugin.webview.ui.tools;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final Interpolator f176596d;

    /* renamed from: e */
    public final int f176597e;

    /* renamed from: f */
    public final int f176598f;

    /* renamed from: g */
    public final long f176599g;

    /* renamed from: h */
    public boolean f176600h = true;

    /* renamed from: i */
    public long f176601i = -1;

    /* renamed from: m */
    public int f176602m = -1;

    /* renamed from: n */
    public final /* synthetic */ LogoWebViewWrapper f176603n;

    public q(LogoWebViewWrapper logoWebViewWrapper, int i16, int i17, long j16) {
        this.f176603n = logoWebViewWrapper;
        this.f176598f = i16;
        this.f176597e = i17;
        this.f176596d = logoWebViewWrapper.f173564q ? new AccelerateInterpolator() : new DecelerateInterpolator();
        this.f176599g = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f176601i;
        int i16 = this.f176597e;
        LogoWebViewWrapper logoWebViewWrapper = this.f176603n;
        if (j16 == -1) {
            this.f176601i = System.currentTimeMillis();
        } else {
            long j17 = this.f176599g;
            long jMax = j17 > 0 ? Math.max(Math.min(((System.currentTimeMillis() - this.f176601i) * 1000) / j17, 1000L), 0L) : 500L;
            int iRound = this.f176598f - Math.round((r0 - i16) * this.f176596d.getInterpolation(jMax / 1000.0f));
            this.f176602m = iRound;
            logoWebViewWrapper.a(iRound);
            p pVar = logoWebViewWrapper.f173566s;
            if (pVar != null) {
                ((l7) pVar).c(this.f176602m, false);
            }
        }
        if (!this.f176600h || i16 == this.f176602m) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.m(logoWebViewWrapper, this);
    }
}
