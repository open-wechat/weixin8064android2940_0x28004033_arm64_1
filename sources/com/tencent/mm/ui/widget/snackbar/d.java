package com.tencent.mm.ui.widget.snackbar;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f199053d;

    public d(e eVar) {
        this.f199053d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnackContainer snackContainer = this.f199053d.f199054d.f199060a;
        Runnable runnable = snackContainer.f199049f;
        snackContainer.removeCallbacks(runnable);
        ((k) runnable).run();
    }
}
