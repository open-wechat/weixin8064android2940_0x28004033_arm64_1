package com.tencent.mm.plugin.game.ui;

import com.tencent.mm.ui.q9;

/* loaded from: classes9.dex */
public class j5 implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameMessageUI f132998a;

    public j5(GameMessageUI gameMessageUI) {
        this.f132998a = gameMessageUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        GameMessageUI gameMessageUI = this.f132998a;
        if (gameMessageUI.f132501m.getCount() == 0) {
            gameMessageUI.f132500i.setVisibility(8);
            gameMessageUI.Q6(0);
            gameMessageUI.enableOptionMenu(false);
        } else {
            gameMessageUI.f132500i.setVisibility(0);
            gameMessageUI.Q6(8);
            gameMessageUI.enableOptionMenu(true);
        }
    }
}
