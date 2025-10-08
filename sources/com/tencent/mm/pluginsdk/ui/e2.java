package com.tencent.mm.pluginsdk.ui;

import android.content.res.Resources;

/* loaded from: classes.dex */
public class e2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f2 f180376d;

    public e2(f2 f2Var, MultiSelectContactView multiSelectContactView) {
        this.f180376d = f2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        f2 f2Var = this.f180376d;
        MultiSelectContactView multiSelectContactView = f2Var.f180405e;
        int i16 = MultiSelectContactView.f179491x;
        multiSelectContactView.i();
        f2Var.f180405e.h();
    }
}
