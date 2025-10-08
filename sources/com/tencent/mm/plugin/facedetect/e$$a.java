package com.tencent.mm.plugin.facedetect;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import di5.l;

/* loaded from: classes2.dex */
public final /* synthetic */ class e$$a implements l {
    @Override // di5.l
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = c05.b.a(context).getString(R.string.c7m);
        aVar.f198338v = c05.b.a(context).getString(R.string.c7p);
        g0 g0Var = new g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        return g0Var;
    }
}
