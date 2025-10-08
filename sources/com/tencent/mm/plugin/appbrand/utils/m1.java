package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class m1 {
    public static com.tencent.mm.ui.widget.dialog.g0 a(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = str;
        aVar.f198338v = str2;
        aVar.E = onClickListener;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return g0Var;
    }

    public static com.tencent.mm.ui.widget.dialog.g0 b(Context context, String str, String str2, boolean z16, DialogInterface.OnClickListener onClickListener) {
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = str2;
        aVar.f198335s = str;
        aVar.f198338v = c05.b.a(context).getString(R.string.gpa);
        aVar.E = onClickListener;
        aVar.A = z16;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return g0Var;
    }
}
