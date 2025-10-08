package io2;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f271724d;

    public k(p pVar) {
        this.f271724d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        p pVar = this.f271724d;
        View decorView = pVar.f271730d.getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView).addView(pVar.f271733g, layoutParams);
        pVar.f271733g.setVisibility(8);
    }
}
