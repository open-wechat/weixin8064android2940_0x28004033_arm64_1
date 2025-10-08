package com.tencent.mm.ui.chatting.presenter;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f190043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f190044e;

    public y(z zVar, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        this.f190044e = zVar;
        this.f190043d = f0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        z zVar = this.f190044e;
        zVar.f190052a.l(menuItem.getItemId(), sn0.g0.ch(zVar.f190052a.f189996e, this.f190043d.f186767d), 1);
    }
}
