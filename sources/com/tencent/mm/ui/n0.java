package com.tencent.mm.ui;

import android.view.MenuItem;
import android.view.View;

/* loaded from: classes7.dex */
public class n0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f196226d;

    public n0(o0 o0Var, View view) {
        this.f196226d = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        q0 q0Var = (q0) this.f196226d.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.AllRemindMsgUI", "[onMMMenuItemSelected] delete item:%s", q0Var);
        nt0.n8.e().g(new com.tencent.mm.modelsimple.f1(2, q0Var.f196369i));
    }
}
