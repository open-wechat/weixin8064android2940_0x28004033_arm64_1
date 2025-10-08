package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public final class r implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ qo4.w1 f177345d;

    /* renamed from: e */
    public final /* synthetic */ vk4.m0 f177346e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f177347f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.webview.core.q0 f177348g;

    public r(qo4.w1 w1Var, vk4.m0 m0Var, di5.l lVar, com.tencent.mm.plugin.webview.core.q0 q0Var) {
        this.f177345d = w1Var;
        this.f177346e = m0Var;
        this.f177347f = lVar;
        this.f177348g = q0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem instanceof tw4.h4) {
            q qVar = new q(this.f177346e, this.f177347f, this.f177348g);
            ((com.tencent.mm.pluginsdk.forward.m) this.f177345d).Fa((tw4.h4) menuItem, qVar);
        }
    }
}
