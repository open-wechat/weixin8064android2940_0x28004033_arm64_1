package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class c4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d4 f68401d;

    public c4(d4 d4Var) {
        this.f68401d = d4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d4 d4Var = this.f68401d;
        Dialog dialog = d4Var.f68419h.U;
        if (dialog != null) {
            dialog.dismiss();
        }
        co.a.makeText(d4Var.f68413b, R.string.ga2, 1).show();
    }
}
