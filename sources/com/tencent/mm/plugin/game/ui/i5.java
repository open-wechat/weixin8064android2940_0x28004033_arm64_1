package com.tencent.mm.plugin.game.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class i5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMessageUI f132983d;

    public i5(GameMessageUI gameMessageUI) {
        this.f132983d = gameMessageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        g5 g5Var = new g5(this);
        GameMessageUI gameMessageUI = this.f132983d;
        gameMessageUI.f132509u = g5Var;
        gameMessageUI.f132510v = new h5(this);
        tw4.e1.n(gameMessageUI.getContext(), R.string.flf, 0, gameMessageUI.f132509u, gameMessageUI.f132510v);
        return false;
    }
}
