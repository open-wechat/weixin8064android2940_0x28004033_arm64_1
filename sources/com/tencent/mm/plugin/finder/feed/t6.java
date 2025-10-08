package com.tencent.mm.plugin.finder.feed;

import android.app.Dialog;

/* loaded from: classes2.dex */
public final class t6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f103205d;

    public t6(b7 b7Var) {
        this.f103205d = b7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Dialog dialog;
        b7 b7Var = this.f103205d;
        Dialog dialog2 = b7Var.f100505y1;
        boolean z16 = false;
        if (dialog2 != null && dialog2.isShowing()) {
            z16 = true;
        }
        if (!z16 || (dialog = b7Var.f100505y1) == null) {
            return;
        }
        dialog.dismiss();
    }
}
