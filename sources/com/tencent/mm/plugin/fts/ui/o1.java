package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class o1 extends c0 implements es2.x {

    /* renamed from: q */
    public final String f129822q;

    /* renamed from: r */
    public final com.tencent.mm.storage.e2 f129823r;

    /* renamed from: s */
    public final q3 f129824s;

    /* renamed from: t */
    public fs2.c f129825t;

    /* renamed from: u */
    public fs2.u f129826u;

    public o1(t0 t0Var, String str) {
        super(t0Var);
        this.f129824s = new q3();
        this.f129822q = str;
        if (com.tencent.mm.storage.d3.E4(str)) {
            this.f129823r = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
        }
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        int i16 = uVar.f233128c;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            p(0);
            notifyDataSetChanged();
            l(this.f129714g, true);
        } else {
            if (i16 != 0) {
                return;
            }
            this.f129826u = uVar;
            p(uVar.f233130e.size());
            notifyDataSetChanged();
            l(this.f129714g, true);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        rs2.k kVar = new rs2.k(i16);
        kVar.f349119q = (fs2.w) this.f129826u.f233130e.get(i16);
        kVar.f283907e = this.f129826u.f233129d;
        kVar.f283909g = -14;
        kVar.B = this.f129823r;
        kVar.f283911i = i16;
        kVar.f283908f = 6;
        if (i16 == this.f129714g - 1) {
            kVar.f283906d = true;
        }
        return kVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        c();
        if (this.f129825t != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f129825t);
        }
        fs2.t tVar = new fs2.t();
        tVar.f233111c = this.f129715h;
        tVar.f233112d = this.f129822q;
        tVar.f233120l = hs2.e.f264702d;
        tVar.f233118j.add("create_talker_message\u200b");
        tVar.f233121m = this;
        tVar.f233122n = this.f129824s;
        tVar.f233110b = 3;
        this.f129825t = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(3, tVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSChattingConvAdapter", "do search %s", this.f129715h);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        super.g();
        if (this.f129825t != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f129825t);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        return false;
    }
}
