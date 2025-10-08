package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes2.dex */
public final class s10 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127719d;

    public s10(t40 t40Var) {
        this.f127719d = t40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f127719d.f127842g;
        if (view != null) {
            view.performClick();
        } else {
            kotlin.jvm.internal.o.o("finderPosBtn");
            throw null;
        }
    }
}
