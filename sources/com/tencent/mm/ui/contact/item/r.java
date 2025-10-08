package com.tencent.mm.ui.contact.item;

import android.content.Context;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public class r extends c0 {
    public CharSequence F;
    public boolean G;
    public final d3 H;
    public final q I;

    public r(int i16, d3 d3Var) {
        super(i16);
        this.I = new q(this);
        this.H = d3Var;
        this.G = d3Var.I == 1;
    }

    @Override // com.tencent.mm.ui.contact.item.c0, com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        super.a(context, bVar);
        d3 d3Var = this.H;
        this.G = d3Var.I == 1;
        this.F = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(this.A.h1()).I0(d3Var.h1());
    }

    @Override // com.tencent.mm.ui.contact.item.c0, com.tencent.mm.ui.contact.item.d
    public c b() {
        return this.I;
    }
}
