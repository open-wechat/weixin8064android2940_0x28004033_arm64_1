package com.tencent.mm.plugin.fav.ui.detail;

import android.app.Dialog;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95221d;

    public y(b0 b0Var, Dialog dialog) {
        this.f95221d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95221d.dismiss();
    }
}
