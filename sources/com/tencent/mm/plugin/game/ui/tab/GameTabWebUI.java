package com.tencent.mm.plugin.game.ui.tab;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.g0;
import com.tencent.mm.plugin.game.model.GameTabData;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.h;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import oq4.l;
import yv2.c;
import yv2.j;
import yv2.k;

/* loaded from: classes6.dex */
public class GameTabWebUI extends GameWebViewUI {
    public Activity J3;
    public String K3;
    public final BroadcastReceiver L3 = new k(this);

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void C7() {
        m2.j("MicroMsg.GameTabWebUI", "%s goBack!", this.J3.getClass().getSimpleName());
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
            m2.j("MicroMsg.GameTabWebUI", "back to FindMoreFriendsUI.", null);
        }
        Intent intent2 = new Intent("com.tencent.mm.game.ACTION_EXIT");
        intent2.setPackage(a3.f181961b);
        sendBroadcast(intent2, g0.f131039a);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        C7();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.GameTabWebUI", "%s create", getClass().getSimpleName());
        this.J3 = this;
        GameTabData gameTabData = (GameTabData) getIntent().getParcelableExtra("tab_data");
        this.K3 = getIntent().getStringExtra("tab_key");
        GameTabWidget gameTabWidget = new GameTabWidget(this);
        c cVar = new c(this);
        gameTabWidget.setAdapter(cVar);
        String str = this.K3;
        cVar.f440014e = gameTabData;
        cVar.f440015f = str;
        cVar.notifyDataSetChanged();
        ((LinearLayout) findViewById(R.id.pil)).addView(gameTabWidget);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.game.ACTION_EXIT");
        boolean zA = h.a(33);
        BroadcastReceiver broadcastReceiver = this.L3;
        if (zA) {
            registerReceiver(broadcastReceiver, intentFilter, g0.f131039a, null);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, g0.f131039a, null, 4);
        }
        setBackBtn(new j(this));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI, com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.L3);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        setIntent(intent);
        String stringExtra = intent.getStringExtra("tab_key");
        String str = this.K3;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.equals(stringExtra)) {
            m2.j("MicroMsg.GameTabWebUI", "reload %s", this.J3.getClass().getSimpleName());
            finish();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/tab/GameTabWebUI", "onNewIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            a.f(this, "com/tencent/mm/plugin/game/ui/tab/GameTabWebUI", "onNewIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        overridePendingTransition(R.anim.f34662c9, R.anim.f34662c9);
    }
}
