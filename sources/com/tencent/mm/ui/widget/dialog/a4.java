package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.kk;

/* loaded from: classes6.dex */
public class a4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f198347d;

    public a4(b4 b4Var) {
        this.f198347d = b4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f198347d;
        Context context = b4Var.f198352b;
        if ((context instanceof Activity) && (((Activity) context).getWindow() == null || ((Activity) b4Var.f198352b).isFinishing() || ((Activity) b4Var.f198352b).isDestroyed())) {
            return;
        }
        try {
            c4 c4Var = b4Var.f198351a;
            if (c4Var == null || !c4Var.isShowing()) {
                return;
            }
            b4Var.f198351a.dismiss();
        } catch (IllegalArgumentException e16) {
            kk.b("MicroMsg.WeToast", "IllegalArgumentException %s", e16);
        } catch (Exception e17) {
            kk.b("MicroMsg.WeToast", "Exception %s", e17);
        }
    }
}
