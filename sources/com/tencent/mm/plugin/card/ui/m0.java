package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f89696d;

    public m0(b0 b0Var) {
        this.f89696d = b0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        b0 b0Var = this.f89696d;
        if (b0Var.E == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "mCardInfo is null, err", null);
            return false;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "CardDetailUiMenu", 1, Integer.valueOf(b0Var.E.x0().f397566i), b0Var.E.f(), b0Var.E.g(), b0Var.U.f89728d);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) b0Var.f89558e, 1, false);
        i1Var.f198461i = new i0(this);
        i1Var.f198469q = new l0(this);
        i1Var.u();
        return true;
    }
}
