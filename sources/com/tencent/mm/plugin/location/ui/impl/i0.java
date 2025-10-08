package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class i0 implements x03.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f136152a;

    public i0(o0 o0Var) {
        this.f136152a = o0Var;
    }

    public void a() {
        o0 o0Var = this.f136152a;
        o0Var.getClass();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        Activity activity = o0Var.f136058d;
        aVar.f198335s = c05.b.a(activity).getString(R.string.k1w);
        aVar.f198338v = c05.b.a(activity).getString(R.string.f46478x1);
        aVar.E = new g0(o0Var);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(activity, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
