package com.tencent.mm.plugin.game.luggage.page;

import android.app.Dialog;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f131473d;

    public g(l lVar) {
        this.f131473d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog = this.f131473d.f131501j2;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
