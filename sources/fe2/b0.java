package fe2;

import android.view.View;

/* loaded from: classes2.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f228029d;

    public b0(View view) {
        this.f228029d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f228029d;
        view.post(new a0(view));
    }
}
