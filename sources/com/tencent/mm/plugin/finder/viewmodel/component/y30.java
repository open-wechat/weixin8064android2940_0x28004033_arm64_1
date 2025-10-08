package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes2.dex */
public final class y30 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128353d;

    public y30(t40 t40Var) {
        this.f128353d = t40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f128353d.f127842g;
        if (view != null) {
            view.performClick();
        } else {
            kotlin.jvm.internal.o.o("finderPosBtn");
            throw null;
        }
    }
}
