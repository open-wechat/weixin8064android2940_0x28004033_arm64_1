package com.tencent.mm.ui.widget.snackbar;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnackContainer f199067d;

    public k(SnackContainer snackContainer) {
        this.f199067d = snackContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnackContainer snackContainer = this.f199067d;
        if (snackContainer.getVisibility() == 0) {
            snackContainer.startAnimation(snackContainer.f199048e);
        }
    }
}
