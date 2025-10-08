package com.tencent.mm.plugin.game.chatroom.ui;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import rg0.j1;
import tw4.t4;
import tw4.u7;

/* loaded from: classes13.dex */
public class j implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameImagePreviewUI f130443d;

    public j(GameImagePreviewUI gameImagePreviewUI) {
        this.f130443d = gameImagePreviewUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 1) {
            return;
        }
        int i17 = GameImagePreviewUI.f130416r;
        GameImagePreviewUI gameImagePreviewUI = this.f130443d;
        gameImagePreviewUI.getClass();
        if (!j1.u().l()) {
            u7.k(gameImagePreviewUI, null);
            return;
        }
        j70.o oVar = (j70.o) n0.c(j70.o.class);
        String str = gameImagePreviewUI.f130425p;
        ((i70.e) oVar).getClass();
        g7.a(str, gameImagePreviewUI);
    }
}
