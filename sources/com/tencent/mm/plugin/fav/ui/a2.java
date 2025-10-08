package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class a2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f94893d;

    /* renamed from: e */
    public final /* synthetic */ b2 f94894e;

    public a2(b2 b2Var, Dialog dialog) {
        this.f94894e = b2Var;
        this.f94893d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog = this.f94893d;
        if (dialog != null) {
            dialog.dismiss();
        }
        FavFilterUI favFilterUI = this.f94894e.f94945b.f94990d;
        com.tencent.mm.ui.widget.snackbar.j.b(favFilterUI.getString(R.string.c9u), null, favFilterUI, null, null);
        com.tencent.mm.sdk.platformtools.x3.i(new z1(this), 2000L);
    }
}
