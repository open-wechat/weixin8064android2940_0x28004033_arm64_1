package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.GetChatRoomMsgEvent;
import com.tencent.mm.autogen.events.GetUnreadGameMsgCountEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.pluginsdk.event.IListenerMStorage;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import dl.vg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class GameWebTabUI extends LuggageGameWebViewUI implements ue.j {

    /* renamed from: w, reason: collision with root package name */
    public static final com.tencent.mm.ipcinvoker.r f132757w = new g1();

    /* renamed from: n, reason: collision with root package name */
    public yv2.u f132758n;

    /* renamed from: o, reason: collision with root package name */
    public String f132759o;

    /* renamed from: p, reason: collision with root package name */
    public GameTabData2 f132760p;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.ipcinvoker.r f132764t;

    /* renamed from: q, reason: collision with root package name */
    public int f132761q = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f132762r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f132763s = false;

    /* renamed from: u, reason: collision with root package name */
    public final BroadcastReceiver f132765u = new m1(this);

    /* renamed from: v, reason: collision with root package name */
    public final IListener f132766v = new IListener<GetUnreadGameMsgCountEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI.9
        {
            this.__eventId = 98332773;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException {
            vg vgVar = ((GetUnreadGameMsgCountEvent) iEvent).f51766g;
            int i16 = vgVar.f214354a;
            boolean z16 = vgVar.f214358e;
            yv2.u uVar = GameWebTabUI.this.f132758n;
            if (uVar == null) {
                return false;
            }
            uVar.getGameTabWidget().f(i16, z16);
            return false;
        }
    };

    @ve0.a
    /* loaded from: classes9.dex */
    public static class IPCInvoke_readGameLifeConversation implements com.tencent.mm.ipcinvoker.j {

        /* renamed from: d, reason: collision with root package name */
        public com.tencent.mm.ipcinvoker.r f132768d;

        /* renamed from: e, reason: collision with root package name */
        public long f132769e;

        /* renamed from: f, reason: collision with root package name */
        public Bundle f132770f;

        /* renamed from: g, reason: collision with root package name */
        public final ht4.o0 f132771g = new o1(this);

        /* renamed from: h, reason: collision with root package name */
        public final IListenerMStorage f132772h = new AnonymousClass2();

        /* renamed from: i, reason: collision with root package name */
        public final IListener f132773i = new AnonymousClass3(com.tencent.mm.app.b0.f50648d);

        /* renamed from: com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI$IPCInvoke_readGameLifeConversation$2, reason: invalid class name */
        public class AnonymousClass2 extends IListenerMStorage {
            public AnonymousClass2() {
            }

            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                if (!(iEvent instanceof GameMessageStorageNotifyEvent) || IPCInvoke_readGameLifeConversation.this.f132768d == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = IPCInvoke_readGameLifeConversation.this;
                if (jCurrentTimeMillis - iPCInvoke_readGameLifeConversation.f132769e < 1000) {
                    return;
                }
                iPCInvoke_readGameLifeConversation.f132769e = jCurrentTimeMillis;
                ((rd5.t0) rd5.t0.f344539d).h(new p1(this), "MicroMsg.GameWebTabUI");
            }
        }

        /* renamed from: com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI$IPCInvoke_readGameLifeConversation$3, reason: invalid class name */
        public class AnonymousClass3 extends IListener<GetChatRoomMsgEvent> {
            public AnonymousClass3(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -2093822894;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                synchronized (this) {
                    if (IPCInvoke_readGameLifeConversation.this.f132768d != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = IPCInvoke_readGameLifeConversation.this;
                        if (jCurrentTimeMillis - iPCInvoke_readGameLifeConversation.f132769e < 1000) {
                            return false;
                        }
                        iPCInvoke_readGameLifeConversation.f132769e = jCurrentTimeMillis;
                        ((rd5.t0) rd5.t0.f344539d).h(new q1(this), "MicroMsg.GameWebTabUI");
                    }
                    return false;
                }
            }
        }

        public final void a() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            int iSa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).sa();
            int iFa = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).fa(1);
            int iFa2 = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).fa(2);
            boolean zO = rg0.j1.u().d().o(y2.GAME_MSG_BOTTOM_TAB_BOOLEAN_SYNC, false);
            Bundle bundle = new Bundle();
            bundle.putInt("msg_unread_count", iFa);
            bundle.putInt("notify_unread_count", iFa2);
            bundle.putInt("game_life_unread_count", iSa);
            mu2.b bVar = mu2.b.f307118d;
            bundle.putBoolean("has_chat_room_unread_msg", mu2.b.f307121g);
            bundle.putBoolean("bottom_red_dot", zO);
            this.f132770f = bundle;
        }

        @Override // com.tencent.mm.ipcinvoker.j
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void invoke(IPCInteger iPCInteger, com.tencent.mm.ipcinvoker.r rVar) {
            Bundle bundle;
            if (iPCInteger != null) {
                m2.j("MicroMsg.GameWebTabUI", "IPCInvoke_readGameLifeConversation cmd:%d", Integer.valueOf(iPCInteger.f64404d));
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i16 = iPCInteger.f64404d;
                IListener iListener = this.f132773i;
                IListenerMStorage iListenerMStorage = this.f132772h;
                ht4.o0 o0Var = this.f132771g;
                if (i16 == 1) {
                    this.f132768d = rVar;
                    ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).aa(o0Var);
                    IListenerMStorage.e(GameMessageStorageNotifyEvent.class.getName(), iListenerMStorage);
                    iListener.alive();
                    if (jCurrentTimeMillis - this.f132769e >= 1000) {
                        this.f132769e = jCurrentTimeMillis;
                        a();
                    }
                } else if (i16 == 2) {
                    this.f132768d = null;
                    if (rg0.j1.a()) {
                        ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).Ba(o0Var);
                    }
                    IListenerMStorage.f(GameMessageStorageNotifyEvent.class.getName(), iListenerMStorage);
                    iListener.dead();
                } else if (i16 == 3 && jCurrentTimeMillis - this.f132769e >= 1000) {
                    this.f132769e = jCurrentTimeMillis;
                    a();
                }
            }
            if (rVar == null || (bundle = this.f132770f) == null) {
                return;
            }
            rVar.a(bundle);
        }
    }

    @ve0.a
    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            Bundle bundle = (Bundle) obj;
            int i16 = bundle.getInt("type");
            String string = bundle.getString("msgId", "");
            Bundle bundle2 = new Bundle();
            if (i16 == 1) {
                com.tencent.mm.plugin.game.model.e1 e1VarM1 = !x8.K0(string) ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().M1(string) : ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().K1(null);
                if (e1VarM1 != null) {
                    e1VarM1.y0();
                    bundle2.putString("game_red_dot_tab_key", e1VarM1.F2.f132099b);
                    bundle2.putString("game_tab_red_dot_msgid", e1VarM1.field_gameMsgId);
                    rVar.a(bundle2);
                    return;
                }
            } else if (i16 == 2 && !x8.K0(string)) {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().o2(string);
            }
            rVar.a(null);
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI
    public com.tencent.mm.plugin.game.luggage.page.l M6(zc.x xVar, Bundle bundle) {
        return new zv2.a(xVar, null, bundle, null);
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI
    public void O6() {
        q0.b(this);
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI
    public void P6() {
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131087h;
        if (lVar != null) {
            if (this.f132763s) {
                lVar.f131503l2 = new j1(this);
            }
            lVar.f131496e2 = new k1(this);
        }
    }

    public final void S6(GameTabData2.TabItem tabItem, boolean z16) {
        com.tencent.mm.plugin.game.luggage.page.l lVar;
        if (tabItem == null || (lVar = this.f131087h) == null) {
            return;
        }
        lVar.a0(tabItem.f132717d, tabItem.f132728r, z16);
        m2.j("MicroMsg.GameWebTabUI", "Preload tabItem[key:%s, url:%s, isPreload:%b]", tabItem.f132717d, tabItem.f132728r, Boolean.valueOf(z16));
    }

    public void T6(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("game_tab_entrance_msgid") : "";
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        bundle.putString("msgId", stringExtra);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, a.class, new i1(this, bundle));
    }

    @Override // ue.j
    public boolean k6() {
        q0.b(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i16 = this.f132761q;
        int i17 = configuration.orientation;
        if (i16 != i17) {
            m2.j("MicroMsg.GameWebTabUI", "orientation:%d", Integer.valueOf(i17));
            yv2.u uVar = this.f132758n;
            if (uVar != null) {
                GameTabWidget2 gameTabWidget = uVar.getGameTabWidget();
                gameTabWidget.getClass();
                gameTabWidget.post(new r0(gameTabWidget));
            }
            this.f132761q = configuration.orientation;
        }
        if (this.f132760p == null || this.f131087h == null) {
            return;
        }
        boolean zC = oj.C();
        if (this.f132762r != zC && this.f132758n != null) {
            this.f132762r = zC;
            int iZ = aw2.f.z(this.f132760p.f132714f);
            int iZ2 = aw2.f.z(this.f132760p.f132715g);
            if (zC) {
                if (iZ2 != 0) {
                    this.f132758n.getGameTabWidget().setBackgroundColor(iZ2);
                } else {
                    this.f132758n.getGameTabWidget().setBackgroundResource(R.color.f35356x);
                }
            } else if (iZ != 0) {
                this.f132758n.getGameTabWidget().setBackgroundColor(iZ);
            } else {
                this.f132758n.getGameTabWidget().setBackgroundResource(R.color.UN_BW_97);
            }
            this.f132758n.getGameTabWidget().e(this.f132759o, "");
        }
        S6((GameTabData2.TabItem) this.f132760p.f132712d.get(this.f132759o), false);
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f132760p = (GameTabData2) getIntent().getParcelableExtra("game_tab_data");
        String stringExtra = getIntent().getStringExtra("game_tab_key");
        this.f132759o = stringExtra;
        GameTabData2 gameTabData2 = this.f132760p;
        if (gameTabData2 != null && gameTabData2.f132713e.equalsIgnoreCase(stringExtra) && pv2.e.b()) {
            this.f132763s = true;
        }
        super.onCreate(bundle);
        m2.j("MicroMsg.GameWebTabUI", "onCreate", null);
        com.tencent.mm.plugin.game.luggage.page.f fVar = this.f131084e;
        if (fVar == null) {
            m2.e("MicroMsg.GameWebTabUI", "mContainer is null", null);
            finish();
            return;
        }
        this.f132758n = q0.a(this, fVar.f443458c);
        this.f132762r = oj.C();
        GameTabData2 gameTabData22 = this.f132760p;
        if (gameTabData22 != null) {
            Iterator it = ((ArrayList) gameTabData22.a()).iterator();
            while (it.hasNext()) {
                GameTabData2.TabItem tabItem = (GameTabData2.TabItem) it.next();
                if (tabItem.f132727q == 2 && !x8.K0(tabItem.f132728r) && !tabItem.f132717d.equalsIgnoreCase(this.f132759o) && !tabItem.f132731u) {
                    e1 e1Var = new e1(this, tabItem);
                    long j16 = tabItem.f132732v * 1000;
                    com.tencent.mm.plugin.game.luggage.page.f fVar2 = this.f131084e;
                    if (fVar2 != null) {
                        fVar2.f443458c.postDelayed(e1Var, j16);
                    }
                }
            }
        }
        com.tencent.mm.plugin.game.luggage.page.f fVar3 = this.f131084e;
        ((zc.u) fVar3.f443465j).f443449a.f443461f.f372525d = this;
        FrameLayout frameLayout = fVar3.f443458c;
        if (frameLayout instanceof ViewGroup) {
            frameLayout.setOnHierarchyChangeListener(new d1(this, frameLayout));
            int iIndexOfChild = frameLayout.indexOfChild(frameLayout.findViewWithTag("game_float_view_tag"));
            m2.j("MicroMsg.GameWebTabUI", "float page index1:%d", Integer.valueOf(iIndexOfChild));
            if (iIndexOfChild >= 0) {
                frameLayout.removeView(this.f132758n);
                frameLayout.addView(this.f132758n, iIndexOfChild);
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.game.ACTION_EXIT");
        boolean zA = eo.h.a(33);
        BroadcastReceiver broadcastReceiver = this.f132765u;
        if (zA) {
            registerReceiver(broadcastReceiver, intentFilter, com.tencent.mm.plugin.game.g0.f131039a, null);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, com.tencent.mm.plugin.game.g0.f131039a, null, 4);
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.GameWebViewUI)).sd(this, qq1.a.Game);
        this.f132764t = new f1(this);
        overridePendingTransition(R.anim.f34662c9, R.anim.f34662c9);
        T6(getIntent());
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.ipcinvoker.d0.h(this.f132764t);
        this.f132764t = null;
        super.onDestroy();
        m2.j("MicroMsg.GameWebTabUI", "onDestroy", null);
        unregisterReceiver(this.f132765u);
        q0.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        overridePendingTransition(R.anim.f34662c9, R.anim.f34662c9);
        m2.j("MicroMsg.GameWebTabUI", "onNewIntent", null);
        if (intent == null) {
            return;
        }
        setIntent(intent);
        String stringExtra = intent.getStringExtra("game_tab_key");
        if (stringExtra != null) {
            String str = this.f132759o;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equalsIgnoreCase(stringExtra)) {
                return;
            }
            this.f132759o = stringExtra;
            T6(intent);
            GameTabData2 gameTabData2 = this.f132760p;
            if (gameTabData2 == null || this.f131087h == null) {
                return;
            }
            S6((GameTabData2.TabItem) gameTabData2.f132712d.get(stringExtra), false);
            this.f131087h.W(stringExtra);
            yv2.u uVar = this.f132758n;
            if (uVar != null) {
                uVar.bringToFront();
            }
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f132766v.dead();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(2), IPCInvoke_readGameLifeConversation.class, null);
    }

    @Override // com.tencent.mm.plugin.game.luggage.LuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        int i16;
        super.onResume();
        GameTabData2 gameTabData2 = this.f132760p;
        if (gameTabData2 != null && gameTabData2.f132716h != null) {
            int i17 = Build.VERSION.SDK_INT;
            if (i17 >= 29) {
                getWindow().setNavigationBarContrastEnforced(false);
                i16 = 16;
            } else {
                i16 = 0;
            }
            getWindow().getDecorView().setSystemUiVisibility(i16 | 512 | 1024 | 256);
            Window window = getWindow();
            Rect rect = oj.f196301a;
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
                window.setNavigationBarColor(0);
                if (i17 >= 28) {
                    window.setNavigationBarDividerColor(0);
                }
            }
            if (nk.f(this)) {
                this.f132758n.post(new l1(this));
            }
        }
        this.f132766v.alive();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(1), IPCInvoke_readGameLifeConversation.class, f132757w);
    }
}
