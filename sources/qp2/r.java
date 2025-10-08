package qp2;

import android.widget.ProgressBar;

/* loaded from: classes3.dex */
public final class r extends s {

    /* renamed from: b, reason: collision with root package name */
    public ProgressBar f338766b;

    @Override // qp2.s
    public void a() {
        ProgressBar progressBar = this.f338766b;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(8);
    }

    @Override // qp2.s
    public void b() {
        ProgressBar progressBar = this.f338766b;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(0);
    }
}
