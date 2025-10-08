package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;

/* loaded from: classes3.dex */
public class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95234d;

    public e6(d6 d6Var, Dialog dialog) {
        this.f95234d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog = this.f95234d;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public String toString() {
        return super.toString() + "|batchAddFavTags";
    }
}
