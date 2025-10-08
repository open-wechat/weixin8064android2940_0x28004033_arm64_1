package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class y2 extends c0 implements is2.j {

    /* renamed from: q */
    public final ws2.a0 f130004q;

    /* renamed from: r */
    public final q3 f130005r;

    /* renamed from: s */
    public boolean f130006s;

    public y2(t0 t0Var, String str, int i16) {
        super(t0Var);
        this.f130005r = new q3();
        ws2.a0 a0Var = new ws2.a0(t0Var.getContext(), this, i16);
        this.f130004q = a0Var;
        a0Var.f416900p = str;
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        p(kVar.j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        js2.g gVarB = this.f130004q.b(i16);
        if (gVarB != null) {
            gVarB.f283908f = 3;
        }
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        this.f130006s = false;
        this.f130004q.g(this.f129715h, this.f130005r, new HashSet(), 0L);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        super.g();
        if (this.f130006s) {
            return;
        }
        this.f130006s = true;
        m2.l(this.f129715h, false, this.f130004q.r(), -2);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        ws2.a0 a0Var = this.f130004q;
        a0Var.f(view, gVar, z16);
        if (gVar.f283917o && !this.f130006s) {
            this.f130006s = true;
            m2.l(this.f129715h, true, a0Var.r(), -2);
        }
        c();
        p(a0Var.j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
        return true;
    }
}
