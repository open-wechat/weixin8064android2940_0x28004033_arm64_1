package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o10 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127245d;

    public o10(t40 t40Var) {
        this.f127245d = t40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f127245d.findViewById(R.id.e7m).performClick();
    }
}
