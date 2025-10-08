package com.tencent.mm.plugin.fav.ui.detail;

import android.app.Dialog;

/* loaded from: classes3.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95117d;

    public d2(FavoriteVideoPlayUI favoriteVideoPlayUI, Dialog dialog) {
        this.f95117d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95117d.dismiss();
    }
}
