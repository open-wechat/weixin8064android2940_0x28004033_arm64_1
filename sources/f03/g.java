package f03;

import android.view.View;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f224821d;

    public g(View view) {
        this.f224821d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f224821d.clearAnimation();
    }
}
