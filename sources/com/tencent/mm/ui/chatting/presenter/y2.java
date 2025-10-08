package com.tencent.mm.ui.chatting.presenter;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes7.dex */
public class y2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.f0 f190049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f190050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f190051f;

    public y2(z2 z2Var, com.tencent.mm.ui.chatting.adapter.f0 f0Var, int i16) {
        this.f190051f = z2Var;
        this.f190049d = f0Var;
        this.f190050e = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.ui.chatting.adapter.f0 f0Var = this.f190049d;
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlHistoryListPresenter", "item is null! position:%s", Integer.valueOf(this.f190050e));
            return;
        }
        z2 z2Var = this.f190051f;
        z2Var.f190055a.l(menuItem.getItemId(), sn0.g0.ch(z2Var.f190055a.f189996e, f0Var.f186767d), 2);
    }
}
