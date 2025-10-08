package w94;

import android.view.View;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f389980d;

    public c(View view) {
        this.f389980d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f389980d.performClick();
    }
}
