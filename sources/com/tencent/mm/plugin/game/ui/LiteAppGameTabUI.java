package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameLifecycleNotifyEvent;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.autogen.events.handleGameTabNavigationEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabWidget2;
import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.j30;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class LiteAppGameTabUI extends MMActivity {
    public static final com.tencent.mm.ipcinvoker.r L = new r6();
    public final IListener E;
    public float F;
    public final GameWebTabUI.IPCInvoke_readGameLifeConversation G;
    public com.tencent.mm.ipcinvoker.r H;
    public a7 I;

    /* renamed from: J */
    public int f132553J;
    public final IListener K;

    /* renamed from: e */
    public yv2.u f132554e;

    /* renamed from: f */
    public xv2.e f132555f;

    /* renamed from: g */
    public View f132556g;

    /* renamed from: o */
    public Bundle f132561o;

    /* renamed from: p */
    public com.tencent.mm.plugin.lite.s f132562p;

    /* renamed from: q */
    public GameTabData2 f132563q;

    /* renamed from: r */
    public long f132564r;

    /* renamed from: s */
    public String f132565s;

    /* renamed from: u */
    public JSONObject f132567u;

    /* renamed from: v */
    public long f132568v;

    /* renamed from: w */
    public kk4.v f132569w;

    /* renamed from: h */
    public final HashMap f132557h = new HashMap();

    /* renamed from: i */
    public final HashMap f132558i = new HashMap();

    /* renamed from: m */
    public final HashMap f132559m = new HashMap();

    /* renamed from: n */
    public final Set f132560n = new HashSet();

    /* renamed from: t */
    public final Set f132566t = new HashSet();

    /* renamed from: x */
    public long f132570x = 0;

    /* renamed from: y */
    public boolean f132571y = false;

    /* renamed from: z */
    public final int f132572z = 32;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public String D = "";

    /* renamed from: com.tencent.mm.plugin.game.ui.LiteAppGameTabUI$1 */
    public class AnonymousClass1 extends IListener<GameLifecycleNotifyEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 2013420617;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            LiteAppGameTabUI liteAppGameTabUI;
            GameLifecycleNotifyEvent gameLifecycleNotifyEvent = (GameLifecycleNotifyEvent) iEvent;
            if (!"com.tencent.mm.game.ACTION_EXIT".equals(gameLifecycleNotifyEvent.f51710g.f213990a) || (liteAppGameTabUI = LiteAppGameTabUI.this) == null || liteAppGameTabUI.isFinishing() || System.identityHashCode(liteAppGameTabUI) != gameLifecycleNotifyEvent.f51710g.f213991b) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppGameTabUI", "%s exit!", liteAppGameTabUI.getClass().getSimpleName());
            liteAppGameTabUI.finish();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.game.ui.LiteAppGameTabUI$9 */
    public class AnonymousClass9 extends IListener<handleGameTabNavigationEvent> {
        public AnonymousClass9(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1425682821;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            handleGameTabNavigationEvent handlegametabnavigationevent = (handleGameTabNavigationEvent) iEvent;
            LiteAppGameTabUI liteAppGameTabUI = LiteAppGameTabUI.this;
            if (liteAppGameTabUI.isPaused()) {
                return true;
            }
            com.tencent.mm.plugin.game.model.q2 q2Var = new com.tencent.mm.plugin.game.model.q2();
            try {
                JSONObject jSONObject = new JSONObject(handlegametabnavigationevent.f52350g.f213244b);
                HashMap map = liteAppGameTabUI.f132559m;
                j30 j30Var = handlegametabnavigationevent.f52350g;
                z6 z6Var = (z6) map.get(j30Var.f213245c);
                if ("setGameTab".equals(j30Var.f213243a)) {
                    q2Var.a(liteAppGameTabUI.getContext(), jSONObject);
                    if (z6Var == null) {
                        z6Var = new z6(null);
                    }
                    z6Var.f133458a = jSONObject;
                } else if (j61.b1.NAME.equals(j30Var.f213243a)) {
                    q2Var.c(liteAppGameTabUI.getContext(), jSONObject);
                    if (z6Var == null) {
                        z6Var = new z6(null);
                    }
                    z6Var.f133459b = jSONObject;
                } else if ("setPageTitle".equals(j30Var.f213243a)) {
                    q2Var.d(liteAppGameTabUI.getContext(), jSONObject);
                    if (z6Var == null) {
                        z6Var = new z6(null);
                    }
                    z6Var.f133460c = jSONObject;
                } else if ("setNavigationBarButtons".equals(j30Var.f213243a)) {
                    q2Var.b(liteAppGameTabUI.getContext(), jSONObject);
                    if (z6Var == null) {
                        z6Var = new z6(null);
                    }
                    z6Var.f133461d = jSONObject;
                } else if ("setNavigationBarHidden".equals(j30Var.f213243a) && jSONObject.has("navigationBarHidden") && liteAppGameTabUI.f132555f != null) {
                    if (jSONObject.optBoolean("navigationBarHidden", false)) {
                        liteAppGameTabUI.f132555f.setVisibility(8);
                    } else {
                        liteAppGameTabUI.f132555f.setVisibility(0);
                    }
                }
                map.put(j30Var.f213245c, z6Var);
                return true;
            } catch (JSONException unused) {
                return false;
            }
        }
    }

    public LiteAppGameTabUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.E = new IListener<GameLifecycleNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.ui.LiteAppGameTabUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2013420617;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppGameTabUI liteAppGameTabUI;
                GameLifecycleNotifyEvent gameLifecycleNotifyEvent = (GameLifecycleNotifyEvent) iEvent;
                if (!"com.tencent.mm.game.ACTION_EXIT".equals(gameLifecycleNotifyEvent.f51710g.f213990a) || (liteAppGameTabUI = LiteAppGameTabUI.this) == null || liteAppGameTabUI.isFinishing() || System.identityHashCode(liteAppGameTabUI) != gameLifecycleNotifyEvent.f51710g.f213991b) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppGameTabUI", "%s exit!", liteAppGameTabUI.getClass().getSimpleName());
                liteAppGameTabUI.finish();
                return false;
            }
        };
        this.F = 1.0f;
        this.G = new GameWebTabUI.IPCInvoke_readGameLifeConversation();
        this.K = new IListener<handleGameTabNavigationEvent>(b0Var2) { // from class: com.tencent.mm.plugin.game.ui.LiteAppGameTabUI.9
            public AnonymousClass9(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1425682821;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                handleGameTabNavigationEvent handlegametabnavigationevent = (handleGameTabNavigationEvent) iEvent;
                LiteAppGameTabUI liteAppGameTabUI = LiteAppGameTabUI.this;
                if (liteAppGameTabUI.isPaused()) {
                    return true;
                }
                com.tencent.mm.plugin.game.model.q2 q2Var = new com.tencent.mm.plugin.game.model.q2();
                try {
                    JSONObject jSONObject = new JSONObject(handlegametabnavigationevent.f52350g.f213244b);
                    HashMap map = liteAppGameTabUI.f132559m;
                    j30 j30Var = handlegametabnavigationevent.f52350g;
                    z6 z6Var = (z6) map.get(j30Var.f213245c);
                    if ("setGameTab".equals(j30Var.f213243a)) {
                        q2Var.a(liteAppGameTabUI.getContext(), jSONObject);
                        if (z6Var == null) {
                            z6Var = new z6(null);
                        }
                        z6Var.f133458a = jSONObject;
                    } else if (j61.b1.NAME.equals(j30Var.f213243a)) {
                        q2Var.c(liteAppGameTabUI.getContext(), jSONObject);
                        if (z6Var == null) {
                            z6Var = new z6(null);
                        }
                        z6Var.f133459b = jSONObject;
                    } else if ("setPageTitle".equals(j30Var.f213243a)) {
                        q2Var.d(liteAppGameTabUI.getContext(), jSONObject);
                        if (z6Var == null) {
                            z6Var = new z6(null);
                        }
                        z6Var.f133460c = jSONObject;
                    } else if ("setNavigationBarButtons".equals(j30Var.f213243a)) {
                        q2Var.b(liteAppGameTabUI.getContext(), jSONObject);
                        if (z6Var == null) {
                            z6Var = new z6(null);
                        }
                        z6Var.f133461d = jSONObject;
                    } else if ("setNavigationBarHidden".equals(j30Var.f213243a) && jSONObject.has("navigationBarHidden") && liteAppGameTabUI.f132555f != null) {
                        if (jSONObject.optBoolean("navigationBarHidden", false)) {
                            liteAppGameTabUI.f132555f.setVisibility(8);
                        } else {
                            liteAppGameTabUI.f132555f.setVisibility(0);
                        }
                    }
                    map.put(j30Var.f213245c, z6Var);
                    return true;
                } catch (JSONException unused) {
                    return false;
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0274  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.tencent.mm.ipcinvoker.r, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K6(android.view.ViewGroup r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.LiteAppGameTabUI.K6(android.view.ViewGroup, java.lang.String):void");
    }

    public final void L6(Uri uri) throws JSONException {
        String query = uri.getQuery();
        boolean z16 = x8.f182599a;
        if (query == null) {
            query = "";
        }
        String[] strArrSplit = query.split("&");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return;
        }
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split("=");
            if (strArrSplit2 != null && strArrSplit2.length == 2) {
                try {
                    if (this.f132567u == null) {
                        this.f132567u = new JSONObject();
                    }
                    this.f132567u.put(strArrSplit2[0], strArrSplit2[1]);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteAppGameTabUI", e16, "JSONException", new Object[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.ui.LiteAppGameTabUI.M6():void");
    }

    public final void N6() throws Resources.NotFoundException {
        vv2.i5 i5VarP;
        String string = this.f132561o.getString("rawUrl");
        this.I = new a7(null);
        Uri uri = Uri.parse(string);
        String queryParameter = uri.getQueryParameter("immersiveUIStyle");
        boolean z16 = x8.f182599a;
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.equals("1")) {
            this.I.f132600a = true;
        }
        this.H = new x6(this);
        String queryParameter2 = uri.getQueryParameter("immersivePageBgIsDark");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if (queryParameter2.equals("1")) {
            this.I.f132601b = true;
        } else {
            String queryParameter3 = uri.getQueryParameter("immersivePageBgIsDark");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            if (queryParameter3.equals("2") && oj.C()) {
                this.I.f132601b = true;
            } else {
                this.I.f132601b = false;
            }
        }
        String queryParameter4 = uri.getQueryParameter("hide_share_option");
        if ((queryParameter4 != null ? queryParameter4 : "").equals("1")) {
            this.I.getClass();
        }
        String string2 = this.f132561o.getString("rawUrl");
        if (!x8.K0(string2)) {
            Uri uri2 = Uri.parse(string2);
            String queryParameter5 = uri2.getQueryParameter("nav_color");
            if (oj.C()) {
                queryParameter5 = uri2.getQueryParameter("darkmode_nav_color");
            }
            if (!x8.K0(queryParameter5)) {
                try {
                    this.f132561o.putInt("customize_status_bar_color", Color.parseColor("#" + queryParameter5));
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        int i16 = this.f132561o.getInt("customize_status_bar_color");
        this.f132553J = i16;
        if (i16 == 0 && (i5VarP = com.tencent.mm.plugin.game.commlib.i.p()) != null && !x8.K0(i5VarP.f386508d) && !x8.K0(i5VarP.f386510f)) {
            try {
                if (oj.C()) {
                    this.f132553J = Color.parseColor(i5VarP.f386510f);
                } else {
                    this.f132553J = Color.parseColor(i5VarP.f386508d);
                }
            } catch (IllegalArgumentException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppGameTabUI", "parse color: " + e16.getMessage(), null);
            }
            if (this.f132553J == 0) {
                AppCompatActivity context = getContext();
                Object obj = u3.j.f369215a;
                this.f132553J = u3.f.a(context, R.color.bk);
            }
        }
        xv2.e eVar = this.f132555f;
        if (eVar != null) {
            int i17 = this.f132553J;
            a7 a7Var = this.I;
            eVar.b(i17, a7Var.f132600a, a7Var.f132601b);
        }
    }

    public void O6(Intent intent) {
        String str = "";
        String stringExtra = intent != null ? intent.getStringExtra("game_tab_entrance_msgid") : "";
        com.tencent.mm.plugin.game.model.e1 e1VarM1 = !x8.K0(stringExtra) ? ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().M1(stringExtra) : ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().K1(null);
        if (e1VarM1 != null) {
            e1VarM1.y0();
            String str2 = this.f132565s;
            if (str2 != null && str2.equals(e1VarM1.F2.f132099b)) {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().o2(e1VarM1.field_gameMsgId);
                return;
            }
            str = e1VarM1.F2.f132099b;
        }
        if (this.f132554e != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new w6(this, str));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.f132561o.getBoolean("back_to_find_page")) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            intent.putExtra("preferred_tab", 2);
            oq4.l.u(this, ".ui.LauncherUI", intent, null);
            overridePendingTransition(R.anim.e4, R.anim.ed);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bek;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws JSONException {
        if (!this.f132571y) {
            super.onBackPressed();
        }
        View view = this.f132556g;
        if (view instanceof WxaLiteAppBaseView) {
            WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) view;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_REASON, "backpress");
            } catch (JSONException unused) {
            }
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(wxaLiteAppBaseView.getAppUuid(), Integer.parseInt(wxaLiteAppBaseView.getFlutterViewName()), "app.rightGesture", jSONObject);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        boolean zC = oj.C();
        if (oj.C() != this.A) {
            N6();
            this.A = zC;
            LiteAppCenter.updateDarkMode(zC);
            ((rd5.t0) rd5.t0.f344539d).g(new y6(this));
            if (this.f132554e != null) {
                int iZ = aw2.f.z(this.f132563q.f132714f);
                int iZ2 = aw2.f.z(this.f132563q.f132715g);
                if (oj.C()) {
                    if (iZ2 != 0) {
                        this.f132554e.getGameTabWidget().setBackgroundColor(iZ2);
                    } else {
                        this.f132554e.getGameTabWidget().setBackgroundResource(R.color.x);
                    }
                } else if (iZ != 0) {
                    this.f132554e.getGameTabWidget().setBackgroundColor(iZ);
                } else {
                    this.f132554e.getGameTabWidget().setBackgroundResource(R.color.UN_BW_97);
                }
            }
        }
        int i16 = configuration.orientation;
        if (i16 == 2 && !this.B) {
            this.B = true;
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            DisplayMetrics displayMetrics2 = LiteAppCenter.mDisplayMetrics;
            if (displayMetrics2 != null) {
                displayMetrics.setTo(displayMetrics2);
            }
            yv2.u uVar = this.f132554e;
            if (uVar != null) {
                GameTabWidget2 gameTabWidget = uVar.getGameTabWidget();
                gameTabWidget.getClass();
                gameTabWidget.post(new com.tencent.mm.plugin.game.ui.chat_tab.r0(gameTabWidget));
            }
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 4100);
            return;
        }
        if (i16 != 1 || !this.B) {
            float f16 = configuration.fontScale;
            if (f16 == this.F || !LiteAppCenter.fontScaleFollowSystem) {
                return;
            }
            this.F = f16;
            LiteAppCenter.updateFontScale(f16);
            return;
        }
        this.B = false;
        DisplayMetrics displayMetrics3 = getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics4 = LiteAppCenter.mDisplayMetrics;
        if (displayMetrics4 != null) {
            displayMetrics3.setTo(displayMetrics4);
        }
        yv2.u uVar2 = this.f132554e;
        if (uVar2 != null) {
            GameTabWidget2 gameTabWidget2 = uVar2.getGameTabWidget();
            gameTabWidget2.getClass();
            gameTabWidget2.post(new com.tencent.mm.plugin.game.ui.chat_tab.r0(gameTabWidget2));
        }
        getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-4101));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException {
        JSONObject jSONObject;
        customfixStatusbar(true);
        super.onCreate(bundle);
        hideTitleView();
        Bundle extras = getIntent().getExtras();
        this.f132561o = extras;
        if (extras == null) {
            finish();
            return;
        }
        this.f132564r = System.currentTimeMillis() - this.f132561o.getLong("start_time", System.currentTimeMillis());
        this.f132565s = this.f132561o.getString("game_tab_key");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.i42);
        vv2.e1 e1VarG = com.tencent.mm.plugin.game.commlib.i.g();
        if (e1VarG != null && e1VarG.f386360i != null && e1VarG.f386355d == 5) {
            this.C = true;
            this.D = this.f132561o.getString("game_index_setting_default_jump_url");
        }
        this.f132561o.putBoolean("game_index_setting_jump_lite", this.C);
        this.f132563q = (GameTabData2) getIntent().getParcelableExtra("game_tab_data");
        if (!this.C || e1VarG == null || x8.K0(e1VarG.f386360i.f386384d)) {
            for (K k16 : this.f132563q.f132712d.keySet()) {
                GameTabData2.TabItem tabItem = (GameTabData2.TabItem) this.f132563q.f132712d.get(k16);
                if (tabItem != null && !x8.K0(tabItem.f132735y.f132737d) && (com.tencent.mm.plugin.game.commlib.i.l() == null || !com.tencent.mm.plugin.game.commlib.i.l().f386838d.contains(tabItem.f132735y.f132737d))) {
                    if (aw2.f.m(tabItem.f132735y.f132737d) || !x8.K0(this.f132561o.getString("game_entrance_query"))) {
                        K6(viewGroup, k16);
                    } else {
                        GameTabData2.TabItemLiteApp tabItemLiteApp = tabItem.f132735y;
                        aw2.f.H(tabItemLiteApp.f132740g, tabItemLiteApp.f132737d, tabItem.f132728r);
                    }
                }
            }
        } else if (aw2.f.m(e1VarG.f386360i.f386384d) || !x8.K0(this.f132561o.getString("game_entrance_query"))) {
            K6(viewGroup, this.f132563q.f132713e);
        } else {
            vv2.f1 f1Var = e1VarG.f386360i;
            aw2.f.H(f1Var.f386387g, f1Var.f386384d, this.D);
        }
        try {
            jSONObject = new JSONObject(this.f132561o.getString("query"));
            this.f132567u = jSONObject;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteAppGameTabUI", e16, "JSONException", new Object[0]);
        }
        String string = jSONObject.has("business_data") ? this.f132567u.getString("business_data") : "";
        L6(Uri.parse(this.f132561o.getString("rawUrl")));
        if (!x8.K0(this.f132561o.getString("game_entrance_query"))) {
            try {
                this.f132567u.put("business_data", string);
                this.f132567u.remove("gameMsgId");
                this.f132567u.remove("localMsgId");
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteAppGameTabUI", e17, "JSONException", new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppGameTabUI", "open liteapp query: " + this.f132567u.toString(), null);
        this.f132561o.putString("query", this.f132567u.toString());
        String stringExtra = getIntent().getStringExtra("game_tab_key");
        this.f132555f = (xv2.e) this.f132557h.get(stringExtra);
        this.f132556g = (View) this.f132558i.get(stringExtra);
        xv2.e eVar = this.f132555f;
        if (eVar != null) {
            eVar.setVisibility(0);
            View view = this.f132556g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!this.C) {
            this.f132554e = com.tencent.mm.plugin.game.ui.chat_tab.q0.a(this, viewGroup);
        }
        this.H = new s6(this);
        M6();
        boolean zE = oj.E(getResources());
        this.A = zE;
        LiteAppCenter.updateDarkMode(zE);
        com.tencent.mm.plugin.game.commlib.util.i.a(this);
        this.K.alive();
        this.f132569w = new kk4.v();
        N6();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ke((View) this.f132558i.get(stringExtra), this.f132561o, false, false, this.f132562p, null);
        String string2 = this.f132561o.getString("wechat_pkgid", "");
        String string3 = this.f132561o.getString("rawUrl");
        if (!x8.K0(string3)) {
            aw2.f.H(string2, null, string3);
        }
        ((HashSet) this.f132560n).add((View) this.f132558i.get(stringExtra));
        this.F = LiteAppCenter.fontScaleFollowSystem ? getResources().getConfiguration().fontScale : LiteAppCenter.fontScale;
        overridePendingTransition(R.anim.ea, R.anim.e6);
        this.E.alive();
        ((rd5.t0) rd5.t0.f344539d).g(new t6(this));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.GameWebViewUI)).sd(this, qq1.a.Game);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(10);
        supportRequestWindowFeature(1);
        supportRequestWindowFeature(9);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        nv2.b.a(hashCode());
        com.tencent.mm.plugin.game.commlib.util.i.f(this);
        for (xv2.e eVar : this.f132557h.values()) {
            eVar.getClass();
            ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
            ts1.u uVar = eVar.D;
            ((ss1.q) sVar).getClass();
            LinkedList linkedList = com.tencent.mm.plugin.downloader_app.model.k0.f91919v;
            com.tencent.mm.plugin.downloader_app.model.i0.f91916a.getClass();
            com.tencent.mm.plugin.downloader_app.model.k0.f91919v.remove(uVar);
            eVar.T.dead();
        }
        this.f132569w.f291108f.a();
        this.K.dead();
        com.tencent.mm.ipcinvoker.d0.h(this.H);
        this.H = null;
        this.E.dead();
        LiteAppLifeCycleEvent liteAppLifeCycleEvent = new LiteAppLifeCycleEvent();
        liteAppLifeCycleEvent.f51815g.f214096a = 3;
        liteAppLifeCycleEvent.e();
        com.tencent.mm.plugin.game.ui.chat_tab.q0.b(this);
        com.tencent.mm.plugin.game.i1 i1Var = (com.tencent.mm.plugin.game.i1) ((vt2.q1) bv4.n0.c(vt2.q1.class));
        i1Var.getClass();
        try {
            ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.plugin.game.h1(i1Var, "game.gameCenterExit", new lf0.g()), "GameLiteAppStoreService.SerialQueue");
        } catch (Exception e16) {
            Log.e("MicroMsg.GameLiteAppStoreService", "notifyGameCenterExit exp:" + e16);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws JSONException, Resources.NotFoundException {
        super.onNewIntent(intent);
        overridePendingTransition(R.anim.c9, R.anim.c9);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppGameTabUI", "onNewIntent", null);
        if (intent == null) {
            return;
        }
        setIntent(intent);
        String stringExtra = intent.getStringExtra("game_tab_key");
        if (stringExtra != null) {
            String str = this.f132565s;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (str.equalsIgnoreCase(stringExtra)) {
                return;
            }
            this.f132565s = stringExtra;
            ((rd5.t0) rd5.t0.f344539d).g(new p6(this));
            xv2.e eVar = this.f132555f;
            if (eVar != null) {
                eVar.setVisibility(8);
            }
            View view = this.f132556g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f132555f = (xv2.e) this.f132557h.get(stringExtra);
            View view2 = (View) this.f132558i.get(stringExtra);
            this.f132556g = view2;
            if (!((HashSet) this.f132560n).contains(view2)) {
                this.f132561o = intent.getExtras();
                N6();
                try {
                    this.f132567u = new JSONObject(this.f132561o.getString("query"));
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteAppGameTabUI", e16, "JSONException", new Object[0]);
                }
                L6(Uri.parse(this.f132561o.getString("rawUrl")));
                this.f132561o.putString("query", this.f132567u.toString());
                M6();
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ke((View) this.f132558i.get(stringExtra), this.f132561o, false, false, this.f132562p, null);
                ((HashSet) this.f132560n).add((View) this.f132558i.get(stringExtra));
            }
            xv2.e eVar2 = this.f132555f;
            if (eVar2 == null || this.f132556g == null) {
                return;
            }
            eVar2.setVisibility(0);
            View view3 = this.f132556g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z6 z6Var = (z6) this.f132559m.get(this.f132565s);
            com.tencent.mm.plugin.game.model.q2 q2Var = new com.tencent.mm.plugin.game.model.q2();
            if (z6Var != null) {
                if (z6Var.f133458a != null) {
                    q2Var.a(getContext(), z6Var.f133458a);
                }
                if (z6Var.f133459b != null) {
                    q2Var.c(getContext(), z6Var.f133459b);
                }
                if (z6Var.f133460c != null) {
                    q2Var.d(getContext(), z6Var.f133460c);
                }
                if (z6Var.f133461d != null) {
                    q2Var.b(getContext(), z6Var.f133461d);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        nv2.b.c(hashCode());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f132570x > 1000) {
            nv2.e.b((int) ((jCurrentTimeMillis - this.f132568v) / 1000), this.f132561o.getString("rawUrl") + "&date_source=1", this.f132572z);
            this.f132570x = jCurrentTimeMillis;
        }
        this.G.invoke(new IPCInteger(2), L);
        this.f132569w.f291108f.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        int i16;
        super.onResume();
        if (this.f132563q.f132716h != null) {
            int i17 = Build.VERSION.SDK_INT;
            if (i17 >= 29) {
                getWindow().setNavigationBarContrastEnforced(false);
                i16 = 16;
            } else {
                i16 = 0;
            }
            getWindow().getDecorView().setSystemUiVisibility(i16 | 512 | 1024 | 256);
            Window window = getWindow();
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
                window.setNavigationBarColor(0);
                if (i17 >= 28) {
                    window.setNavigationBarDividerColor(0);
                }
            }
            if (nk.f(this)) {
                this.f132554e.post(new q6(this));
            }
        }
        HashSet hashSet = (HashSet) this.f132566t;
        if (!hashSet.contains(this.f132565s)) {
            HashMap map = new HashMap();
            map.put("__gameTabFirstShow__", 1);
            this.f132562p.d(map);
            hashSet.add(this.f132565s);
        }
        nv2.b.b(hashCode());
        this.G.invoke(new IPCInteger(1), L);
        this.f132568v = System.currentTimeMillis();
        this.f132569w.f291108f.d();
    }
}
