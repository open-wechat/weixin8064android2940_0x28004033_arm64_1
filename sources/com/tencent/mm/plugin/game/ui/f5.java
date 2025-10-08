package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class f5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMessageUI f132947d;

    public f5(GameMessageUI gameMessageUI) {
        this.f132947d = gameMessageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GameMessageUI.f132499x;
        GameMessageUI gameMessageUI = this.f132947d;
        gameMessageUI.getClass();
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().H2();
        gameMessageUI.finish();
        return true;
    }
}
