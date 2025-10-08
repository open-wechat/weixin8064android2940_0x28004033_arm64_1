package fe2;

import android.view.View;

/* loaded from: classes2.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f228392d;

    public z(View view) {
        this.f228392d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f228392d.animate().alpha(1.0f).setDuration(500L).start();
    }
}
