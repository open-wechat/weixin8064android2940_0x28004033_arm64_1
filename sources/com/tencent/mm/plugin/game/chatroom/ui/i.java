package com.tencent.mm.plugin.game.chatroom.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class i implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameImagePreviewUI f130442d;

    public i(GameImagePreviewUI gameImagePreviewUI) {
        this.f130442d = gameImagePreviewUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        this.f130442d.f130424o.o(null);
        g4Var.clear();
        g4Var.a(1, R.string.i89);
    }
}
