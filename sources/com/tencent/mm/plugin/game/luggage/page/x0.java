package com.tencent.mm.plugin.game.luggage.page;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizFinderLineStatusChangedEvent;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.webview.luggage.ipc.ActiveMainProcessTask;
import com.tencent.mm.plugin.webview.luggage.k2;
import com.tencent.mm.plugin.webview.luggage.u1;
import com.tencent.mm.plugin.webview.luggage.x2;
import com.tencent.mm.plugin.webview.luggage.x3;
import com.tencent.mm.plugin.webview.luggage.y1;
import com.tencent.mm.plugin.webview.luggage.z2;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuImageButton;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import vv2.i5;

/* loaded from: classes6.dex */
public class x0 extends com.tencent.mm.plugin.webview.luggage.e0 implements kk4.z {

    /* renamed from: b2 */
    public static final /* synthetic */ int f131532b2 = 0;
    public boolean A1;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public final kk4.v E1;
    public final GameWebPerformanceInfo F1;
    public long G1;
    public long H1;
    public final kk4.d0 I1;
    public long J1;
    public final Map K1;
    public ViewGroup L1;
    public boolean M1;
    public boolean N1;
    public l O1;
    public boolean P1;
    public boolean Q1;
    public boolean R1;
    public long S1;
    public long T1;
    public long U1;
    public IListener V1;
    public String W1;
    public boolean X1;
    public long Y1;
    public w0 Z1;

    /* renamed from: a2 */
    public sj1.q f131533a2;

    /* renamed from: x1 */
    public View f131534x1;

    /* renamed from: y1 */
    public GameMenuImageButton f131535y1;

    /* renamed from: z1 */
    public boolean f131536z1;

    public x0(zc.x xVar, zc.o0 o0Var, Bundle bundle) {
        qv2.i iVar;
        super(xVar, o0Var, bundle);
        this.f131536z1 = false;
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.J1 = 0L;
        this.K1 = new HashMap();
        this.N1 = false;
        this.P1 = false;
        this.Q1 = true;
        this.R1 = false;
        this.S1 = 0L;
        this.T1 = 0L;
        this.U1 = 0L;
        this.V1 = null;
        this.X1 = false;
        this.Y1 = 0L;
        this.f131533a2 = null;
        this.E1 = new m0(this);
        m2.j("MicroMsg.GameWebPage", "initWebPageEnd, __Time__\uff0c time: %d", Long.valueOf(System.currentTimeMillis()));
        String string = bundle.getString("rawUrl");
        GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(string);
        this.F1 = gameWebPerformanceInfoB;
        gameWebPerformanceInfoB.f64177e = P();
        gameWebPerformanceInfoB.B = System.currentTimeMillis();
        this.I1 = R(string);
        Bundle bundle2 = this.f443453n;
        String string2 = bundle2.getString("rawUrl");
        if (!x8.K0(string2)) {
            Uri uri = Uri.parse(string2);
            String queryParameter = oj.C() ? uri.getQueryParameter("darkmode_nav_color") : uri.getQueryParameter("nav_color");
            if (!x8.K0(queryParameter)) {
                try {
                    bundle2.putInt("customize_status_bar_color", Color.parseColor("#" + queryParameter));
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        String strM = x8.M(string);
        if (strM != null && strM.equals(w9.a(R.string.fxy))) {
            this.f443451i.f443415e = ad.c.f2452a;
        }
        S().f25356l = new k0(this);
        ((b0) this.f443451i.h()).setRawUrl(string);
        nj4.n nVar = this.f172146p;
        if (nVar != null) {
            nVar.evaluateJavascript(";(function(){return window.devicePixelRatio})();", new com.tencent.mm.plugin.game.luggage.o());
        }
        this.f172146p.addJavascriptInterface(new qv2.m(u1.a(this)), "WxGameJsCoreNative");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_game_create_jscore_android, false)) {
            LinkedList linkedList = qv2.j.f340481m;
            synchronized (qv2.j.class) {
                LinkedList linkedList2 = qv2.j.f340481m;
                qv2.j jVar = (qv2.j) linkedList2.peek();
                if (jVar == null || (iVar = jVar.f340484h) == qv2.i.destroyed) {
                    m2.j("MicroMsg.GameJsCore", "create new", null);
                    linkedList2.addFirst(new qv2.j());
                } else if (iVar == qv2.i.stopped) {
                    jVar.f340484h = qv2.i.inited;
                    jVar.f340482f.a(new qv2.f(jVar, "onResume"));
                }
            }
            N("created", u1.a(this), string);
        }
        this.Z1 = new n0(this);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public void C(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.GameWebPage", "onUrlLoadingFinished, url = %s, __Time__, time = %d", str, Long.valueOf(jCurrentTimeMillis));
        com.tencent.mm.plugin.webview.model.k.b(this.f172146p);
        this.f172155t.setOptionEnable(true);
        w();
        x2 x2Var = this.D;
        if (x2Var != null) {
            x2Var.e2("rawUrl", str);
            x2Var.w2(str);
        }
        HandOffURL handOffURL = this.F;
        if (handOffURL != null) {
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            handOffURL.setUrl(str);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.F);
        }
        GameWebPerformanceInfo gameWebPerformanceInfo = this.F1;
        if (gameWebPerformanceInfo.F == 0) {
            gameWebPerformanceInfo.F = jCurrentTimeMillis;
        }
        kk4.d0 d0Var = this.I1;
        if (d0Var.f291028e == 0) {
            d0Var.f291028e = jCurrentTimeMillis;
        }
        try {
            if (!this.A1) {
                this.A1 = true;
                td0.a.a().b(7, URLEncoder.encode(s()), "", jCurrentTimeMillis - d0Var.f291024a);
            }
        } catch (Exception unused) {
        }
        com.tencent.mm.plugin.game.luggage.v0.a(this.f443451i, this.P);
        kk4.u uVar = this.E1.f291108f;
        uVar.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        kk4.v vVar = uVar.f291102a;
        vVar.f291105c = jCurrentTimeMillis2;
        vVar.f291106d = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public void D(int i16, String str, String str2) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.GameWebPage", "onReceivedError, errorCode: %d, description: %s, failingUrl: %s , time: %d", Integer.valueOf(i16), str, str2, Long.valueOf(jCurrentTimeMillis));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errcode", i16);
            jSONObject.put("errurl", str2);
            td0.a.a().b(8, URLEncoder.encode(s()), URLEncoder.encode(jSONObject.toString()), jCurrentTimeMillis - this.I1.f291024a);
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public void E(String str, String str2, Map map) {
        m2.j("MicroMsg.LuggageMMWebPage", "onUrlRedirect, reqUrl = %s, full = %s", str, str2);
        if (x8.K0(this.P)) {
            this.P = str2;
        }
        nj4.n nVar = this.f172146p;
        if (x8.K0(str2) || nVar == null) {
            m2.e("MicroMsg.LuggageGetA8KeyUtil", "url is null", null);
        } else {
            com.tencent.mm.ipcinvoker.w0.c(true, new com.tencent.mm.plugin.webview.luggage.x(str2, map, nVar));
        }
        zc.o0 webCore = this.f172146p.getWebCore();
        if (!x8.K0(str2)) {
            com.tencent.mm.ipcinvoker.w0.c(true, new com.tencent.mm.plugin.webview.luggage.w(webCore, str2));
        }
        boolean zY = y(str);
        zc.o0 o0Var = this.f443451i;
        if (!zY && !this.T && !this.f172147p0 && !this.Z) {
            o0Var.f443429i.stopLoading();
            if (map == null || map.size() <= 0) {
                o0Var.j(str2);
            } else {
                o0Var.f443429i.loadUrl(str2, map);
            }
        }
        b0 b0Var = (b0) o0Var.h();
        b0Var.R = str2;
        b0Var.S = map;
        if (x8.K0(str2)) {
            m2.j("MicroMsg.LuggageGameUinKeyHolder", "setFullUrlAndHeaders, fullUrl is null", null);
        } else if (Uri.parse(str2).getHost().equals(w9.a(R.string.fxy))) {
            com.tencent.mm.plugin.game.luggage.h0.f131149a = str2;
            com.tencent.mm.plugin.game.luggage.h0.f131150b = System.currentTimeMillis() / 1000;
        } else {
            m2.j("MicroMsg.LuggageGameUinKeyHolder", "setFullUrlAndHeaders, host is not wxgame", null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zEquals = str.equals(s());
        GameWebPerformanceInfo gameWebPerformanceInfo = this.F1;
        if (zEquals) {
            m2.j("MicroMsg.GameWebPage", "getA8Key end, __Time__, time: %d", Long.valueOf(jCurrentTimeMillis));
            gameWebPerformanceInfo.H = jCurrentTimeMillis;
        }
        if (gameWebPerformanceInfo.D == 0) {
            gameWebPerformanceInfo.D = jCurrentTimeMillis;
        }
        kk4.d0 d0Var = this.I1;
        if (d0Var.f291030g == 0) {
            d0Var.f291030g = System.currentTimeMillis();
        }
        nj4.n nVar2 = this.f172146p;
        if (x8.K0(str2) || nVar2 == null) {
            m2.e("MicroMsg.LuggageGetA8KeyUtil", "url is null", null);
        } else {
            com.tencent.mm.ipcinvoker.w0.c(true, new com.tencent.mm.plugin.game.luggage.u0(str2, map, nVar2));
        }
        com.tencent.mm.plugin.game.luggage.v0.a(o0Var, str2);
        this.C1 = true;
    }

    @Override // kk4.z
    public Map K1() {
        HashMap map = new HashMap();
        map.put(21, P());
        map.put(22, w4.c(a3.f181960a));
        map.put(23, String.valueOf(q7.c.b(a3.f181960a)));
        String strS = s();
        try {
            boolean z16 = x8.f182599a;
            map.put(24, eo.r0.b(strS == null ? "" : strS, rv.f32703b));
        } catch (UnsupportedEncodingException unused) {
        }
        map.put(25, Integer.valueOf(y(strS) ? 1 : 0));
        map.put(26, 1);
        if (this instanceof c1) {
            map.put(27, 1);
        } else {
            map.put(27, 0);
        }
        WepkgVersion wepkgVersion = S().f25350f;
        map.put(28, wepkgVersion != null ? wepkgVersion.f178160f : "");
        S().getClass();
        map.put(29, cm4.b.a());
        return map;
    }

    public final void L() {
        if (x8.K0(this.W1)) {
            return;
        }
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
        if (((Boolean) ((oh5.n) com.tencent.mm.pluginsdk.model.z.f179193l).getValue()).booleanValue()) {
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
            if (com.tencent.mm.pluginsdk.model.z.f179197p && com.tencent.mm.pluginsdk.model.z.f179198q != 2) {
                zVar.s(9L);
                zVar.a(com.tencent.mm.pluginsdk.model.z.f179186e, true, 5, com.tencent.mm.pluginsdk.model.s.f179144d);
            }
            com.tencent.mm.pluginsdk.model.z.f179197p = false;
            String str = this.W1;
            if (x8.K0(str)) {
                m2.j("MicroMsg.GameWebPage", "startCheck fail bizUserName is null", null);
                return;
            }
            if (this.f131533a2 == null) {
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
                this.f131533a2 = new com.tencent.mm.pluginsdk.model.f(9);
            }
            ((com.tencent.mm.pluginsdk.model.f) this.f131533a2).a(str);
        }
    }

    public void M(Runnable runnable) {
        if (!this.R1) {
            this.R1 = true;
            this.f172146p.evaluateJavascript("window.performance.getEntriesByName('first-contentful-paint')[0].startTime", new s0(this, runnable));
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void N(String str, String str2, String str3) {
        if (qv2.j.d() != null) {
            qv2.j jVarD = qv2.j.d();
            jVarD.getClass();
            m2.j("MicroMsg.GameJsCore", "onPageLifeChanged, state:[%s], pageId:[%s], url:[%s]", str, str2, str3);
            jVarD.f340482f.a(new qv2.g(jVarD, str, str3, str2));
        }
    }

    public String O() {
        return this.f443453n.getString("game_pre_inject_data");
    }

    public String P() {
        return (hashCode() & Integer.MAX_VALUE) + "_" + (s().hashCode() & Integer.MAX_VALUE);
    }

    public String Q() throws JSONException {
        String string = this.f443453n.getString("key_extData");
        if (x8.K0(string)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("extData", string);
        } catch (JSONException e16) {
            m2.e("MicroMsg.GameWebPage", e16.getMessage(), null);
        }
        return jSONObject.toString();
    }

    public kk4.d0 R(String str) {
        return kk4.d0.b(str);
    }

    public cm4.x S() {
        return ((b0) this.f172146p).getWePkgPlugin();
    }

    public void T(boolean z16) {
        Context context = this.f443406d;
        if (z16) {
            this.f172155t.setVisibility(8);
            this.f172163y.setVisibility(0);
            com.tencent.mm.plugin.webview.luggage.util.c.a(((Activity) context).getWindow(), true);
        } else {
            this.f172155t.setVisibility(0);
            this.f172163y.setVisibility(8);
            com.tencent.mm.plugin.webview.luggage.util.c.a(((Activity) context).getWindow(), false);
        }
        Bundle bundle = this.f443453n;
        if (bundle.getBoolean("show_full_screen", false)) {
            if (x8.K0(bundle.getString("game_hv_menu_appid"))) {
                this.f172163y.setVisibility(0);
                return;
            }
            if (this.f131535y1 == null) {
                GameMenuImageButton gameMenuImageButton = new GameMenuImageButton(context);
                this.f131535y1 = gameMenuImageButton;
                gameMenuImageButton.a(this.f172151r, new t0(this));
            }
            this.f172163y.setVisibility(8);
        }
    }

    public void U() {
        F(new u0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean V(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.s()
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L2a
            com.tencent.mm.game.report.api.GameWebPerformanceInfo r0 = r5.F1
            long r1 = r0.G
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2a
            long r1 = java.lang.System.currentTimeMillis()
            r0.G = r1
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r6, r0}
            java.lang.String r1 = "MicroMsg.GameWebPage"
            java.lang.String r2 = "startGetA8Key, url: %s, time: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
        L2a:
            com.tencent.mm.plugin.webview.permission.d r0 = r5.f172144J
            java.util.HashSet r0 = r0.f173327a
            boolean r0 = r0.contains(r6)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L39
            r5.Q = r2
            goto L5d
        L39:
            com.tencent.mm.plugin.webview.permission.d r0 = r5.f172144J
            com.tencent.mm.plugin.webview.permission.a r3 = r5.f172158u1
            monitor-enter(r0)
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L61
            r4 = -1
            com.tencent.mm.plugin.webview.permission.h r3 = r0.t(r6, r1, r4, r3)     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r0)
            com.tencent.mm.plugin.webview.permission.h r0 = com.tencent.mm.plugin.webview.permission.h.WILL_GET
            if (r3 != r0) goto L4b
            r1 = r2
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r0}
            java.lang.String r0 = "MicroMsg.LuggageMMWebPage"
            java.lang.String r2 = "startGetA8Key, url: %s, ret: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r6)
            r5.Q = r1
        L5d:
            return r1
        L5e:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r6     // Catch: java.lang.Throwable -> L61
        L61:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.luggage.page.x0.V(java.lang.String):boolean");
    }

    @Override // zc.u0, zc.k
    public void b(String str, Bundle bundle) {
        m2.j("MicroMsg.GameWebPage", "load url, __Time__, time: %d", Long.valueOf(System.currentTimeMillis()));
        kk4.d0 d0Var = this.I1;
        if (d0Var.f291026c == 0) {
            d0Var.f291026c = System.currentTimeMillis();
        }
        v0 v0Var = new v0(this, str, bundle);
        if (com.tencent.mm.ipcinvoker.d0.g(a3.f181961b)) {
            m2.j("MicroMsg.GameWebPage", "activeIpcTask, service is alive", null);
            v0Var.run();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PBool pBool = new PBool();
        ActiveMainProcessTask activeMainProcessTask = new ActiveMainProcessTask();
        activeMainProcessTask.f172196f = new c0(this, jCurrentTimeMillis, activeMainProcessTask, pBool, v0Var, str);
        activeMainProcessTask.d();
        ((rd5.t0) rd5.t0.f344539d).j(new e0(this, pBool, v0Var), 1000L);
    }

    @Override // zc.k
    public void d() {
        lk4.l lVar;
        i1 i1Var;
        if (this.f131536z1) {
            this.f131536z1 = false;
            m2.j("MicroMsg.GameWebPage", "onBackground, __Time__, time: %d", Long.valueOf(System.currentTimeMillis()));
            IListener iListener = this.V1;
            if (iListener != null) {
                iListener.dead();
                this.V1 = null;
            }
            sj1.q qVar = this.f131533a2;
            if (qVar != null) {
                ((com.tencent.mm.pluginsdk.model.f) qVar).b();
            }
            M(new o0(this));
            zc.x xVar = this.f443408f;
            int iIndexOf = ((zc.u) xVar).f443449a.f443459d.indexOf(this);
            if (iIndexOf <= 1 || !(((zc.k) ((zc.u) xVar).f443449a.f443459d.get(iIndexOf - 1)) instanceof a)) {
                m2.j("MicroMsg.LuggageMMWebPage", "onBackground", null);
                this.X = false;
                B("onPause");
                u uVar = (u) this.f172155t;
                jv2.b bVar = uVar.G;
                if (bVar != null && (i1Var = bVar.f172607c) != null) {
                    i1Var.t();
                }
                kv2.f fVar = uVar.H;
                if (fVar != null && (lVar = fVar.f294265c) != null) {
                    lVar.b();
                }
                this.f172146p.onPause();
                this.U = false;
                x2 x2Var = this.D;
                if (x2Var != null) {
                    x2Var.F1();
                }
                x3 x3Var = this.E;
                if (x3Var != null) {
                    x3Var.A();
                }
                Iterator it = this.K1.values().iterator();
                while (it.hasNext()) {
                    ((b) it.next()).d();
                }
                m2.j("MicroMsg.GameWebPage", "report page background", null);
                nv2.b.c(hashCode());
                long jCurrentTimeMillis = System.currentTimeMillis();
                GameWebPerformanceInfo gameWebPerformanceInfo = this.F1;
                long j16 = gameWebPerformanceInfo.I;
                long j17 = this.G1;
                gameWebPerformanceInfo.I = j16 + (jCurrentTimeMillis - j17);
                this.H1 += jCurrentTimeMillis - j17;
                this.E1.f291108f.b();
                if (!this.Q1 && jCurrentTimeMillis - this.Y1 > 1000) {
                    nv2.e.b((int) ((jCurrentTimeMillis - this.G1) / 1000), u(), this.f172152r1);
                    this.Y1 = jCurrentTimeMillis;
                }
                N("background", u1.a(this), null);
            }
        }
    }

    @Override // zc.k
    public void f() throws JSONException {
        m2.j("MicroMsg.GameWebPage", "onDestroy, __Time__, time: %d", Long.valueOf(System.currentTimeMillis()));
        boolean z16 = this.V;
        x3 x3Var = this.E;
        if (!z16) {
            this.V = true;
            m2.j("MicroMsg.LuggageMMWebPage", "onDestroy", null);
            this.f172156t1.dead();
            this.B.f172637j = null;
            synchronized (u1.f172594a) {
                u1.f172596c.remove(this);
                u1.f172597d.remove(u1.a(this));
            }
            this.f172151r.removeAllViews();
            Context context = a3.f181960a;
            zc.o0 o0Var = this.f443451i;
            o0Var.l(context);
            x2 x2Var = this.D;
            if (x2Var != null) {
                x2Var.r2();
            }
            if (x3Var != null) {
                if (x3Var.s()) {
                    MultiTaskInfo multiTaskInfo = x3Var.f13397a;
                    String str = multiTaskInfo != null ? multiTaskInfo.field_id : null;
                    com.tencent.mm.plugin.webview.permission.d dVar = this.f172144J;
                    HashMap map = z2.f172689a;
                    if (!map.containsKey(str)) {
                        int i16 = k2.f172515a;
                        Context context2 = a3.f181960a;
                        ConcurrentHashMap concurrentHashMap = zc.q0.f443441a;
                        o0Var.l(context2);
                        ConcurrentHashMap concurrentHashMap2 = o0Var.f443414d;
                        Iterator it = concurrentHashMap2.keySet().iterator();
                        while (it.hasNext()) {
                            o0Var.f443430m.f380922e.remove((String) it.next());
                        }
                        concurrentHashMap2.clear();
                        o0Var.f443428h = null;
                        o0Var.f443415e = null;
                        o0Var.f443431n = true;
                        ConcurrentHashMap concurrentHashMap3 = zc.q0.f443441a;
                        concurrentHashMap3.put(Integer.valueOf(o0Var.hashCode()), o0Var);
                        m2.j(zc.q0.class.getSimpleName(), "stash, holding size: %d", Integer.valueOf(concurrentHashMap3.size()));
                        int iIntValue = Integer.valueOf(o0Var.hashCode()).intValue();
                        com.tencent.mm.plugin.webview.permission.k.f173373a.put(Integer.valueOf(o0Var.hashCode()), dVar);
                        m2.j("MicroMsg.LuggageWebViewFloatBallManager", "onMultiTaskItemClick, stash, ballKey = %s, ticket = %d", str, Integer.valueOf(iIntValue));
                        map.put(str, Integer.valueOf(iIntValue));
                    }
                } else {
                    B("onDestroy");
                }
            }
            if (this.F != null) {
                ((mx2.i) bv4.n0.c(mx2.i.class)).be(this.F);
            }
            com.tencent.mm.plugin.webview.permission.d dVar2 = this.f172144J;
            dVar2.f173342p = true;
            dVar2.f173328b.clear();
            this.f172155t.d();
            AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.f172150q1;
            if (accessibilityStateChangeListener != null) {
                this.f172148p1.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
            }
        }
        nv2.b.a(hashCode());
        this.E1.f291108f.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        GameWebPerformanceInfo gameWebPerformanceInfo = this.F1;
        gameWebPerformanceInfo.f64175J = jCurrentTimeMillis;
        if (!this.f443453n.getBoolean("from_bag", false)) {
            td0.a aVarA = td0.a.a();
            if (aVarA != null) {
                aVarA.e(gameWebPerformanceInfo);
            }
            try {
                if (!this.B1) {
                    this.B1 = true;
                    JSONObject jSONObject = new JSONObject();
                    long j16 = this.J1;
                    kk4.d0 d0Var = this.I1;
                    if (j16 == 0) {
                        jSONObject.put("render_duration", 0);
                    } else {
                        jSONObject.put("render_duration", j16 - d0Var.f291024a);
                    }
                    td0.a.a().b(9, URLEncoder.encode(s()), URLEncoder.encode(jSONObject.toString()), System.currentTimeMillis() - d0Var.f291024a);
                }
            } catch (Exception unused) {
            }
        }
        Collection collectionValues = ((HashMap) this.K1).values();
        if (collectionValues != null && collectionValues.size() > 0) {
            Iterator it5 = collectionValues.iterator();
            while (it5.hasNext()) {
                ((b) it5.next()).f();
            }
            if (x3Var.s()) {
                MultiTaskInfo multiTaskInfo2 = x3Var.f13397a;
                z2.a(multiTaskInfo2 != null ? multiTaskInfo2.field_id : null);
            }
        }
        N("destroyed", u1.a(this), null);
    }

    @Override // zc.k
    public void g() {
        i5 i5VarP;
        if (!u1.f172595b || this.f131536z1) {
            return;
        }
        m2.j("MicroMsg.GameWebPage", "onForeground, __Time__, time: %d", Long.valueOf(System.currentTimeMillis()));
        this.f131536z1 = true;
        y1 y1Var = this.f172155t;
        if ((y1Var instanceof u) && this.V1 == null) {
            final u uVar = (u) y1Var;
            IListener<BizFinderLineStatusChangedEvent> iListener = new IListener<BizFinderLineStatusChangedEvent>(uVar) { // from class: com.tencent.mm.plugin.game.luggage.page.GameWebPage$BizFinderLineStatusChangedEventListenerImpl

                /* renamed from: d, reason: collision with root package name */
                public final WeakReference f131452d;

                {
                    super(com.tencent.mm.app.b0.f50648d);
                    this.f131452d = new WeakReference(uVar);
                    this.__eventId = -1230141771;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    WeakReference weakReference = this.f131452d;
                    if (weakReference == null || weakReference.get() == null) {
                        return false;
                    }
                    m2.j("MicroMsg.GameWebPage", "callback", null);
                    u uVar2 = (u) weakReference.get();
                    uVar2.getClass();
                    uVar2.post(new s(uVar2));
                    return false;
                }
            };
            this.V1 = iListener;
            iListener.alive();
        }
        nv2.b.b(hashCode());
        L();
        GameWebPerformanceInfo gameWebPerformanceInfo = this.F1;
        if (gameWebPerformanceInfo.f64195z == 0) {
            gameWebPerformanceInfo.f64195z = System.currentTimeMillis();
        }
        this.G1 = System.currentTimeMillis();
        this.E1.f291108f.d();
        synchronized (u1.f172594a) {
            LinkedList linkedList = u1.f172596c;
            if (linkedList.contains(this)) {
                linkedList.remove(this);
                linkedList.addLast(this);
            } else {
                linkedList.add(this);
                u1.f172597d.put(u1.a(this), this);
            }
        }
        if (!this.X) {
            this.X = true;
            m2.j("MicroMsg.LuggageMMWebPage", "onForeground", null);
            if (this.W) {
                p(false);
            } else {
                l();
                T(this.f443453n.getBoolean("show_full_screen", false));
                if (!this.R) {
                    int i16 = this.f443453n.getInt("customize_status_bar_color");
                    this.S = i16;
                    if (i16 == 0 && (i5VarP = com.tencent.mm.plugin.game.commlib.i.p()) != null && !x8.K0(i5VarP.f386508d) && !x8.K0(i5VarP.f386510f)) {
                        try {
                            if (oj.C()) {
                                this.S = Color.parseColor(i5VarP.f386510f);
                            } else {
                                this.S = Color.parseColor(i5VarP.f386508d);
                            }
                        } catch (IllegalArgumentException e16) {
                            m2.e("MicroMsg.GameWebPage", "parse color: " + e16.getMessage(), null);
                        }
                        if (this.S == 0) {
                            Context context = this.f443406d;
                            Object obj = u3.j.f369215a;
                            this.S = u3.f.a(context, R.color.bk);
                        }
                    }
                }
                if (!this.D1) {
                    this.D1 = true;
                    G();
                }
                y1 y1Var2 = this.f172155t;
                Integer num = y1Var2.B;
                if (num != null) {
                    s35.h hVar = y1Var2.f172660d;
                    hVar.f351713u = null;
                    s35.a.a(hVar, num.intValue(), !y1Var2.C);
                }
                B("onResume");
                this.f172146p.onResume();
                this.U = true;
                r(0);
                if (this.Y) {
                    this.D.E1();
                    this.E.z();
                }
                ((u) this.f172155t).l();
            }
        }
        this.U1 = System.currentTimeMillis();
        Iterator it = ((HashMap) this.K1).values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).g();
        }
        N("foreground", u1.a(this), null);
        this.Q1 = false;
    }

    @Override // zc.u0
    public void i() {
        if (this.U) {
            this.T1 += System.currentTimeMillis() - this.U1;
        }
        M(new p0(this));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0, zc.u0
    public View k() {
        View viewK = super.k();
        View viewInflate = LayoutInflater.from(this.f443406d).inflate(R.layout.bgw, (ViewGroup) this.f172165z, false);
        this.f131534x1 = viewInflate;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/page/GameWebPage", "initContentView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/game/luggage/page/GameWebPage", "initContentView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f172165z.addView(this.f131534x1, new FrameLayout.LayoutParams(-2, -2, 17));
        m2.j("MicroMsg.GameWebPage", "create vie end, time: %d", Long.valueOf(System.currentTimeMillis()));
        return viewK;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public View m() {
        u uVar = new u(this);
        this.f172155t = uVar;
        return uVar;
    }

    @Override // kk4.z
    public Map s5() {
        HashMap map = new HashMap();
        kk4.d0 d0VarC = kk4.d0.c(s());
        if (d0VarC != null) {
            map.put(30, Long.valueOf(d0VarC.f291026c - d0VarC.f291025b));
            map.put(31, Long.valueOf(d0VarC.f291027d - d0VarC.f291025b));
            map.put(32, Long.valueOf(d0VarC.f291028e - d0VarC.f291027d));
            map.put(33, Long.valueOf(d0VarC.f291030g - d0VarC.f291029f));
            map.put(34, Long.valueOf(d0VarC.f291032i - d0VarC.f291031h));
            map.put(45, Long.valueOf(d0VarC.f291033j));
            map.put(50, Long.valueOf(d0VarC.f291034k));
            map.put(38, Long.valueOf(d0VarC.f291035l));
            map.put(39, Long.valueOf(d0VarC.f291036m));
            map.put(40, Long.valueOf(d0VarC.f291037n));
            map.put(41, Long.valueOf(d0VarC.f291038o));
            map.put(42, Long.valueOf(d0VarC.f291039p));
            map.put(43, Long.valueOf(d0VarC.f291040q));
            map.put(44, Long.valueOf(d0VarC.f291041r));
            map.put(51, Long.valueOf(System.currentTimeMillis()));
            map.put(52, Long.valueOf(d0VarC.f291042s));
            map.put(70, Long.valueOf(d0VarC.f291025b - d0VarC.f291033j));
        }
        cm4.x xVarS = S();
        if (!xVarS.f25348d) {
            xVarS.f25361q = null;
        }
        map.put(49, Integer.valueOf(!x8.K0(xVarS.f25361q) ? 1 : 0));
        map.put(53, Integer.valueOf(this.Q1 ? 1 : 0));
        map.put(54, Integer.valueOf(this.P1 ? 1 : 0));
        map.put(55, Long.valueOf(this.S1));
        map.put(56, Long.valueOf(this.T1));
        return map;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public boolean v(int i16) {
        ad.c cVar = this.f443451i.f443415e;
        ad.c cVar2 = ad.c.f2452a;
        if ((cVar == null ? cVar2 : cVar) == cVar2) {
            return true;
        }
        if (cVar == null) {
            cVar = cVar2;
        }
        return cVar != ad.c.f2453b && this.f172144J.h(u()).d(i16) == 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public void w() {
        View view = this.f131534x1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/page/GameWebPage", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/luggage/page/GameWebPage", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public boolean y(String str) {
        b0 b0Var = (b0) this.f172146p;
        boolean z16 = b0Var.P;
        cm4.x xVar = b0Var.N;
        if (!z16) {
            xVar.e(str, true, false);
            b0Var.P = true;
        }
        return xVar.d(str);
    }
}
