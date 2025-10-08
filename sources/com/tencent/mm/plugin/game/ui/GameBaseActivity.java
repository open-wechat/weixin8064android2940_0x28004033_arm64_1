package com.tencent.mm.plugin.game.ui;

import android.os.Bundle;
import com.tencent.mm.plugin.game.ui.tab.GameRouteUI;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public abstract class GameBaseActivity extends MMActivity {

    /* renamed from: e */
    public final int f132235e = 1;

    /* renamed from: f */
    public long f132236f = 0;

    /* renamed from: g */
    public long f132237g = 0;

    /* renamed from: h */
    public long f132238h = 0;

    public abstract String K6();

    public abstract String L6();

    public abstract int M6();

    public abstract int N6();

    public abstract int O6();

    public boolean P6() {
        return !(this instanceof GameRouteUI);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f132237g != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f132237g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameBaseActivity", "visit page(%s), stayTime:%sms, foregroundTime:%sms", getClass().getSimpleName(), Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.f132236f));
            if (P6()) {
                int iM6 = M6();
                int iO6 = O6();
                long jN6 = N6();
                td0.b bVarA = td0.b.a(14683, Integer.valueOf(this.f132235e), Integer.valueOf(iM6), Integer.valueOf(iO6), Long.valueOf(jN6), "", L6(), "", Long.valueOf(jCurrentTimeMillis / 1000), Long.valueOf(this.f132236f / 1000), K6());
                ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
                com.tencent.mm.game.report.k.a(bVarA);
            }
        }
        super.onDestroy();
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f132236f += System.currentTimeMillis() - this.f132238h;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f132237g == 0) {
            this.f132237g = System.currentTimeMillis();
        }
        this.f132238h = System.currentTimeMillis();
        super.onResume();
    }
}
