package com.tencent.mm.ui.chatting.presenter;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class d implements t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f189879d;

    /* renamed from: e */
    public final /* synthetic */ e f189880e;

    public d(e eVar, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        this.f189880e = eVar;
        this.f189879d = f0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        e eVar = this.f189880e;
        eVar.f189887a.l(menuItem.getItemId(), sn0.g0.ch(eVar.f189887a.f189996e, this.f189879d.f186767d), 5);
    }
}
