package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class t1 extends c0 implements is2.j {

    /* renamed from: q */
    public final ws2.i f129851q;

    /* renamed from: r */
    public final q3 f129852r;

    /* renamed from: s */
    public boolean f129853s;

    public t1(t0 t0Var, String str, int i16) {
        super(t0Var);
        this.f129852r = new q3(Looper.getMainLooper());
        Context context = t0Var.getContext();
        HashSet hashSet = new HashSet();
        hashSet.add(160);
        ws2.i iVar = (ws2.i) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ba(hashSet, context, this, i16).get(0);
        iVar.f416902p = str;
        if (com.tencent.mm.storage.d3.E4(str)) {
            iVar.f416903q = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        }
        this.f129851q = iVar;
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        p(kVar.j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        js2.g gVarB = this.f129851q.b(i16);
        if (gVarB != null) {
            gVarB.f283911i = i16;
            gVarB.f283908f = 4;
        }
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        this.f129853s = false;
        this.f129851q.g(this.f129715h, this.f129852r, new HashSet(), 0L);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        super.g();
        if (this.f129853s) {
            return;
        }
        this.f129853s = true;
        m2.l(this.f129715h, false, this.f129851q.r(), -2);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        ws2.i iVar = this.f129851q;
        iVar.f(view, gVar, z16);
        if (!gVar.f283917o || this.f129853s) {
            return false;
        }
        this.f129853s = true;
        m2.l(this.f129715h, true, iVar.r(), -2);
        return false;
    }
}
