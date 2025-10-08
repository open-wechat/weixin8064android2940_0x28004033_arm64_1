package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g4 f68447d;

    public f4(g4 g4Var) {
        this.f68447d = g4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g4 g4Var = this.f68447d;
        Dialog dialog = g4Var.f68471e.U;
        if (dialog != null) {
            dialog.dismiss();
        }
        co.a.makeText(g4Var.f68467a, R.string.ga2, 1).show();
    }
}
