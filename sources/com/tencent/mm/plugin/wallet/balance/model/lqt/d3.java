package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.hy4;

/* loaded from: classes10.dex */
public abstract class d3 {
    public static String a(int i16) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "" : context.getString(R.string.f49304kq2) : context.getString(R.string.f49303kq1) : context.getString(R.string.f49306kq4) : context.getString(R.string.f49305kq3) : context.getString(R.string.kqg);
    }

    public static void b(Context context, hy4 hy4Var) {
        if (hy4Var == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = hy4Var.f401146d;
        if (!x8.K0(hy4Var.f401151i)) {
            aVar.f198339w = hy4Var.f401151i;
        }
        if (!x8.K0(hy4Var.f401152m)) {
            aVar.f198338v = hy4Var.f401152m;
        }
        aVar.A = false;
        aVar.E = new c3(hy4Var, context);
        aVar.Z = true;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
