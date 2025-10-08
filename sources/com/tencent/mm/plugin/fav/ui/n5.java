package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class n5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95614d;

    /* renamed from: e */
    public final /* synthetic */ o5 f95615e;

    public n5(o5 o5Var, Dialog dialog) {
        this.f95615e = o5Var;
        this.f95614d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog = this.f95614d;
        if (dialog != null) {
            dialog.dismiss();
        }
        FavSelectUI favSelectUI = this.f95615e.f95632b;
        com.tencent.mm.ui.widget.snackbar.j.b(favSelectUI.getString(R.string.c9u), null, favSelectUI, null, null);
        com.tencent.mm.sdk.platformtools.x3.i(new m5(this), 2000L);
    }
}
