package g25;

import android.app.Dialog;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f235316d;

    public d(Dialog dialog) {
        this.f235316d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f235316d.dismiss();
    }
}
