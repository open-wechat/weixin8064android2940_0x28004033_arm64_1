package com.tencent.mm.plugin.game.ui.tab;

import android.os.Bundle;
import android.view.KeyEvent;
import aw2.f;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.game.commlib.i;
import com.tencent.mm.plugin.game.model.GameTabData;
import com.tencent.mm.plugin.game.model.z2;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.plugin.game.ui.GameCenterActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import tw4.a;
import vt2.s1;
import vv2.c2;
import vv2.g1;
import vv2.i5;
import yv2.b;

@a(19)
/* loaded from: classes6.dex */
public class GameRouteUI extends GameCenterActivity implements u0 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f133314m = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f133315i;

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
        return 0;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int N6() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public int O6() {
        return 0;
    }

    public final void Q6() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        finish();
        overridePendingTransition(nc.f196247c, nc.f196248d);
    }

    public final void R6(List list, boolean z16) {
        GameTabData gameTabData;
        ArrayList arrayList;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (x8.L0(list)) {
            gameTabData = null;
        } else {
            GameTabData gameTabData2 = new GameTabData();
            i5 i5VarP = i.p();
            if (i5VarP != null) {
                GameTabData.StatusBar statusBar = gameTabData2.f131723e;
                statusBar.f131724d = i5VarP.f386509e;
                statusBar.f131725e = f.z(i5VarP.f386508d);
            }
            Iterator it = list.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                g1 g1Var = (g1) it.next();
                if (g1Var != null && !x8.K0(g1Var.f386406e)) {
                    GameTabData.TabItem tabItem = new GameTabData.TabItem();
                    tabItem.f131726d = g1Var.f386406e;
                    tabItem.f131727e = g1Var.f386405d;
                    tabItem.f131729g = g1Var.f386408g;
                    boolean z17 = g1Var.f386409h;
                    tabItem.f131730h = z17;
                    tabItem.f131728f = g1Var.f386407f;
                    tabItem.f131733n = g1Var.f386410i;
                    tabItem.f131734o = g1Var.f386411m;
                    if (z17) {
                        tabItem.f131735p = GameTabHomeUI.class.getName();
                    } else {
                        int i17 = i16 + 1;
                        int i18 = i16 % 3;
                        StringBuilder sb6 = new StringBuilder("com.tencent.mm.plugin.game.ui.tab.GameTabWebUI");
                        sb6.append(i18 != 0 ? String.valueOf(i18) : "");
                        tabItem.f131735p = sb6.toString();
                        i16 = i17;
                    }
                    tabItem.f131736q = false;
                    tabItem.f131737r = g1Var.f386412n;
                    tabItem.f131738s = g1Var.f386413o;
                    tabItem.f131739t = g1Var.f386414p;
                    gameTabData2.f131722d.put(tabItem.f131726d, tabItem);
                }
            }
            gameTabData = gameTabData2;
        }
        if (gameTabData == null || x8.L0(gameTabData.a())) {
            m2.e("MicroMsg.GameRouteUI", "game tab data is null", null);
            Q6();
            return;
        }
        List listA = gameTabData.a();
        int i19 = 0;
        GameTabData.TabItem tabItem2 = null;
        while (true) {
            arrayList = (ArrayList) listA;
            if (i19 >= arrayList.size()) {
                break;
            }
            GameTabData.TabItem tabItem3 = (GameTabData.TabItem) arrayList.get(i19);
            if (tabItem3 != null) {
                GameTabData.TabItem tabItem4 = tabItem3.f131729g ? tabItem3 : tabItem2;
                wv2.a.b(this, 18, tabItem3.f131737r, tabItem3.f131738s, 1, null, this.f133315i, wv2.a.e(tabItem3.f131739t));
                tabItem2 = tabItem4;
            }
            i19++;
        }
        if (tabItem2 == null) {
            tabItem2 = (GameTabData.TabItem) arrayList.get(0);
        }
        if (tabItem2 == null) {
            m2.e("MicroMsg.GameRouteUI", "game tab entry item is null", null);
            Q6();
            return;
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putParcelable("tab_data", gameTabData);
        getIntent().putExtras(extras);
        GameTabWidget.c(this, tabItem2, z16, true, true);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bhk;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new yv2.a(this));
        setMMTitle(R.string.fq7);
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterActivity, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c2 c2Var;
        super.onCreate(bundle);
        initView();
        this.f133315i = getIntent().getIntExtra("game_report_from_scene", 0);
        byte[] bArrO0 = ((p1) ((s1) n0.c(s1.class))).sa().O0("game_index4_tab_nav");
        if (x8.M0(bArrO0)) {
            c2Var = null;
        } else {
            try {
                c2Var = new c2();
                try {
                    c2Var.parseFrom(bArrO0);
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
            }
        }
        if (c2Var != null) {
            LinkedList linkedList = c2Var.f386311d;
            if (!x8.L0(linkedList)) {
                m2.j("MicroMsg.GameRouteUI", "use cache data", null);
                String str = z2.f132134f;
                m2.j("MicroMsg.NetSceneGameIndex4TabNav", "update gameIndexTabNav data", null);
                j1.d().a(2641, z2.f132135g);
                j1.d().g(new z2());
                boolean booleanExtra = getIntent().getBooleanExtra("switch_country_no_anim", false);
                getIntent().removeExtra("switch_country_no_anim");
                R6(linkedList, !booleanExtra);
                return;
            }
        }
        j1.d().a(2641, this);
        j1.d().g(new z2());
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(2641, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        Q6();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.GameRouteUI", "pull gameIndexTabNav data success", null);
            x3.h(new b(this, (c2) ((z2) n1Var).f132137e.f66621b.f66604a));
        } else {
            m2.j("MicroMsg.GameRouteUI", "pull gameIndexTabNav data fail", null);
            Q6();
        }
    }
}
