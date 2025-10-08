package com.tencent.mm.plugin.finder.ui;

import android.view.View;

/* loaded from: classes9.dex */
public final class m3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderCreateContactUI f121809d;

    public m3(FinderCreateContactUI finderCreateContactUI) {
        this.f121809d = finderCreateContactUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCreateContactUI finderCreateContactUI = this.f121809d;
        View view = finderCreateContactUI.f120849q;
        if (view != null) {
            finderCreateContactUI.U = view.getMeasuredHeight();
        } else {
            kotlin.jvm.internal.o.o("scrollContainer");
            throw null;
        }
    }
}
