package com.tencent.mm.plugin.fav.ui.detail;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95155d;

    public k1(FavoriteSightDetailUI favoriteSightDetailUI, Dialog dialog) {
        this.f95155d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95155d.dismiss();
    }
}
