package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f82492d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f82493e;

    /* renamed from: f, reason: collision with root package name */
    public int f82494f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f82495g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f82496h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f82497i;

    public g(di5.a decorViewProvider, Runnable viewTreeLayoutCompletedCallback) {
        kotlin.jvm.internal.o.g(decorViewProvider, "decorViewProvider");
        kotlin.jvm.internal.o.g(viewTreeLayoutCompletedCallback, "viewTreeLayoutCompletedCallback");
        this.f82492d = decorViewProvider;
        this.f82493e = viewTreeLayoutCompletedCallback;
        this.f82495g = oh5.h.a(new f(this));
        this.f82496h = oh5.h.a(d.f82480d);
        this.f82497i = new AtomicBoolean(false);
    }

    public final void a() {
        ViewTreeObserver viewTreeObserver;
        View view = (View) this.f82492d.invoke();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        ((q3) ((oh5.n) this.f82496h).getValue()).removeCallbacks((Runnable) ((oh5.n) this.f82495g).getValue());
    }

    public final void b() {
        View view = (View) this.f82492d.invoke();
        ViewTreeObserver viewTreeObserver = view != null ? view.getViewTreeObserver() : null;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            this.f82493e.run();
        } else {
            viewTreeObserver.addOnGlobalLayoutListener(this);
            ((q3) ((oh5.n) this.f82496h).getValue()).postDelayed((Runnable) ((oh5.n) this.f82495g).getValue(), 100L);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16 = this.f82494f + 1;
        this.f82494f = i16;
        if (i16 < 2 || this.f82497i.getAndSet(true)) {
            return;
        }
        a();
        this.f82493e.run();
    }
}
