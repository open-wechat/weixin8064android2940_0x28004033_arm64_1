package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class t5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameRegionSelectUI f133312d;

    public t5(GameRegionSelectUI gameRegionSelectUI) {
        this.f133312d = gameRegionSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        GameRegionSelectUI gameRegionSelectUI = this.f133312d;
        if (gameRegionSelectUI.getSharedPreferences("game_center_pref", 0).getInt("game_region_confirm_mark", 0) != 1) {
            GameRegionSelectUI gameRegionSelectUI2 = this.f133312d;
            tw4.e1.J(gameRegionSelectUI2, true, gameRegionSelectUI2.getString(R.string.f48069fp0), "", gameRegionSelectUI.getString(R.string.f48070fp1), gameRegionSelectUI.getString(R.string.foz), new r5(this), new s5(this));
        } else {
            GameRegionSelectUI.M6(gameRegionSelectUI);
            Intent intent = new Intent();
            p5 p5VarG = com.tencent.mm.plugin.game.model.f.g(gameRegionSelectUI);
            if (p5VarG != null) {
                intent.putExtra("gameRegionName", com.tencent.mm.plugin.game.model.f.i(p5VarG));
                gameRegionSelectUI.setResult(-1, intent);
            } else {
                gameRegionSelectUI.setResult(1);
            }
            gameRegionSelectUI.finish();
        }
        return true;
    }
}
