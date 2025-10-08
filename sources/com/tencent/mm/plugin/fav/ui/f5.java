package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class f5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95250d;

    /* renamed from: e */
    public final /* synthetic */ g5 f95251e;

    public f5(g5 g5Var, Dialog dialog) {
        this.f95251e = g5Var;
        this.f95250d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog = this.f95250d;
        if (dialog != null) {
            dialog.dismiss();
        }
        FavSearchUI favSearchUI = this.f95251e.f95302b.f95513d;
        com.tencent.mm.ui.widget.snackbar.j.b(favSearchUI.getString(R.string.c9u), null, favSearchUI, null, null);
        com.tencent.mm.sdk.platformtools.x3.i(new e5(this), 2000L);
    }
}
