package com.tencent.mm.plugin.fav.ui.detail;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95153d;

    public k(FavoriteFileDetailUI favoriteFileDetailUI, Dialog dialog) {
        this.f95153d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95153d.dismiss();
    }
}
