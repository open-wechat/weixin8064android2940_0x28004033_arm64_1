package g25;

import android.app.Dialog;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f235317d;

    public e(Dialog dialog) {
        this.f235317d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f235317d.dismiss();
    }
}
