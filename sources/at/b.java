package at;

import android.app.Dialog;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f9016d;

    public b(Dialog dialog) {
        this.f9016d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9016d.dismiss();
    }
}
