package com.tencent.mm.ui.chatting.presenter;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class y1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f190047d;

    /* renamed from: e */
    public final /* synthetic */ z1 f190048e;

    public y1(z1 z1Var, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        this.f190048e = z1Var;
        this.f190047d = f0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        z1 z1Var = this.f190048e;
        z1Var.f190054a.l(menuItem.getItemId(), sn0.g0.ch(z1Var.f190054a.f189996e, this.f190047d.f186767d), 3);
    }
}
