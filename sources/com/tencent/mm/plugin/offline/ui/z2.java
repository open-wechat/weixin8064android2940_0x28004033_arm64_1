package com.tencent.mm.plugin.offline.ui;

import android.widget.ImageView;
import android.widget.TextView;
import wq4.f96;

/* loaded from: classes9.dex */
public abstract class z2 implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public TextView f143963d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f143964e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f143965f;

    public z2(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        a();
    }

    public abstract void a();

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            this.f143965f.setVisibility(0);
            return true;
        }
        this.f143965f.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        if (!z16) {
            this.f143965f.setVisibility(8);
            this.f143964e.setVisibility(8);
            return true;
        }
        this.f143965f.setVisibility(0);
        this.f143964e.setVisibility(0);
        this.f143964e.setText(f96Var.f398895e);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        if (z16) {
            this.f143963d.setVisibility(0);
            return true;
        }
        this.f143963d.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
