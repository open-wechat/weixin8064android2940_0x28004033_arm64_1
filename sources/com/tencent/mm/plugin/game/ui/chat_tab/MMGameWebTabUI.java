package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.GetChatRoomMsgEvent;
import com.tencent.mm.autogen.events.GetUnreadGameMsgCountEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.pluginsdk.event.IListenerMStorage;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.nk;
import dl.vg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class MMGameWebTabUI extends MMLuggageGameWebViewUI implements ue.j {

    /* renamed from: s, reason: collision with root package name */
    public static final com.tencent.mm.ipcinvoker.r f132776s = new t1();

    /* renamed from: i, reason: collision with root package name */
    public yv2.u f132777i;

    /* renamed from: m, reason: collision with root package name */
    public String f132778m;

    /* renamed from: n, reason: collision with root package name */
    public GameTabData2 f132779n;

    /* renamed from: o, reason: collision with root package name */
    public int f132780o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f132781p = true;

    /* renamed from: q, reason: collision with root package name */
    public final BroadcastReceiver f132782q = new x1(this);

    /* renamed from: r, reason: collision with root package name */
    public final IListener f132783r = new IListener<GetUnreadGameMsgCountEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.game.ui.chat_tab.MMGameWebTabUI.7
        {
            this.__eventId = 98332773;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException {
            vg vgVar = ((GetUnreadGameMsgCountEvent) iEvent).f51766g;
            int i16 = vgVar.f214354a;
            boolean z16 = vgVar.f214358e;
            yv2.u uVar = MMGameWebTabUI.this.f132777i;
            if (uVar == null) {
                return false;
            }
            uVar.getGameTabWidget().f(i16, z16);
            return false;
        }
    };

    /* loaded from: classes9.dex */
    public static class IPCInvoke_readGameLifeConversation implements com.tencent.mm.ipcinvoker.j {

        /* renamed from: d, reason: collision with root package name */
        public com.tencent.mm.ipcinvoker.r f132785d;

        /* renamed from: e, reason: collision with root package name */
        public final ht4.o0 f132786e = new z1(this);

        /* renamed from: f, reason: collision with root package name */
        public final IListenerMStorage f132787f = new IListenerMStorage() { // from class: com.tencent.mm.plugin.game.ui.chat_tab.MMGameWebTabUI.IPCInvoke_readGameLifeConversation.2
            @Override // com.tencent.mm.pluginsdk.event.IListenerMStorage
            public void d(IEvent iEvent) {
                IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation;
                com.tencent.mm.ipcinvoker.r rVar;
                if (!(iEvent instanceof GameMessageStorageNotifyEvent) || (rVar = (iPCInvoke_readGameLifeConversation = IPCInvoke_readGameLifeConversation.this).f132785d) == null) {
                    return;
                }
                rVar.a(iPCInvoke_readGameLifeConversation.a());
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final IListener f132788g = new IListener<GetChatRoomMsgEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.game.ui.chat_tab.MMGameWebTabUI.IPCInvoke_readGameLifeConversation.3
            {
                this.__eventId = -2093822894;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                synchronized (this) {
                    IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = IPCInvoke_readGameLifeConversation.this;
                    com.tencent.mm.ipcinvoker.r rVar = iPCInvoke_readGameLifeConversation.f132785d;
                    if (rVar != null) {
                        rVar.a(iPCInvoke_readGameLifeConversation.a());
                    }
                }
                return false;
            }
        };

        private IPCInvoke_readGameLifeConversation() {
        }

        public final Bundle a() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            int iSa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).sa();
            int iFa = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).fa(1);
            int iFa2 = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).fa(2);
            Bundle bundle = new Bundle();
            bundle.putInt("msg_unread_count", iSa + iFa);
            bundle.putInt("notify_unread_count", iFa2);
            mu2.b bVar = mu2.b.f307118d;
            bundle.putBoolean("has_chat_room_unread_msg", mu2.b.f307121g);
            return bundle;
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            IPCInteger iPCInteger = (IPCInteger) obj;
            Bundle bundleA = null;
            if (iPCInteger != null) {
                m2.j("MicroMsg.MMGameWebTabUI", "IPCInvoke_readGameLifeConversation cmd:%d", Integer.valueOf(iPCInteger.f64404d));
                int i16 = iPCInteger.f64404d;
                IListener iListener = this.f132788g;
                IListenerMStorage iListenerMStorage = this.f132787f;
                ht4.o0 o0Var = this.f132786e;
                if (i16 == 1) {
                    this.f132785d = rVar;
                    ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).aa(o0Var);
                    IListenerMStorage.e(GameMessageStorageNotifyEvent.class.getName(), iListenerMStorage);
                    iListener.alive();
                    bundleA = a();
                } else if (i16 == 2) {
                    this.f132785d = null;
                    ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).Ba(o0Var);
                    IListenerMStorage.f(GameMessageStorageNotifyEvent.class.getName(), iListenerMStorage);
                    iListener.dead();
                } else if (i16 == 3) {
                    bundleA = a();
                }
            }
            if (rVar != null) {
                rVar.a(bundleA);
            }
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI
    public void M6() {
        q0.b(this);
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI
    public void N6() {
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131097h;
        if (lVar != null) {
            lVar.f131496e2 = new u1(this);
        }
    }

    public final void P6(GameTabData2.TabItem tabItem, boolean z16) {
        com.tencent.mm.plugin.game.luggage.page.l lVar;
        if (tabItem == null || (lVar = this.f131097h) == null) {
            return;
        }
        lVar.a0(tabItem.f132717d, tabItem.f132728r, z16);
        m2.j("MicroMsg.MMGameWebTabUI", "Preload tabItem[key:%s, url:%s, isPreload:%b]", tabItem.f132717d, tabItem.f132728r, Boolean.valueOf(z16));
    }

    @Override // ue.j
    public boolean k6() {
        q0.b(this);
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i16 = this.f132780o;
        int i17 = configuration.orientation;
        if (i16 != i17) {
            m2.j("MicroMsg.MMGameWebTabUI", "orientation:%d", Integer.valueOf(i17));
            yv2.u uVar = this.f132777i;
            if (uVar != null) {
                GameTabWidget2 gameTabWidget = uVar.getGameTabWidget();
                gameTabWidget.getClass();
                gameTabWidget.post(new r0(gameTabWidget));
            }
            this.f132780o = configuration.orientation;
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.MMGameWebTabUI", "onCreate", null);
        com.tencent.mm.plugin.game.luggage.page.f fVar = this.f131094e;
        if (fVar == null) {
            finish();
            return;
        }
        this.f132777i = q0.a(this, fVar.f443458c);
        this.f132779n = (GameTabData2) getIntent().getParcelableExtra("game_tab_data");
        this.f132778m = getIntent().getStringExtra("game_tab_key");
        GameTabData2 gameTabData2 = this.f132779n;
        if (gameTabData2 != null) {
            Iterator it = ((ArrayList) gameTabData2.a()).iterator();
            while (it.hasNext()) {
                GameTabData2.TabItem tabItem = (GameTabData2.TabItem) it.next();
                if (tabItem.f132727q == 2 && !x8.K0(tabItem.f132728r) && !tabItem.f132717d.equalsIgnoreCase(this.f132778m) && !tabItem.f132731u) {
                    this.f131094e.f443458c.postDelayed(new s1(this, tabItem), tabItem.f132732v * 1000);
                }
            }
        }
        com.tencent.mm.plugin.game.luggage.page.f fVar2 = this.f131094e;
        ((zc.u) fVar2.f443465j).f443449a.f443461f.f372525d = this;
        FrameLayout frameLayout = fVar2.f443458c;
        if (frameLayout instanceof ViewGroup) {
            frameLayout.setOnHierarchyChangeListener(new y1(this, frameLayout));
            int iIndexOfChild = frameLayout.indexOfChild(frameLayout.findViewWithTag("game_float_view_tag"));
            m2.j("MicroMsg.MMGameWebTabUI", "float page index1:%d", Integer.valueOf(iIndexOfChild));
            if (iIndexOfChild >= 0) {
                frameLayout.removeView(this.f132777i);
                frameLayout.addView(this.f132777i, iIndexOfChild);
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.game.ACTION_EXIT");
        boolean zA = eo.h.a(33);
        BroadcastReceiver broadcastReceiver = this.f132782q;
        if (zA) {
            registerReceiver(broadcastReceiver, intentFilter, com.tencent.mm.plugin.game.g0.f131039a, null);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, com.tencent.mm.plugin.game.g0.f131039a, null, 4);
        }
        this.f132783r.alive();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(1), IPCInvoke_readGameLifeConversation.class, f132776s);
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.MMGameWebTabUI", "onDestroy", null);
        unregisterReceiver(this.f132782q);
        this.f132783r.dead();
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(2), IPCInvoke_readGameLifeConversation.class, null);
        q0.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        overridePendingTransition(R.anim.f34662c9, R.anim.f34662c9);
        m2.j("MicroMsg.MMGameWebTabUI", "onNewIntent", null);
        if (intent == null) {
            return;
        }
        setIntent(intent);
        String stringExtra = intent.getStringExtra("game_tab_key");
        if (stringExtra != null) {
            String str = this.f132778m;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equalsIgnoreCase(stringExtra)) {
                return;
            }
            this.f132778m = stringExtra;
            Intent intent2 = getIntent();
            String stringExtra2 = intent2 != null ? intent2.getStringExtra("game_tab_entrance_msgid") : "";
            com.tencent.mm.plugin.game.model.e1 e1VarM1 = !x8.K0(stringExtra2) ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().M1(stringExtra2) : ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().K1(null);
            if (e1VarM1 != null) {
                e1VarM1.y0();
                if (this.f132778m.equals(e1VarM1.F2.f132099b)) {
                    ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().o2(e1VarM1.field_gameMsgId);
                } else if (this.f132777i != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new v1(this, e1VarM1));
                }
            }
            GameTabData2 gameTabData2 = this.f132779n;
            if (gameTabData2 == null || this.f131097h == null) {
                return;
            }
            P6((GameTabData2.TabItem) gameTabData2.f132712d.get(stringExtra), false);
            this.f131097h.W(stringExtra);
            yv2.u uVar = this.f132777i;
            if (uVar != null) {
                uVar.bringToFront();
            }
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.MMLuggageGameWebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.f132781p) {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCInteger(3), IPCInvoke_readGameLifeConversation.class, f132776s);
        }
        this.f132781p = false;
        if (this.f132779n.f132716h != null) {
            getWindow().setNavigationBarColor(0);
            getWindow().getDecorView().setSystemUiVisibility(1792);
            if (nk.f(this)) {
                this.f132777i.post(new w1(this));
            }
        }
    }
}
