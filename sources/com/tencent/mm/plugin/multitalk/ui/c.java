package com.tencent.mm.plugin.multitalk.ui;

import android.widget.GridLayout;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f141467d;

    /* renamed from: e */
    public final /* synthetic */ GridLayout f141468e;

    public c(h hVar, GridLayout gridLayout) {
        this.f141467d = hVar;
        this.f141468e = gridLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int measuredWidth = this.f141468e.getMeasuredWidth();
        h hVar = this.f141467d;
        hVar.f141479z = measuredWidth;
        h.x(hVar);
    }
}
