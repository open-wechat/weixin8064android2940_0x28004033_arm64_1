package com.tencent.mm.plugin.game.ui;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;

@tw4.a(19)
/* loaded from: classes8.dex */
public class GameDetailUI extends MMBaseActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("game_app_id");
        vv2.v0 v0VarF = com.tencent.mm.plugin.game.commlib.i.f();
        int i16 = v0VarF != null ? v0VarF.f386829d : 0;
        if (i16 == 2) {
            aw2.f.p(this, stringExtra, 0);
        } else if (i16 == 1) {
            aw2.f.q(this, getIntent().getExtras());
        } else {
            String strC0 = x8.c0(this);
            if (x8.K0(strC0) || strC0.toLowerCase().equals("cn")) {
                aw2.f.p(this, stringExtra, 0);
            } else {
                aw2.f.q(this, getIntent().getExtras());
            }
        }
        finish();
    }
}
