package com.tencent.mm.plugin.game.ui.tab;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.game.g0;
import com.tencent.mm.plugin.game.model.GameTabData;
import com.tencent.mm.plugin.game.ui.GameCenterActivity;
import com.tencent.mm.plugin.game.ui.tab.GameTabWidget;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.h;
import oq4.l;
import tw4.a;
import yv2.c;
import yv2.e;
import yv2.f;
import yv2.g;
import z30.k;

@a(19)
/* loaded from: classes6.dex */
public class GameTabBridgeUI extends GameCenterActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f133316m = 0;

    /* renamed from: i, reason: collision with root package name */
    public final BroadcastReceiver f133317i = new g(this);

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

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity
    public boolean P6() {
        return false;
    }

    public final void Q6() {
        m2.j("MicroMsg.GameTabBridgeUI", "GameTabHomeUI goBack!", null);
        String stringExtra = getIntent().getStringExtra("jump_find_more_friends");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.equals("jump_find_more_friends")) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            intent.putExtra("preferred_tab", 2);
            l.u(this, ".ui.LauncherUI", intent, null);
            finish();
            overridePendingTransition(R.anim.f34727e4, R.anim.f34736ed);
            m2.j("MicroMsg.GameTabBridgeUI", "back to FindMoreFriendsUI", null);
        }
        Intent intent2 = new Intent("com.tencent.mm.game.ACTION_EXIT");
        intent2.setPackage(a3.f181961b);
        sendBroadcast(intent2, g0.f131039a);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45188be3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new f(this));
        setMMTitle(R.string.fq7);
    }

    @Override // com.tencent.mm.plugin.game.ui.GameCenterActivity, com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.GameTabBridgeUI", "%s create", getClass().getSimpleName());
        GameTabWidget.f133318f = hashCode();
        initView();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.game.ACTION_EXIT");
        boolean zA = h.a(33);
        BroadcastReceiver broadcastReceiver = this.f133317i;
        if (zA) {
            registerReceiver(broadcastReceiver, intentFilter, g0.f131039a, null);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, g0.f131039a, null, 4);
        }
        Intent intent = getIntent();
        GameTabData gameTabData = (GameTabData) intent.getParcelableExtra("tab_data");
        String stringExtra = intent.getStringExtra("tab_key");
        GameTabWidget gameTabWidget = (GameTabWidget) findViewById(R.id.nvu);
        c cVar = new c(this);
        gameTabWidget.setAdapter(cVar);
        cVar.f440014e = gameTabData;
        cVar.f440015f = stringExtra;
        cVar.notifyDataSetChanged();
        intent.setComponent((ComponentName) intent.getParcelableExtra("next_tab_component"));
        long jCurrentTimeMillis = System.currentTimeMillis();
        j0 j0Var = (j0) n0.c(j0.class);
        e eVar = new e(this, jCurrentTimeMillis, intent);
        ((k) j0Var).getClass();
        d0.e(ToolsProcessIPCService.f64462e, null, GameTabWidget.a.class, eVar, null);
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.f133317i);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        Q6();
        return true;
    }

    @Override // com.tencent.mm.plugin.game.ui.GameBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (getSwipeBackLayout() != null) {
            getSwipeBackLayout().setEnableGesture(false);
        }
    }
}
