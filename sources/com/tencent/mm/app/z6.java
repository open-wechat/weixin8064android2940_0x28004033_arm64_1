package com.tencent.mm.app;

import android.content.Context;
import android.content.ContextWrapper;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.g9;

/* loaded from: classes8.dex */
public class z6 extends g9 {

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.g0 f51286i;

    @Override // com.tencent.mm.sdk.platformtools.g9
    public void a(Context context) {
        Context context2;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f51286i;
        if (g0Var != null && g0Var.isShowing() && (context2 = this.f51286i.getContext()) != null) {
            if (context2 == context) {
                return;
            }
            if ((context2 instanceof ContextWrapper) && ((ContextWrapper) context2).getBaseContext() == context) {
                return;
            }
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = this.f182100a;
        aVar.f198335s = this.f182101b;
        aVar.f198338v = this.f182102c;
        aVar.E = this.f182104e;
        aVar.f198339w = this.f182103d;
        aVar.A = true;
        aVar.B = false;
        aVar.F = this.f182105f;
        aVar.G = new y6(this);
        aVar.H = new x6(this);
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var2.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var2.f198412r);
        }
        this.f51286i = g0Var2;
        g0Var2.show();
    }
}
