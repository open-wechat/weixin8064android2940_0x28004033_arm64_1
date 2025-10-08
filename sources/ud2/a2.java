package ud2;

import android.view.View;

/* loaded from: classes3.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f372181d;

    public a2(View view) {
        this.f372181d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f372181d.invalidate();
    }
}
