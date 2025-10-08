package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z10 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128444d;

    public z10(t40 t40Var) {
        this.f128444d = t40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f128444d.findViewById(R.id.e7m).performClick();
    }
}
