package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95810d;

    public v1(FavFilterUI favFilterUI, Dialog dialog) {
        this.f95810d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95810d.dismiss();
    }
}
