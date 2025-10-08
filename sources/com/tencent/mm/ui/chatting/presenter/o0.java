package com.tencent.mm.ui.chatting.presenter;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class o0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f189966d;

    /* renamed from: e */
    public final /* synthetic */ p0 f189967e;

    public o0(p0 p0Var, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        this.f189967e = p0Var;
        this.f189966d = f0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        p0 p0Var = this.f189967e;
        p0Var.f189971a.l(menuItem.getItemId(), sn0.g0.ch(p0Var.f189971a.f189996e, this.f189966d.f186767d), 6);
    }
}
