package h25;

import android.app.Dialog;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f258576d;

    public e(Dialog dialog) {
        this.f258576d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f258576d.dismiss();
    }
}
