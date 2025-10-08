package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;

/* loaded from: classes3.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f94977d;

    public c6(b6 b6Var, Dialog dialog) {
        this.f94977d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog = this.f94977d;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public String toString() {
        return super.toString() + "|batchAddFavTags";
    }
}
