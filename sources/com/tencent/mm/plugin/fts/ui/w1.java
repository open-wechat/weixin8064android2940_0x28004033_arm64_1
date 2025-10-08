package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class w1 extends c0 implements is2.j {

    /* renamed from: q */
    public final ws2.j f129868q;

    /* renamed from: r */
    public final q3 f129869r;

    /* renamed from: s */
    public boolean f129870s;

    public w1(t0 t0Var, String str, String str2, String str3, int i16, int i17) {
        super(t0Var);
        this.f129869r = new q3();
        ws2.j jVar = new ws2.j(t0Var.getContext(), this, i16);
        this.f129868q = jVar;
        jVar.f416900p = str2;
        jVar.f416904q = str;
        jVar.f416905r = str3;
        jVar.f416906s = i17;
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        p(kVar.j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        js2.g gVarB = this.f129868q.b(i16);
        if (gVarB != null) {
            gVarB.f283908f = 5;
        }
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        this.f129870s = false;
        this.f129868q.g(this.f129715h, this.f129869r, new HashSet(), 0L);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        super.g();
        if (this.f129870s) {
            return;
        }
        this.f129870s = true;
        m2.l(this.f129715h, false, this.f129868q.r(), -2);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        ws2.j jVar = this.f129868q;
        jVar.f(view, gVar, z16);
        if (gVar.f283917o && !this.f129870s) {
            this.f129870s = true;
            m2.l(this.f129715h, true, jVar.r(), -2);
        }
        c();
        p(jVar.j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
        return true;
    }
}
