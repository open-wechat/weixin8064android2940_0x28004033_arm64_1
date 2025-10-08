package com.tencent.mm.plugin.game.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceCategory;
import com.tencent.mm.ui.xa;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class GameRegionSelectUI extends MMPreference {

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f132527e;

    /* renamed from: f */
    public p5 f132528f;

    /* renamed from: g */
    public Map f132529g;

    public static void M6(GameRegionSelectUI gameRegionSelectUI) {
        p5 p5Var = gameRegionSelectUI.f132528f;
        if (p5Var != null) {
            gameRegionSelectUI.getSharedPreferences("game_center_pref", 0).edit().putString("game_region_code", p5Var.f133265d).commit();
            aw2.b.f10079a.f10087b = true;
            com.tencent.mm.plugin.game.commlib.j.a().b(true, 7);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.fp3);
        setBackBtn(new q5(this));
        addTextOptionMenu(0, getString(R.string.fp2), new t5(this), null, xa.GREEN);
        ((com.tencent.mm.ui.base.preference.h0) this.f132527e).t();
        this.f132529g = aw2.b.f10079a.a();
        p5 p5VarG = com.tencent.mm.plugin.game.model.f.g(this);
        if (p5VarG != null) {
            p5VarG.f133266e = true;
        }
        for (p5 p5Var : ((LinkedHashMap) this.f132529g).values()) {
            if (p5Var != null) {
                GameRegionPreference gameRegionPreference = new GameRegionPreference(this, null);
                if (x8.K0(p5Var.f133265d)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameRegionPreference", "setData region error", null);
                } else {
                    gameRegionPreference.K = p5Var;
                    gameRegionPreference.J(p5Var.f133265d);
                }
                if (p5Var.f133267f) {
                    ((com.tencent.mm.ui.base.preference.h0) this.f132527e).d(gameRegionPreference, 0);
                } else {
                    ((com.tencent.mm.ui.base.preference.h0) this.f132527e).d(gameRegionPreference, -1);
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f132527e).d(new PreferenceCategory(this), -1);
        ((com.tencent.mm.ui.base.preference.h0) this.f132527e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f132527e = getPreferenceScreen();
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        aw2.d dVar = aw2.b.f10079a;
        synchronized (dVar) {
            Map map = dVar.f10086a;
            if (map != null) {
                Iterator it = ((LinkedHashMap) map).values().iterator();
                while (it.hasNext()) {
                    ((p5) it.next()).f133266e = false;
                }
            }
        }
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        p5 p5Var;
        if (!(preference instanceof GameRegionPreference) || (p5Var = ((GameRegionPreference) preference).K) == null) {
            return false;
        }
        this.f132528f = p5Var;
        Iterator it = ((LinkedHashMap) this.f132529g).values().iterator();
        while (it.hasNext()) {
            ((p5) it.next()).f133266e = false;
        }
        p5Var.f133266e = true;
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        return true;
    }
}
