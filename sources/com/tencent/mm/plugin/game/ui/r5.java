package com.tencent.mm.plugin.game.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes9.dex */
public class r5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t5 f133285d;

    public r5(t5 t5Var) {
        this.f133285d = t5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t5 t5Var = this.f133285d;
        t5Var.f133312d.getSharedPreferences("game_center_pref", 0).edit().putInt("game_region_confirm_mark", 1).commit();
        GameRegionSelectUI.M6(t5Var.f133312d);
        Intent intent = new Intent();
        p5 p5VarG = com.tencent.mm.plugin.game.model.f.g(t5Var.f133312d);
        if (p5VarG != null) {
            intent.putExtra("gameRegionName", com.tencent.mm.plugin.game.model.f.i(p5VarG));
            t5Var.f133312d.setResult(-1, intent);
        } else {
            t5Var.f133312d.setResult(1);
        }
        t5Var.f133312d.finish();
    }
}
