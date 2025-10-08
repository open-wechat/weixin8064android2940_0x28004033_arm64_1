package h25;

import android.app.Dialog;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f258577d;

    public f(Dialog dialog) {
        this.f258577d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f258577d.dismiss();
    }
}
