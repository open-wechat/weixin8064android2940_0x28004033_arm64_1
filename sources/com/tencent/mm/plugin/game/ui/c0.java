package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameCategoryUI f132632d;

    public c0(GameCategoryUI gameCategoryUI) {
        this.f132632d = gameCategoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        GameCategoryUI gameCategoryUI = this.f132632d;
        Intent intent = new Intent(gameCategoryUI, (Class<?>) GameSearchUI.class);
        int i16 = gameCategoryUI.f132263o;
        if (i16 == 1) {
            intent.putExtra("game_report_from_scene", 1602);
        } else if (i16 == 2) {
            intent.putExtra("game_report_from_scene", 1502);
        }
        GameCategoryUI gameCategoryUI2 = this.f132632d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(gameCategoryUI2, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameCategoryUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        gameCategoryUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(gameCategoryUI2, "com/tencent/mm/plugin/game/ui/GameCategoryUI$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
