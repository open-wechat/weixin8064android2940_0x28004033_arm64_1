package l31;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.luggage.game.page.WAGamePageViewContainerLayout;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.R;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.ipc.i0;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.keylogger.w;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.tb;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.plugin.appbrand.ze;
import com.tencent.mm.plugin.findersdk.receiver.HeadsetReceiver;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveStartInfoPayload;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.nk;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j20.u;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import jd.v;
import org.json.JSONException;
import qw2.e0;
import qw2.q1;
import qw2.r0;
import qw2.r1;
import qw2.v0;
import rd1.h0;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import rw2.b0;
import wq4.q17;

/* loaded from: classes8.dex */
public class t extends jd.o implements a, q1 {

    /* renamed from: x */
    public e f295526x;

    public t(h7 h7Var) {
        super(h7Var);
        this.f295526x = null;
    }

    @Override // jd.o, com.tencent.mm.plugin.appbrand.page.w6
    public void A(View view) {
        super.A(view);
        if (cf.a(((h7) F()).T1())) {
            View view2 = new View(I());
            view2.setBackgroundResource(R.color.u);
            WAGamePageViewContainerLayout wAGamePageViewContainerLayout = this.f279265f;
            wAGamePageViewContainerLayout.addView(view2, wAGamePageViewContainerLayout.indexOfChild(this.f279268i), new FrameLayout.LayoutParams(-1, -1));
            View view3 = new View(I());
            view3.setBackgroundDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Integer.MIN_VALUE, 0}));
            int iH = nk.h(I()) + is4.a.f(I(), R.dimen.lv);
            this.f279265f.addView(view3, new FrameLayout.LayoutParams(-1, iH));
            hd.p pVar = (hd.p) ((h7) F()).c1().H0(hd.p.class);
            if (pVar != null) {
                fd.t tVarC0 = ((hd.a) pVar).C0();
                if (tVarC0.f227852c != null && tVarC0.f227852c.f227825a.getView() != null) {
                    View view4 = tVarC0.f227852c.f227825a.getView();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view4.getLayoutParams();
                    layoutParams.topMargin = iH;
                    layoutParams.bottomMargin = 52;
                    view4.setLayoutParams(layoutParams);
                }
            }
            ((h7) F()).Q0().d(new s(this));
        }
    }

    @Override // jd.o, jd.d
    public void B(View view) {
        if (F() == null || ((h7) F()).T1() == null || !tb.a(((h7) F()).T1())) {
            return;
        }
        super.B(view);
    }

    @Override // jd.o
    public MagicBrushView O(Context context) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MagicBrushView magicBrushView = new MagicBrushView(context, new m31.p(context));
        w.f(H(), KSProcessWeAppLaunch.stepCreateMagicBrushView, "", jElapsedRealtime, SystemClock.elapsedRealtime());
        ((v0) ((r1) n0.c(r1.class))).f340649d = this;
        return magicBrushView;
    }

    @Override // jd.o
    public void T() {
        G(a.class, this);
    }

    @Override // jd.o, com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) throws JSONException {
        if (F() != null && ((h7) F()).T1() != null) {
            k6 k6VarT1 = ((h7) F()).T1();
            if (cf.a(k6VarT1)) {
                String str2 = k6VarT1.f70470m;
                x0.a(str2, new ze(str2, k6VarT1));
                if (k6VarT1.a0().k()) {
                    ((h7) F()).r2();
                    vt0.h hVar = vt0.h.f385975a;
                    if (hVar.b(null, k6VarT1.f70470m) && k6VarT1.a0().f28805u1 != null) {
                        String str3 = (String) hVar.a(k6VarT1.a0().f28805u1.f72776e, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                        h7 h7Var = (h7) F();
                        if (h7Var.H != null && str3 != null) {
                            h7Var.R1.setMainTitle(str3);
                        }
                        h7Var.R1.f344427f.f302024f.setVisibility(4);
                    }
                }
            } else {
                rd1.b bVar = ((h7) F()).H;
                if (bVar != null) {
                    h0 h0Var = h0.PageConfig;
                    bVar.l(true, h0Var);
                    if (vt0.h.f385975a.b(null, k6VarT1.f70470m)) {
                        bVar.l(false, h0Var);
                    }
                }
            }
            k6VarT1.f79175w2.u((h7) F(), qdVar);
        }
        return true;
    }

    @Override // jd.o, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void l() {
        e eVar;
        if (x0.d(((h7) F()).getAppId()) == w0.CLOSE && (eVar = this.f295526x) != null) {
            q17 q17Var = eVar.f295515a;
            if (q17Var != null && q17Var.f407927d) {
                new j31.d().x(((h7) F()).c1(), j31.c.BeforeBack, 0);
            }
        }
        super.l();
        if (H() != null) {
            r1 r1Var = (r1) n0.c(r1.class);
            Context context = I();
            String appId = H();
            int i16 = ((h7) F()).T1().f70472o.f72851g;
            v0 v0Var = (v0) r1Var;
            v0Var.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(appId, "appId");
            m2.j("MicroMsg.GameLiveAppbrandProcessService", "zbql:onAppbrandEnterBackGround", null);
            if (((u) n0.c(u.class)).fa(appId, i16).booleanValue()) {
                String str = z9.f182649a;
                com.tencent.mm.ipcinvoker.extension.l.a(str, new GameLiveCommonService$IPCLiveControlData(j20.l.f276143h, appId, 0, null, 12, null), j20.q.class, null);
                ((b0) n0.c(b0.class)).fa();
                if (!v0Var.f340653h) {
                    com.tencent.mm.ipcinvoker.extension.l.a(str, new GameLiveCommonService$IPCLiveControlData(j20.l.f276151s, appId, 0, null, 12, null), j20.q.class, null);
                }
                ((u) n0.c(u.class)).sa(j20.j.f276135i);
            }
        }
    }

    @Override // jd.o, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void n() throws ExecutionException, InterruptedException {
        String appId = ((h7) F()).getAppId();
        m2.j("MicroMsg.OnStartReportCanvasDataEvent", "stopListeningOperationEvent, appId:%s", appId);
        i0 i0Var = j31.d.f276510i;
        if (i0Var != null) {
            MMToClientEvent.B(appId, i0Var);
            j31.d.f276510i = null;
        }
        ((v0) ((r1) n0.c(r1.class))).f340649d = null;
        if (H() != null) {
            r1 r1Var = (r1) n0.c(r1.class);
            I();
            String appId2 = H();
            int i16 = ((h7) F()).T1().f70472o.f72851g;
            v0 v0Var = (v0) r1Var;
            v0Var.getClass();
            kotlin.jvm.internal.o.g(appId2, "appId");
            if (((u) n0.c(u.class)).fa(appId2, i16).booleanValue()) {
                ((u) n0.c(u.class)).sa(j20.j.f276136m);
                v0Var.ya();
            }
        }
        super.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [com.tencent.mm.ipcinvoker.r] */
    /* JADX WARN: Type inference failed for: r15v8 */
    @Override // jd.o, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void o() throws Throwable {
        String str;
        u uVar;
        Class cls;
        GameLiveAppbrandEventService$LiveStartInfoPayload gameLiveAppbrandEventService$LiveStartInfoPayload;
        boolean z16;
        String str2;
        ?? r152;
        String str3;
        Class cls2;
        int i16;
        super.o();
        if (H() != null) {
            r1 r1Var = (r1) n0.c(r1.class);
            ge.n runtime = J();
            Context context = I();
            String appId = H();
            int i17 = ((h7) F()).T1().f70472o.f72851g;
            v0 v0Var = (v0) r1Var;
            v0Var.getClass();
            kotlin.jvm.internal.o.g(runtime, "runtime");
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(appId, "appId");
            m2.j("MicroMsg.GameLiveAppbrandProcessService", "zbql:onAppbrandEnterForeground", null);
            u uVar2 = (u) n0.c(u.class);
            k6 k6Var = (k6) runtime;
            if (!uVar2.fa(appId, i17).booleanValue()) {
                h7 h7VarG2 = k6Var.g2();
                jd.g gVar = h7VarG2 != null ? (jd.g) h7VarG2.P0(jd.g.class) : null;
                if (gVar != null) {
                    ((t0) t0.f344539d).B(new v((jd.o) gVar));
                }
                sw2.p pVar = v0Var.f340650e;
                if (pVar != null) {
                    pVar.f359419a = null;
                }
                v0Var.f340650e = null;
                m2.j("MicroMsg.GameLiveAppbrandProcessService", "zbql:onAppbrandEnterForeground not gameLiving,return", null);
                return;
            }
            v0Var.f340650e = new sw2.p(k6Var);
            int i18 = qw2.w.f340659b[uVar2.da().ordinal()];
            if (i18 != 1) {
                if (i18 == 2 || i18 == 3) {
                    m2.j("MicroMsg.GameLiveAppbrandProcessService", "state %s", uVar2.da().h());
                    str3 = appId;
                    cls2 = j20.q.class;
                    com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276150r, appId, 0, null, 12, null), cls2, null);
                    ((b0) n0.c(b0.class)).ga();
                    h7 h7VarG22 = k6Var.g2();
                    jd.g gVar2 = h7VarG22 != null ? (jd.g) h7VarG22.P0(jd.g.class) : null;
                    if (gVar2 != null) {
                        ((t0) t0.f344539d).B(new v((jd.o) gVar2));
                    }
                    ((u) n0.c(u.class)).getClass();
                    r4 r4Var = u.f276170g;
                    if (r4Var.getBoolean("isPushing", false)) {
                        m2.j("MicroMsg.GameLiveAppbrandProcessService", "startPush: isPushing return", null);
                        i16 = 2;
                    } else {
                        m2.j("MicroMsg.GameLiveAppbrandProcessService", "startPush", null);
                        ((u) n0.c(u.class)).getClass();
                        r4Var.putBoolean("isPushing", true);
                        b0 b0Var = (b0) n0.c(b0.class);
                        b0Var.ma();
                        b0Var.f350311x = rj.k.g(String.format(Locale.US, "%s%d", "MicroMsgGameLiveAudio", Integer.valueOf(k6Var.a0().f28811x0)).getBytes());
                        i16 = 2;
                        b0Var.f350294d = ((t0) t0.f344539d).n(String.format("gamelive_audio_mix_%s", b0Var.f350311x), 2, 2, new LinkedBlockingQueue());
                        b31.o oVar = (b31.o) ((c0) k6Var.f70473p).H0(b31.o.class);
                        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "start appbrand audio %s %s", oVar, b0Var.f350311x);
                        b0Var.f350310w = new WeakReference(oVar);
                        b0Var.f350306s = false;
                        b0Var.f350294d.execute(new rw2.v(b0Var));
                        b0Var.f350294d.execute(new rw2.w(b0Var));
                        if (((Boolean) ((oh5.n) ((u) n0.c(u.class)).f276171d).getValue()).booleanValue()) {
                            try {
                                b0Var.f350302o = w6.L("/sdcard/pcm/mix.pcm", false);
                            } catch (FileNotFoundException unused) {
                            }
                        }
                        b0Var.f350300m.b(44100, (short) 2);
                        b0Var.f350305r = b0Var.f350303p.getStreamVolume(3);
                        a3.f181960a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, b0Var.f350308u);
                        if (!b0Var.da()) {
                            ((HeadsetReceiver) b0Var.f350312y).b(a3.f181960a, b0Var);
                        }
                        ((tw2.s) n0.c(tw2.s.class)).getClass();
                        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276141f, null, 0, null, 14, null), cls2, new r0(v0Var));
                    }
                    if (uVar2.da() == j20.j.f276136m) {
                        String str4 = ((vg0.c) j1.p().a()).f381488a;
                        kotlin.jvm.internal.o.f(str4, "getProcessName(...)");
                        m2.j("MicroMsg.PluginGameLive", "zbql:setAppBrandPackageName,".concat(str4), null);
                        u.f276170g.putString("appbrandPackageName", str4);
                        com.tencent.mm.plugin.appbrand.menu.t[] tVarArr = com.tencent.mm.plugin.appbrand.menu.t.f81028d;
                        com.tencent.mm.plugin.appbrand.menu.s[] sVarArr = com.tencent.mm.plugin.appbrand.menu.s.f81025d;
                        v0Var.ga(i16, 0, null);
                        v0Var.ga(1, 0, null);
                    }
                    uVar2.sa(j20.j.f276134h);
                } else {
                    m2.e("MicroMsg.GameLiveAppbrandProcessService", "gameLiving onAppbrandEnterForeground,but state is wrong,state:%s", uVar2.da().h());
                    str3 = appId;
                    cls2 = j20.q.class;
                }
                cls = cls2;
                str = str3;
                z16 = false;
                r152 = 0;
            } else {
                m2.j("MicroMsg.GameLiveAppbrandProcessService", "state %s", uVar2.da().h());
                String str5 = ((vg0.c) j1.p().a()).f381488a;
                kotlin.jvm.internal.o.f(str5, "getProcessName(...)");
                m2.j("MicroMsg.PluginGameLive", "zbql:setAppBrandPackageName,".concat(str5), null);
                r4 r4Var2 = u.f276170g;
                r4Var2.putString("appbrandPackageName", str5);
                j20.r rVar = j20.s.f276163e;
                int i19 = r4Var2.getInt("gameLivePrepareScene", 0);
                rVar.getClass();
                int i26 = qw2.w.f340658a[(i19 != 1 ? i19 != 2 ? j20.s.f276164f : j20.s.f276166h : j20.s.f276165g).ordinal()];
                if (i26 != 1) {
                    if (i26 != 2) {
                        m2.e("MicroMsg.GameLiveAppbrandProcessService", "preparing, the scene is wrong", null);
                        str2 = appId;
                    } else {
                        u0 u0Var = t0.f344539d;
                        str2 = appId;
                        qw2.h0 h0Var = new qw2.h0(k6Var, context, str2, i17);
                        t0 t0Var = (t0) u0Var;
                        t0Var.getClass();
                        t0Var.z(h0Var, 300L, false);
                    }
                    str = str2;
                    uVar = uVar2;
                    cls = j20.q.class;
                    gameLiveAppbrandEventService$LiveStartInfoPayload = null;
                } else {
                    m2.j("MicroMsg.GameLiveAppbrandProcessService", "from gamestart", null);
                    qw2.v[] vVarArr = qw2.v.f340648d;
                    str = appId;
                    uVar = uVar2;
                    cls = j20.q.class;
                    gameLiveAppbrandEventService$LiveStartInfoPayload = null;
                    GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(appId, i17, 1, 0, null, null, 0, 0L, 248, null);
                    e0 e0Var = e0.f340589a;
                    Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
                    AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest, e0Var, null);
                }
                com.tencent.mm.plugin.appbrand.menu.t[] tVarArr2 = com.tencent.mm.plugin.appbrand.menu.t.f81028d;
                com.tencent.mm.plugin.appbrand.menu.s[] sVarArr2 = com.tencent.mm.plugin.appbrand.menu.s.f81025d;
                z16 = false;
                v0Var.ga(2, 0, gameLiveAppbrandEventService$LiveStartInfoPayload);
                uVar.sa(j20.j.f276134h);
                r152 = gameLiveAppbrandEventService$LiveStartInfoPayload;
            }
            v0Var.f340651f = z16;
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276144i, str, 0, null, 12, null), cls, r152);
            v0Var.f340653h = z16;
        }
    }

    @Override // jd.o, com.tencent.mm.plugin.appbrand.page.w6
    public void q(rd1.b bVar) {
        if (!cf.a(((h7) F()).T1())) {
            super.q(bVar);
            return;
        }
        bVar.setFullscreenMode(false);
        bVar.setBackgroundAlpha(0.0d);
        bVar.setForegroundColor(-1);
        bVar.setMainTitle(J().a0().f72849e);
    }

    @Override // jd.o, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void x() {
        super.x();
        if (cf.a(((h7) F()).T1())) {
            ((db1.j) s(db1.j.class)).d();
        }
        if (F() == null || !k21.t.b(((h7) F()).T1())) {
            return;
        }
        G(db1.j.class, new k21.m((p5) F()));
    }
}
