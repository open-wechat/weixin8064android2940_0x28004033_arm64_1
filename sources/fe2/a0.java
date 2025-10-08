package fe2;

import android.view.View;

/* loaded from: classes2.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f228017d;

    public a0(View view) {
        this.f228017d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f228017d.animate().alpha(1.0f).setDuration(500L).start();
    }
}
