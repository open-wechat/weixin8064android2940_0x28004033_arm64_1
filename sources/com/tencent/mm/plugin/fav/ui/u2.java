package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f95799e;

    public u2(Dialog dialog, w2 w2Var) {
        this.f95798d = dialog;
        this.f95799e = w2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Dialog dialog = this.f95798d;
        if (dialog != null) {
            dialog.dismiss();
        }
        w2 w2Var = this.f95799e;
        MMActivity mMActivity = w2Var.f95832e;
        com.tencent.mm.ui.widget.snackbar.j.b(is4.a.r(mMActivity, R.string.c9u), null, mMActivity, null, null);
        com.tencent.mm.sdk.platformtools.x3.i(new t2(w2Var), 2000L);
    }
}
