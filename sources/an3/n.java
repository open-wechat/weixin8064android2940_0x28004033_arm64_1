package an3;

import android.view.View;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f4704d;

    public n(View view) {
        this.f4704d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f4704d;
        if (view != null) {
            view.requestLayout();
        }
    }
}
