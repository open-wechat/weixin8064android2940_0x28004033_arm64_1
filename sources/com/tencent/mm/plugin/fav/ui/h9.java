package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;

/* loaded from: classes13.dex */
public final class h9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95501d;

    public h9(Dialog dialog) {
        this.f95501d = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f95501d.dismiss();
    }
}
