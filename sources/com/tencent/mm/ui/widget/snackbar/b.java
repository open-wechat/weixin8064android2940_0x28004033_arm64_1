package com.tencent.mm.ui.widget.snackbar;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f199051d;

    public b(c cVar) {
        this.f199051d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnackContainer snackContainer = this.f199051d.f199052d.f199060a;
        Runnable runnable = snackContainer.f199049f;
        snackContainer.removeCallbacks(runnable);
        ((k) runnable).run();
    }
}
