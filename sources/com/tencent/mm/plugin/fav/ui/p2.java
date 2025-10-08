package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavFinderFilterUI f95646e;

    public p2(Dialog dialog, FavFinderFilterUI favFinderFilterUI) {
        this.f95645d = dialog;
        this.f95646e = favFinderFilterUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Dialog dialog = this.f95645d;
        if (dialog != null) {
            dialog.dismiss();
        }
        FavFinderFilterUI favFinderFilterUI = this.f95646e;
        com.tencent.mm.ui.widget.snackbar.j.b(favFinderFilterUI.getString(R.string.c9u), null, favFinderFilterUI, null, null);
        com.tencent.mm.sdk.platformtools.x3.i(new o2(favFinderFilterUI), 2000L);
    }
}
