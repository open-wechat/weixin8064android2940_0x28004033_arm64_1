package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Intent;
import android.content.res.Configuration;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI;
import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;

/* loaded from: classes9.dex */
public class ChatRoomTabUI extends GameChatRoomBaseUI {

    /* renamed from: y */
    public static final /* synthetic */ int f132656y = 0;

    /* renamed from: i */
    public long f132658i;

    /* renamed from: m */
    public long f132659m;

    /* renamed from: n */
    public int f132660n;

    /* renamed from: o */
    public ChatCustomTabActionBar f132661o;

    /* renamed from: p */
    public GameRoomListFragment f132662p;

    /* renamed from: q */
    public GameMsgNoticeFragment f132663q;

    /* renamed from: r */
    public GameWebTabUI.IPCInvoke_readGameLifeConversation f132664r;

    /* renamed from: s */
    public String f132665s;

    /* renamed from: t */
    public int f132666t;

    /* renamed from: u */
    public int f132667u;

    /* renamed from: v */
    public int f132668v;

    /* renamed from: w */
    public boolean f132669w;

    /* renamed from: h */
    public o f132657h = null;

    /* renamed from: x */
    public final com.tencent.mm.ipcinvoker.r f132670x = new h(this);

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long K6() {
        return 10L;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long L6() {
        return this.f132659m;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long M6() {
        return this.f132658i;
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI
    public long N6() {
        return 1099L;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bf7;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        o oVar = this.f132657h;
        if (oVar == null) {
            return;
        }
        m2.j("MicroMsg.ChatTabPresenter", "onBackPressed", null);
        q0.b(oVar.f132853a);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o oVar = this.f132657h;
        if (oVar == null) {
            return;
        }
        m2.j("MicroMsg.ChatTabPresenter", "onConfigurationChanged", null);
        oVar.f132853a.setRequestedOrientation(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b9  */
    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r16) throws java.lang.IllegalAccessException, android.content.res.Resources.NotFoundException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.u().d().x(y2.GAME_LOCAL_MSG_TAB_TYPE_INT_SYNC, Integer.valueOf(this.f132661o.getmTabs().getSelectedTabPosition() + 1));
        this.f132664r = null;
        super.onDestroy();
        com.tencent.mm.game.report.g.f64200d = "";
        o oVar = this.f132657h;
        if (oVar != null) {
            oVar.b();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        o oVar = this.f132657h;
        if (oVar == null) {
            return;
        }
        oVar.c(intent);
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mu2.b bVar = mu2.b.f307118d;
        mu2.b.f307119e.f294161o = 2;
        GameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = this.f132664r;
        if (iPCInvoke_readGameLifeConversation != null) {
            iPCInvoke_readGameLifeConversation.invoke(new IPCInteger(2), null);
        }
        o oVar = this.f132657h;
        if (oVar == null) {
            rg0.j1.u().d().x(y2.USERINFO_GAME_LIFE_LATEST_MSG_ID_LONG, Long.valueOf(((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ma().f274801b));
        } else {
            oVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.game.chatroom.ui.GameChatRoomBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mu2.b bVar = mu2.b.f307118d;
        mu2.b.f307119e.f294161o = 1;
        GameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = this.f132664r;
        if (iPCInvoke_readGameLifeConversation != null) {
            iPCInvoke_readGameLifeConversation.invoke(new IPCInteger(1), this.f132670x);
        }
        o oVar = this.f132657h;
        if (oVar == null) {
            return;
        }
        oVar.e();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        return !getIntent().getBooleanExtra("disable_game_page_swipe", false);
    }
}
