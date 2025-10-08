package ko1;

import android.view.View;

/* loaded from: classes4.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f292264d;

    public n0(View view) {
        this.f292264d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f292264d.setEnabled(true);
    }
}
