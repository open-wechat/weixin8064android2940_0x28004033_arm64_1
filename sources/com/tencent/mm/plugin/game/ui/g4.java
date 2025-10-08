package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class g4 implements w4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f132958a;

    public g4(GameLibraryUI gameLibraryUI) {
        this.f132958a = gameLibraryUI;
    }

    @Override // com.tencent.mm.plugin.game.ui.w4
    public void a(int i16) {
        GameLibraryUI gameLibraryUI = this.f132958a;
        int firstVisiblePosition = gameLibraryUI.f132469e.getFirstVisiblePosition() - gameLibraryUI.D;
        int lastVisiblePosition = gameLibraryUI.f132469e.getLastVisiblePosition() - gameLibraryUI.D;
        if (i16 < firstVisiblePosition || i16 > lastVisiblePosition) {
            return;
        }
        gameLibraryUI.f132470f.j(gameLibraryUI.f132469e.getChildAt(i16 - firstVisiblePosition), i16);
    }
}
