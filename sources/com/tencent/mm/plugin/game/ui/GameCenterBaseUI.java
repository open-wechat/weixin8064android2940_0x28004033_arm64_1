package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes9.dex */
public abstract class GameCenterBaseUI extends GameCenterActivity {

    /* renamed from: n */
    public com.tencent.mm.plugin.game.model.e1 f132272n;

    /* renamed from: o */
    public com.tencent.mm.plugin.game.model.e1 f132273o;

    /* renamed from: p */
    public com.tencent.mm.plugin.game.model.e1 f132274p;

    /* renamed from: i */
    public boolean f132270i = false;

    /* renamed from: m */
    public int f132271m = 0;

    /* renamed from: q */
    public boolean f132275q = false;

    /* renamed from: r */
    public boolean f132276r = true;

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public String K6() {
        return null;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public String L6() {
        return null;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int M6() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int N6() {
        return this.f132271m;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int O6() {
        return 1000;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterActivity, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterBaseUI", "account not ready", null);
            finish();
        } else {
            this.f132271m = getIntent().getIntExtra("game_report_from_scene", 0);
            this.f132270i = getIntent().getBooleanExtra("from_find_more_friend", false);
            aw2.f.l().postToWorker(new h0(this));
            com.tencent.mm.game.report.l.d(this, 10, 1000, 0, 1, 0, null, this.f132271m, 0, null, null, null);
        }
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterBaseUI", "account not ready", null);
            return;
        }
        if (!this.f132276r) {
            aw2.d dVar = aw2.b.f10079a;
            if (dVar.f10087b) {
                dVar.f10087b = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterBaseUI", "restart page from country setting", null);
                if (!isFinishing()) {
                    finish();
                }
                Intent intent = new Intent("com.tencent.mm.game.ACTION_EXIT");
                intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
                sendBroadcast(intent, com.tencent.mm.plugin.game.g0.f131039a);
                Intent intent2 = new Intent();
                intent2.putExtra("game_report_from_scene", 901);
                intent2.putExtra("switch_country_no_anim", true);
                oq4.l.j(this, "game", ".ui.GameCenterUI", intent2, null);
            }
        }
        this.f132276r = false;
    }
}
