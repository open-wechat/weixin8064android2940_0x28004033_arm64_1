package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class x {
    public x(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(x xVar, Context context) {
        xVar.getClass();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = c05.b.a(context).getString(R.string.kea);
        aVar.f198339w = c05.b.a(context).getString(R.string.f46478x1);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
