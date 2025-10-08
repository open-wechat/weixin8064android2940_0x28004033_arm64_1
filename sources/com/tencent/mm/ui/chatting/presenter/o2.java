package com.tencent.mm.ui.chatting.presenter;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class o2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f189969d;

    /* renamed from: e */
    public final /* synthetic */ p2 f189970e;

    public o2(p2 p2Var, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        this.f189970e = p2Var;
        this.f189969d = f0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        p2 p2Var = this.f189970e;
        p2Var.f189973a.l(menuItem.getItemId(), sn0.g0.ch(p2Var.f189973a.f189996e, this.f189969d.f186767d), 6);
    }
}
