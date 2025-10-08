package com.tencent.mm.ui.widget.dialog;

import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f198666d;

    public z3(b4 b4Var) {
        this.f198666d = b4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f198666d;
        try {
            c4 c4Var = b4Var.f198351a;
            if (c4Var == null || !c4Var.isShowing()) {
                return;
            }
            b4Var.f198351a.dismiss();
        } catch (Throwable th6) {
            kk.d("MicroMsg.WeToast", th6, "showOnWindow err", new Object[0]);
        }
    }
}
