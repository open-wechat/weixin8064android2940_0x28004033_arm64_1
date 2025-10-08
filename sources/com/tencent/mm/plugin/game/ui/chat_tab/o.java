package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.GetChatRoomMsgEvent;
import com.tencent.mm.pluginsdk.event.IListenerMStorage;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import vv2.n4;

/* loaded from: classes6.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f132853a;

    /* renamed from: b, reason: collision with root package name */
    public yv2.u f132854b;

    /* renamed from: c, reason: collision with root package name */
    public String f132855c;

    /* renamed from: d, reason: collision with root package name */
    public final BroadcastReceiver f132856d = new m(this);

    /* renamed from: e, reason: collision with root package name */
    public final ht4.o0 f132857e = new n(this);

    /* renamed from: f, reason: collision with root package name */
    public final IListenerMStorage f132858f = new IListenerMStorage() { // from class: com.tencent.mm.plugin.game.ui.chat_tab.ChatTabPresenter$7
        @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
        public void d(IEvent iEvent) {
            if (iEvent instanceof GameMessageStorageNotifyEvent) {
                this.f132672e.getClass();
            }
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final IListener f132859g;

    public o(MMActivity mMActivity) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f132859g = new IListener<GetChatRoomMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.ui.chat_tab.ChatTabPresenter$8
            {
                this.__eventId = -2093822894;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                synchronized (this) {
                    this.f132673d.getClass();
                }
                return false;
            }
        };
        this.f132853a = mMActivity;
    }

    public void a(View view, r1 r1Var) {
        n4 n4Var;
        m2.j("MicroMsg.ChatTabPresenter", "gamelog.activity, ChatTabPresenter, onCreate", null);
        MMActivity mMActivity = this.f132853a;
        yv2.u uVarA = q0.a(mMActivity, view);
        this.f132854b = uVarA;
        if (uVarA != null) {
            uVarA.post(new i(this, r1Var));
        }
        String str = (com.tencent.mm.plugin.game.commlib.i.i() == null || (n4Var = com.tencent.mm.plugin.game.commlib.i.i().f386574f) == null) ? null : n4Var.f386642d;
        if (x8.K0(str)) {
            str = "https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/gamelife/homepage.html";
        }
        this.f132855c = str;
        if (r1Var != null) {
            r1Var.b(str);
        }
        m2.j("MicroMsg.ChatTabPresenter", "profile entrance: %s", this.f132855c);
        mMActivity.setMMTitle(R.string.fq7);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.game.ACTION_EXIT");
        boolean zA = eo.h.a(33);
        BroadcastReceiver broadcastReceiver = this.f132856d;
        if (zA) {
            mMActivity.registerReceiver(broadcastReceiver, intentFilter, com.tencent.mm.plugin.game.g0.f131039a, null);
        } else {
            this.f132853a.registerReceiver(broadcastReceiver, intentFilter, com.tencent.mm.plugin.game.g0.f131039a, null, 2);
        }
        ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).aa(this.f132857e);
        IListenerMStorage.e(GameMessageStorageNotifyEvent.class.getName(), this.f132858f);
        this.f132859g.alive();
        mMActivity.setRequestedOrientation(1);
        yv2.u uVar = this.f132854b;
        if (uVar != null) {
            GameTabWidget2 gameTabWidget = uVar.getGameTabWidget();
            gameTabWidget.getClass();
            gameTabWidget.post(new r0(gameTabWidget));
        }
        s35.a.a(view, mMActivity.getResources().getColor(R.color.aaw), true ^ gk.g(mMActivity.getResources().getColor(R.color.aaw)));
        mMActivity.getSupportActionBar().j().setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
        mMActivity.setBackBtn(new j(this));
    }

    public void b() {
        m2.j("MicroMsg.ChatTabPresenter", "onDestroy", null);
        BroadcastReceiver broadcastReceiver = this.f132856d;
        MMActivity mMActivity = this.f132853a;
        mMActivity.unregisterReceiver(broadcastReceiver);
        ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).Ba(this.f132857e);
        IListenerMStorage.f(GameMessageStorageNotifyEvent.class.getName(), this.f132858f);
        this.f132859g.dead();
        q0.b(mMActivity);
    }

    public void c(Intent intent) {
        this.f132853a.overridePendingTransition(R.anim.f34662c9, R.anim.f34662c9);
        m2.j("MicroMsg.ChatTabPresenter", "onNewIntent", null);
        if (intent == null) {
            return;
        }
        this.f132853a.setIntent(intent);
        String stringExtra = intent.getStringExtra("game_tab_entrance_msgid");
        String stringExtra2 = intent.getStringExtra("game_tab_key");
        if (x8.K0(stringExtra2)) {
            return;
        }
        com.tencent.mm.plugin.game.model.e1 e1VarM1 = !x8.K0(stringExtra) ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().M1(stringExtra) : ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().K1(null);
        if (e1VarM1 != null) {
            e1VarM1.y0();
            if (stringExtra2.equals(e1VarM1.F2.f132099b)) {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().o2(e1VarM1.field_gameMsgId);
            } else if (this.f132854b != null) {
                ((rd5.t0) rd5.t0.f344539d).B(new l(this, stringExtra2, e1VarM1));
            }
        }
    }

    public void d() {
        m2.j("MicroMsg.ChatTabPresenter", "onPause", null);
        rg0.j1.u().d().x(y2.USERINFO_GAME_LIFE_LATEST_MSG_ID_LONG, Long.valueOf(((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ma().f274801b));
    }

    public void e() {
        m2.j("MicroMsg.ChatTabPresenter", "onResume", null);
        if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_life_preload_profile_url, 0) == 1) {
            m2.j("MicroMsg.ChatTabPresenter", "preload profile", null);
            rd5.u0 u0Var = rd5.t0.f344539d;
            k kVar = new k(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(kVar, 500L, false);
        }
    }
}
