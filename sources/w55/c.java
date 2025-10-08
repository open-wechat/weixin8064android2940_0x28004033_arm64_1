package w55;

import android.view.View;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f389068d;

    public c(View view) {
        this.f389068d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f389068d.setClickable(true);
    }
}
