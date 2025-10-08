package com.tencent.mm.plugin.scanner.view;

import android.animation.AnimatorSet;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f150633d;

    public v(t tVar) {
        this.f150633d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f150633d;
        AnimatorSet animatorSet = tVar.f150614b;
        tVar.f150614b = null;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
