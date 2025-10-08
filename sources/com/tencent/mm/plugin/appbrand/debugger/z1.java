package com.tencent.mm.plugin.appbrand.debugger;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f73428e;

    public z1(l2 l2Var, String str) {
        this.f73428e = l2Var;
        this.f73427d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2 l2Var = this.f73428e;
        Context context = l2Var.getContext();
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = "";
        aVar.f198335s = context.getString(R.string.f46243q9, this.f73427d);
        aVar.f198338v = c05.b.a(context).getString(R.string.apu);
        aVar.E = new a2(l2Var);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.setCancelable(true);
        g0Var.show();
    }
}
