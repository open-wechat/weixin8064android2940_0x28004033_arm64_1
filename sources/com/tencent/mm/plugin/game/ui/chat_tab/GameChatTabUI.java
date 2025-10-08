package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nc;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;

@p55.d(0)
/* loaded from: classes6.dex */
public class GameChatTabUI extends GameLifeConversationUI {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f132680s = 0;

    /* renamed from: q, reason: collision with root package name */
    public o f132681q = null;

    /* renamed from: r, reason: collision with root package name */
    public String f132682r;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        o oVar = this.f132681q;
        if (oVar == null) {
            return;
        }
        m2.j("MicroMsg.ChatTabPresenter", "onBackPressed", null);
        q0.b(oVar.f132853a);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o oVar = this.f132681q;
        if (oVar == null) {
            return;
        }
        m2.j("MicroMsg.ChatTabPresenter", "onConfigurationChanged", null);
        oVar.f132853a.setRequestedOrientation(1);
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI, com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        if (getIntent().getBooleanExtra("game_from_detail_back", false)) {
            overridePendingTransition(nc.f196247c, nc.f196248d);
        }
        GameTabData2 gameTabData2 = (GameTabData2) getIntent().getParcelableExtra("game_tab_data");
        if (gameTabData2 != null && gameTabData2.f132712d.size() > 1) {
            o oVar = new o(this);
            this.f132681q = oVar;
            oVar.a(getContentView(), new q(this));
        }
        View viewJ = getSupportActionBar().j();
        if (viewJ == null || !(viewJ instanceof LinearLayout)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewJ.getLayoutParams();
        layoutParams.width = -1;
        viewJ.setLayoutParams(layoutParams);
        ViewGroup viewGroup = (LinearLayout) viewJ;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.bgr, viewGroup, false);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
        layoutParams2.gravity = 16;
        viewGroup.addView(viewInflate, layoutParams2);
        viewInflate.setOnClickListener(new s(this));
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI, com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o oVar = this.f132681q;
        if (oVar != null) {
            oVar.b();
        }
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI, wm.r
    public void onFinish() {
        o oVar = this.f132681q;
        if (oVar == null) {
            finish();
        } else {
            m2.j("MicroMsg.ChatTabPresenter", "finishPage", null);
            q0.b(oVar.f132853a);
        }
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        o oVar = this.f132681q;
        if (oVar == null) {
            return;
        }
        oVar.c(intent);
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o oVar = this.f132681q;
        if (oVar == null) {
            rg0.j1.u().d().x(y2.USERINFO_GAME_LIFE_LATEST_MSG_ID_LONG, Long.valueOf(((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ma().f274801b));
        } else {
            oVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI, com.tencent.mm.plugin.gamelife.ui.GameLifeChattingCompatUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        o oVar = this.f132681q;
        if (oVar != null) {
            oVar.e();
        }
        if (getIntent().getBooleanExtra("disable_game_page_swipe", false)) {
            Looper.myQueue().addIdleHandler(new r(this));
        }
    }
}
