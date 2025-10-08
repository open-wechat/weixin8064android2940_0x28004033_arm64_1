package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class d0 implements w4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameCategoryUI f132917a;

    public d0(GameCategoryUI gameCategoryUI) {
        this.f132917a = gameCategoryUI;
    }

    @Override // com.tencent.mm.plugin.game.ui.w4
    public void a(int i16) {
        GameCategoryUI gameCategoryUI = this.f132917a;
        int firstVisiblePosition = gameCategoryUI.f132256e.getFirstVisiblePosition();
        int lastVisiblePosition = gameCategoryUI.f132256e.getLastVisiblePosition();
        if (i16 < firstVisiblePosition || i16 > lastVisiblePosition) {
            return;
        }
        gameCategoryUI.f132257f.j(gameCategoryUI.f132256e.getChildAt(i16 - firstVisiblePosition), i16);
    }
}
