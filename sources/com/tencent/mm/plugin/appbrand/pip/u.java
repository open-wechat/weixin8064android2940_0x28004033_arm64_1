package com.tencent.mm.plugin.appbrand.pip;

import android.view.View;

/* loaded from: classes8.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f82458d;

    public u(y yVar) {
        this.f82458d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        o0 o0Var = this.f82458d.f82471a;
        l61.l lVar = o0Var.f82433l;
        if (lVar == null || (view = o0Var.f82431j) == null) {
            return;
        }
        lVar.c(view, null);
    }
}
