package gr4;

import android.widget.ProgressBar;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f255506d;

    public d(ProgressBar progressBar) {
        this.f255506d = progressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f255506d.setVisibility(8);
    }
}
