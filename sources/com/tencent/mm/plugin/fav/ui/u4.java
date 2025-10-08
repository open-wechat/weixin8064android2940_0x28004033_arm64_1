package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class u4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95800d;

    public u4(FavSearchUI favSearchUI, Dialog dialog) {
        this.f95800d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95800d.dismiss();
    }
}
