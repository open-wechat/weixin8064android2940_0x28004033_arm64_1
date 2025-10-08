package uw0;

import android.view.View;

/* loaded from: classes.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f376408d;

    public y(View view) {
        this.f376408d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f376408d.requestLayout();
    }
}
