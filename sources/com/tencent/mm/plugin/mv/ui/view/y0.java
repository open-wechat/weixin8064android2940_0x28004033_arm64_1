package com.tencent.mm.plugin.mv.ui.view;

import android.app.ProgressDialog;

/* loaded from: classes10.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143171d;

    public y0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143171d = musicMVCardChooseView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProgressDialog progressDialog;
        if (c0.f142978e == this.f143171d.f142833y0 || (progressDialog = this.f143171d.f142817p0) == null) {
            return;
        }
        progressDialog.show();
    }
}
