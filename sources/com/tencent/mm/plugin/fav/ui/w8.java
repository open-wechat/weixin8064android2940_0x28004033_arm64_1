package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r9 f95849e;

    public w8(Dialog dialog, r9 r9Var) {
        this.f95848d = dialog;
        this.f95849e = r9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Dialog dialog = this.f95848d;
        if (dialog != null) {
            dialog.dismiss();
        }
        r9 r9Var = this.f95849e;
        com.tencent.mm.ui.widget.snackbar.j.b(r9Var.getString(R.string.c9u), null, r9Var.getContext(), null, null);
    }
}
