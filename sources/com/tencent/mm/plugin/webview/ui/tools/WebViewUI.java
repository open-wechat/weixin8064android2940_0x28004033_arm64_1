package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ServiceClickEvent;
import com.tencent.mm.autogen.mmdata.rpt.WebviewFullSnapshotActionReportStruct;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.plugin.appbrand.jsapi.h5_interact.SendDataToH5FromMiniProgramEvent;
import com.tencent.mm.plugin.ball.view.ContentFloatBallEduView;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.webview.ui.tools.media.MPVideoPlayFullScreenView;
import com.tencent.mm.plugin.webview.ui.tools.widget.MovingImageButton;
import com.tencent.mm.plugin.webview.ui.tools.widget.WebViewSearchContentInputFooter;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewRedesignInputFooter;
import com.tencent.mm.pluginsdk.model.app.IPCInstallApp;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.repairer.config.biztimeline.RepairerConfigBizOrientation;
import com.tencent.mm.repairer.config.screenshot.RepairerConfigScreenShotShareService;
import com.tencent.mm.repairer.config.webview.RepairerConfigThirdPartyDisclaimer;
import com.tencent.mm.repairer.config.webview.RepairerConfigWebViewNewFloatBall;
import com.tencent.mm.repairer.config.webview.RepairerConfigWebviewSaveScreenshotSide;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.udr.api.CheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.ui.base.MMFalseProgressBar;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wechat.aff.misc.WebViewProto;
import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;

@p55.d(0)
/* loaded from: classes6.dex */
public class WebViewUI extends MMSecDataActivity implements com.tencent.mm.plugin.webview.core.v0, uj4.a, View.OnCreateContextMenuListener, y45.g2, com.tencent.mm.sdk.platformtools.i7, tk4.a, tk4.c, tk4.b, ue.n, xj4.a {

    /* renamed from: k3 */
    public static WebSettings.RenderPriority f173739k3 = WebSettings.RenderPriority.NORMAL;

    /* renamed from: l3 */
    public static final boolean f173740l3;

    /* renamed from: m3 */
    public static int f173741m3;

    /* renamed from: n3 */
    public static Boolean f173742n3;

    /* renamed from: o3 */
    public static final Pattern f173743o3;

    /* renamed from: p3 */
    public static final Pattern f173744p3;
    public MovingImageButton A;
    public boolean A1;
    public final pk4.d0 A2;
    public com.tencent.mm.plugin.webview.stub.v0 B1;
    public final com.tencent.xweb.g1 B2;
    public com.tencent.mm.plugin.webview.core.c3 C1;
    public com.tencent.mm.plugin.webview.stub.z0 C2;
    public boolean D1;
    public final IListener D2;
    public by0.c E;
    public final HashMap E1;
    public View E2;
    public final HashMap F1;
    public com.tencent.mm.sdk.platformtools.q3 F2;
    public WebViewRedesignInputFooter G;
    public final HashMap G1;
    public com.tencent.mm.plugin.webview.ui.tools.widget.y5 G2;
    public View H;
    public final HashMap H1;
    public MPVideoPlayFullScreenView H2;
    public WebViewSearchContentInputFooter I;
    public cc I1;
    public com.tencent.mm.ui.widget.dialog.r3 I2;

    /* renamed from: J */
    public boolean f173745J;
    public com.tencent.mm.ui.widget.dialog.g0 J1;
    public int J2;
    public View K1;
    public wj4.f K2;
    public RelativeLayout L1;
    public View L2;
    public TextView M1;
    public int M2;
    public boolean N1;
    public final by0.b N2;
    public boolean O1;
    public boolean O2;
    public String P;
    public int P1;
    public final l7 P2;
    public String Q1;
    public final com.tencent.mm.plugin.webview.modeltools.r Q2;
    public volatile boolean R1;
    public final com.tencent.mm.plugin.webview.modeltools.h R2;
    public boolean S1;
    public final com.tencent.mm.plugin.webview.ui.tools.media.n0 S2;
    public String T1;
    public boolean T2;
    public int U1;
    public final View.OnLongClickListener U2;
    public AccessibilityManager V;
    public final int V1;
    public boolean V2;
    public AccessibilityManager.AccessibilityStateChangeListener W;
    public boolean W1;
    public View.OnLongClickListener W2;
    public boolean X1;
    public final View.OnLongClickListener X2;
    public boolean Y1;
    public final Runnable Y2;
    public int Z;
    public boolean Z1;
    public String Z2;

    /* renamed from: a2 */
    public int f173746a2;

    /* renamed from: a3 */
    public volatile String f173747a3;

    /* renamed from: b2 */
    public int f173748b2;

    /* renamed from: b3 */
    public WebChromeClient.CustomViewCallback f173749b3;

    /* renamed from: c2 */
    public volatile boolean f173750c2;

    /* renamed from: c3 */
    public boolean f173751c3;

    /* renamed from: d2 */
    public com.tencent.mm.plugin.webview.model.w5 f173752d2;

    /* renamed from: d3 */
    public int f173753d3;

    /* renamed from: e2 */
    public com.tencent.mm.plugin.webview.model.m f173755e2;

    /* renamed from: e3 */
    public final pc f173756e3;

    /* renamed from: f2 */
    public rk4.g f173758f2;

    /* renamed from: f3 */
    public final com.tencent.mm.ui.widget.snackbar.g f173759f3;

    /* renamed from: g */
    public MMWebView f173760g;

    /* renamed from: g2 */
    public z4 f173761g2;

    /* renamed from: g3 */
    public int f173762g3;

    /* renamed from: h2 */
    public a6 f173764h2;

    /* renamed from: h3 */
    public y45.e2 f173765h3;

    /* renamed from: i2 */
    public o4 f173767i2;

    /* renamed from: i3 */
    public boolean f173768i3;

    /* renamed from: j2 */
    public id f173769j2;

    /* renamed from: j3 */
    public final com.tencent.mm.plugin.webview.core.z0 f173770j3;

    /* renamed from: k2 */
    public volatile String f173771k2;

    /* renamed from: l1 */
    public WebChromeClient.CustomViewCallback f173772l1;

    /* renamed from: l2 */
    public volatile long f173773l2;

    /* renamed from: m2 */
    public HandOffURL f173775m2;
    private s35.k mStatusBarHeightCallback;

    /* renamed from: n */
    public MMFalseProgressBar f173776n;

    /* renamed from: n2 */
    public ed f173777n2;

    /* renamed from: o */
    public MultiCodeMaskView f173778o;

    /* renamed from: o2 */
    public q3 f173779o2;

    /* renamed from: p */
    public androidx.appcompat.app.b f173780p;

    /* renamed from: p1 */
    public View f173782p1;

    /* renamed from: p2 */
    public com.tencent.mm.plugin.webview.ui.tools.floatball.w f173783p2;

    /* renamed from: q */
    public ProgressBar f173784q;

    /* renamed from: q1 */
    public View f173785q1;

    /* renamed from: q2 */
    public com.tencent.mm.plugin.webview.ui.tools.floatball.n f173786q2;

    /* renamed from: r */
    public com.tencent.mm.ui.widget.dialog.r3 f173787r;

    /* renamed from: r1 */
    public com.tencent.xweb.s0 f173788r1;

    /* renamed from: r2 */
    public pj4.b f173789r2;

    /* renamed from: s */
    public b4 f173790s;

    /* renamed from: s1 */
    public ProgressBar f173791s1;

    /* renamed from: s2 */
    public com.tencent.mm.plugin.webview.modeltools.l1 f173792s2;

    /* renamed from: t */
    public View f173793t;

    /* renamed from: t2 */
    public com.tencent.mm.plugin.webview.modeltools.z0 f173795t2;

    /* renamed from: u */
    public ImageButton f173796u;

    /* renamed from: u2 */
    public final com.tencent.mm.plugin.webview.ui.tools.floatball.v f173798u2;

    /* renamed from: v */
    public ImageButton f173799v;

    /* renamed from: v2 */
    public mk4.d f173801v2;

    /* renamed from: w */
    public View f173802w;

    /* renamed from: w2 */
    public final vk4.l0 f173804w2;

    /* renamed from: x */
    public WebViewKeyboardLinearLayout f173805x;

    /* renamed from: x2 */
    public View f173808x2;

    /* renamed from: y */
    public FrameLayout f173809y;

    /* renamed from: y0 */
    public View f173810y0;

    /* renamed from: y2 */
    public View f173812y2;

    /* renamed from: z */
    public FrameLayout f173813z;

    /* renamed from: z1 */
    public final IListener f173814z1;

    /* renamed from: z2 */
    public volatile boolean f173815z2;

    /* renamed from: e */
    public boolean f173754e = false;

    /* renamed from: f */
    public boolean f173757f = false;

    /* renamed from: h */
    public long f173763h = 0;

    /* renamed from: i */
    public long f173766i = 0;

    /* renamed from: m */
    public boolean f173774m = false;
    public int B = -1;
    public boolean C = false;
    public boolean D = false;
    public final xj4.o F = new xj4.o();
    public String K = null;
    public boolean L = true;
    public boolean M = false;
    public boolean N = false;
    public String Q = "";
    public int R = -1;
    public int S = 0;
    public boolean T = true;
    public boolean U = true;
    public boolean X = false;
    public boolean Y = false;

    /* renamed from: p0 */
    public byte[] f173781p0 = new byte[0];

    /* renamed from: x0 */
    public gj4.m f173806x0 = null;

    /* renamed from: t1 */
    public com.tencent.mm.plugin.webview.permission.v f173794t1 = null;

    /* renamed from: u1 */
    public boolean f173797u1 = false;

    /* renamed from: v1 */
    public boolean f173800v1 = false;

    /* renamed from: w1 */
    public k3 f173803w1 = null;

    /* renamed from: x1 */
    public tk4.f f173807x1 = new tk4.f(this);

    /* renamed from: y1 */
    public boolean f173811y1 = false;

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.WebViewUI$1 */
    public class AnonymousClass1 extends IListener<SendDataToH5FromMiniProgramEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -323543271;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SendDataToH5FromMiniProgramEvent sendDataToH5FromMiniProgramEvent = (SendDataToH5FromMiniProgramEvent) iEvent;
            WebViewUI webViewUI = WebViewUI.this;
            if (webViewUI.h7() != sendDataToH5FromMiniProgramEvent.f76493i || webViewUI.f173806x0 == null) {
                return false;
            }
            HashMap map = new HashMap(2);
            map.put("miniprogramAppID", sendDataToH5FromMiniProgramEvent.f76491g);
            map.put("data", sendDataToH5FromMiniProgramEvent.f76492h);
            webViewUI.f173806x0.n("onMiniProgramData", map);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.WebViewUI$3 */
    public class AnonymousClass3 extends IListener<ServiceClickEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1156034135;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WebViewUI webViewUI = WebViewUI.this;
            if (webViewUI.B1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "Cli Event, invoker is null", null);
            } else if (webViewUI.f173771k2 == null || WebViewUI.this.f173771k2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "Cli Event, tid is null", null);
            } else {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "Cli Event, tid = %s, stime = %d, etime = %d", WebViewUI.this.f173771k2, Long.valueOf(WebViewUI.this.f173773l2), Long.valueOf(jCurrentTimeMillis));
                    Bundle bundle = new Bundle();
                    bundle.putString("service_click_tid", new String(WebViewUI.this.f173771k2));
                    bundle.putLong("service_click_stime", WebViewUI.this.f173773l2);
                    bundle.putLong("service_click_etime", jCurrentTimeMillis);
                    WebViewUI.this.B1.V3(2836, bundle);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "Cli Event Exception, msg = %s", e16.getMessage());
                }
                WebViewUI.this.f173771k2 = null;
            }
            return false;
        }
    }

    static {
        f173740l3 = qy1.d.g().c(new RepairerConfigScreenShotShareService()) == 1;
        f173741m3 = 0;
        f173742n3 = null;
        f173743o3 = Pattern.compile("\"\\s*rgba\\(\\s*[0-9]+\\s*,\\s*[0-9]+\\s*,\\s*[0-9]+\\s*,\\s*[0-9]+\\s*\\)\\s*\"");
        f173744p3 = Pattern.compile("\"\\s*rgb\\(\\s*[0-9]+\\s*,\\s*[0-9]+\\s*,\\s*[0-9]+\\s*\\)\\s*\"");
    }

    public WebViewUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f173814z1 = new IListener<SendDataToH5FromMiniProgramEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -323543271;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendDataToH5FromMiniProgramEvent sendDataToH5FromMiniProgramEvent = (SendDataToH5FromMiniProgramEvent) iEvent;
                WebViewUI webViewUI = WebViewUI.this;
                if (webViewUI.h7() != sendDataToH5FromMiniProgramEvent.f76493i || webViewUI.f173806x0 == null) {
                    return false;
                }
                HashMap map = new HashMap(2);
                map.put("miniprogramAppID", sendDataToH5FromMiniProgramEvent.f76491g);
                map.put("data", sendDataToH5FromMiniProgramEvent.f76492h);
                webViewUI.f173806x0.n("onMiniProgramData", map);
                return false;
            }
        };
        this.A1 = false;
        this.B1 = null;
        this.C1 = null;
        this.D1 = false;
        this.E1 = new HashMap();
        this.F1 = new HashMap();
        this.G1 = new HashMap();
        this.H1 = new HashMap();
        this.J1 = null;
        this.K1 = null;
        this.L1 = null;
        this.M1 = null;
        this.N1 = false;
        this.O1 = false;
        this.P1 = 0;
        this.Q1 = null;
        this.R1 = false;
        this.S1 = false;
        this.U1 = 0;
        this.V1 = (int) (System.currentTimeMillis() / 1000);
        this.W1 = false;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.f173750c2 = false;
        this.f173752d2 = new com.tencent.mm.plugin.webview.model.w5();
        this.f173767i2 = null;
        this.f173798u2 = new com.tencent.mm.plugin.webview.ui.tools.floatball.v();
        this.f173804w2 = new vk4.l0();
        this.f173815z2 = false;
        this.A2 = new pk4.d0();
        this.B2 = new ua(this);
        this.D2 = new IListener<ServiceClickEvent>(b0Var2) { // from class: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1156034135;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewUI webViewUI = WebViewUI.this;
                if (webViewUI.B1 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "Cli Event, invoker is null", null);
                } else if (webViewUI.f173771k2 == null || WebViewUI.this.f173771k2.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "Cli Event, tid is null", null);
                } else {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "Cli Event, tid = %s, stime = %d, etime = %d", WebViewUI.this.f173771k2, Long.valueOf(WebViewUI.this.f173773l2), Long.valueOf(jCurrentTimeMillis));
                        Bundle bundle = new Bundle();
                        bundle.putString("service_click_tid", new String(WebViewUI.this.f173771k2));
                        bundle.putLong("service_click_stime", WebViewUI.this.f173773l2);
                        bundle.putLong("service_click_etime", jCurrentTimeMillis);
                        WebViewUI.this.B1.V3(2836, bundle);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "Cli Event Exception, msg = %s", e16.getMessage());
                    }
                    WebViewUI.this.f173771k2 = null;
                }
                return false;
            }
        };
        this.J2 = 0;
        this.K2 = new z9(this);
        this.M2 = 0;
        this.N2 = new da(this);
        this.O2 = false;
        this.P2 = new l7();
        this.Q2 = new com.tencent.mm.plugin.webview.modeltools.r();
        this.R2 = new com.tencent.mm.plugin.webview.modeltools.h();
        this.S2 = new com.tencent.mm.plugin.webview.ui.tools.media.n0();
        this.U2 = new ya(this);
        this.V2 = false;
        this.X2 = new cb(this);
        this.Y2 = new ib(this);
        this.Z2 = "";
        this.f173747a3 = "";
        this.f173751c3 = true;
        this.f173753d3 = 0;
        this.f173756e3 = new pc(this);
        this.f173759f3 = new ub(this);
        this.f173762g3 = -1;
        this.f173765h3 = null;
        this.f173768i3 = false;
        this.f173770j3 = new wb(this);
    }

    public static void N6(WebViewUI webViewUI, int i16) {
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = webViewUI.I;
        if (webViewSearchContentInputFooter == null || !webViewUI.O1) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) webViewSearchContentInputFooter.getLayoutParams();
        if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i16) {
            marginLayoutParams.bottomMargin = i16;
            webViewUI.I.setLayoutParams(marginLayoutParams);
        }
        if (webViewUI.I.getVisibility() == 0) {
            i16 += webViewUI.I.getHeight();
        }
        MMWebView mMWebView = webViewUI.f173760g;
        if (mMWebView == null) {
            return;
        }
        mMWebView.setPadding(mMWebView.getPaddingLeft(), webViewUI.f173760g.getPaddingTop(), webViewUI.f173760g.getPaddingRight(), i16);
        webViewUI.f173760g.post(new ga(webViewUI));
    }

    public static void O6(WebViewUI webViewUI, WebView webView, String str) throws InterruptedException {
        webViewUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onWeixinReady when page commit", null);
        webViewUI.Z2 = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onWeixinReady, inject url=%s", str);
        com.tencent.mm.plugin.webview.permission.v vVar = webViewUI.f173794t1;
        if (vVar != null) {
            webViewUI.Q8(vVar.c());
        }
        webViewUI.w8(webViewUI.f8());
        webViewUI.M7(webViewUI.E1.containsKey(str) ? ((Boolean) webViewUI.E1.get(str)).booleanValue() : webViewUI.F8());
        Boolean bool = (Boolean) webViewUI.H1.get(str);
        if (bool == null || !bool.booleanValue()) {
            webViewUI.showOptionMenu(0, true);
        } else {
            webViewUI.showOptionMenu(0, false);
        }
        if (webViewUI.U && com.tencent.mm.sdk.platformtools.x8.K0(webViewUI.f173747a3)) {
            webViewUI.f173747a3 = webViewUI.C1.f171928y;
        }
    }

    public static void P6(View view, int i16) {
        if (view == null) {
            return;
        }
        view.setSystemUiVisibility(i16 | view.getSystemUiVisibility());
    }

    private void S8() {
        if (this.B1 != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("screen_orientation", this.B);
                this.B1.f1(83, bundle);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "ac_set_screen_orientation : " + e16.getMessage(), null);
            }
        }
    }

    public boolean A7() {
        return false;
    }

    public void A8(Bundle bundle) {
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(t7())) {
            bundle.putInt("_DATA_CENTER_ITEM_SHOW_TYPE", this.R);
        }
    }

    @Override // y45.g2
    public void B3(int i16, int i17, int i18, int i19) {
        ed edVar = this.f173777n2;
        if (edVar != null && !edVar.f174066a && edVar.f174070e != null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(edVar.f174073h)) {
                String strL7 = edVar.f174070e.l7();
                if (strL7 == null) {
                    strL7 = "";
                }
                edVar.f174073h = strL7;
            }
            edVar.f174072g.f171716i.setValue(Integer.valueOf(i17));
            edVar.m();
        }
        b4 b4Var = this.f173790s;
        if (b4Var == null || !b4Var.f173894g) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (b4Var.f173891d == 0) {
            b4Var.f173891d = jCurrentTimeMillis;
            b4Var.f173892e = i17;
        }
        if (Math.abs(jCurrentTimeMillis - b4Var.f173891d) <= 200 || Math.abs(i17 - b4Var.f173892e) <= b4Var.f173893f) {
            return;
        }
        int i26 = i17 - b4Var.f173892e;
        View view = b4Var.f173888a;
        if (i26 > 0 && view.getVisibility() == 0) {
            b4Var.b();
        } else if (i17 - b4Var.f173892e < 0 && view.getVisibility() != 0) {
            b4Var.c();
        }
        b4Var.f173891d = jCurrentTimeMillis;
        b4Var.f173892e = i17;
    }

    public com.tencent.mm.plugin.webview.ui.tools.widget.y5 B7() {
        if (this.G2 == null) {
            com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5Var = new com.tencent.mm.plugin.webview.ui.tools.widget.y5(this, false, new com.tencent.mm.ui.pb(getContext(), R.style.f2), null);
            this.G2 = y5Var;
            y5Var.setVisibility(8);
            ViewParent viewParent = (ViewParent) getWindow().getDecorView();
            if (viewParent instanceof ViewGroup) {
                ((ViewGroup) viewParent).addView(this.G2, new FrameLayout.LayoutParams(-1, -1));
                com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5Var2 = this.G2;
                y5Var2.getClass();
                y5Var2.f177447w.setOnkbdStateListener(new com.tencent.mm.plugin.webview.ui.tools.widget.v5(y5Var2));
                int intExtra = getIntent().getIntExtra(com.tencent.mm.ui.x2.f199141j, -1);
                int intExtra2 = getIntent().getIntExtra("KOpenArticleSceneFromScene", -1);
                int intExtra3 = getIntent().getIntExtra(com.tencent.mm.ui.x2.f199138g, -1);
                com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5Var3 = this.G2;
                String strT7 = t7();
                String string = getTitle().toString();
                y5Var3.Q = intExtra2;
                y5Var3.R = intExtra3;
                y5Var3.S = intExtra;
                y5Var3.T = 0;
                y5Var3.N = strT7;
                y5Var3.P = string;
            }
        }
        return this.G2;
    }

    public void B8(int i16) {
        s35.a.a(getContentView(), i16, !gk.g(i16));
    }

    @Override // tk4.a
    public void C0(View view, int i16) {
        tk4.f fVar = this.f173807x1;
        if (view == null) {
            view = this.f173760g;
        }
        fVar.C0(view, i16);
    }

    public void C7() {
        if (this.f173760g == null) {
            return;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(l7());
        if (!this.N1 || zK0) {
            if (this.f173760g.canGoBack()) {
                a8();
            } else {
                m7.f175628i.a();
                finish();
            }
        }
    }

    public void C8(int i16, boolean z16) {
        qt4.d.f();
        B8(i16);
        Window window = getWindow();
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        window.getDecorView().setSystemUiVisibility(z16 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    public void D7(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "handleEmojiStoreAction", null);
    }

    public final void D8(boolean z16, boolean z17) {
        enableOptionMenu(z16);
        setProgressBarIndeterminateVisibility(false);
        if (!z17) {
            if (this.R1 || this.S1) {
                return;
            }
            this.C1.w0();
            return;
        }
        a6 a6Var = this.f173764h2;
        if (a6Var.G) {
            a6Var.F = false;
            a6Var.c().V2 = false;
            a6Var.G = false;
            if (a6Var.A()) {
                a6Var.f0();
            }
        }
    }

    @Override // tk4.c
    public void E1(ze.e eVar) {
        this.f173807x1.E1(eVar);
    }

    public void E7(int i16, Bundle bundle) {
    }

    public boolean E8() {
        return false;
    }

    public void F7(Bundle bundle) {
        int color;
        int i16;
        boolean z16 = false;
        if (bundle.getBoolean("set_navigation_bar_color_reset", false)) {
            ed edVar = this.f173777n2;
            color = edVar == null ? getResources().getColor(R.color.aae) : edVar.d();
            i16 = 255;
        } else {
            int i17 = bundle.getInt("set_navigation_bar_color_color");
            int i18 = bundle.getInt("set_navigation_bar_color_alpha");
            z16 = bundle.getBoolean("set_navigation_bar_color_titleAlphaAdjustment");
            color = i17;
            i16 = i18;
        }
        setActionbarColor((color & 16777215) | (i16 << 24));
        if (z16) {
            setTitleAlpha(i16 / 255.0f);
        }
        getController().N0();
    }

    public final boolean F8() {
        boolean booleanExtra = getIntent().getBooleanExtra("forceHideShare", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("showShare", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "forceHideShare:%b: showShareBtn:%b", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2));
        return !booleanExtra && booleanExtra2;
    }

    public void G7() {
        ProgressBar progressBar = this.f173784q;
        if (progressBar == null || progressBar.getVisibility() != 0) {
            return;
        }
        this.f173784q.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G8() {
        /*
            r4 = this;
            com.tencent.mm.plugin.webview.ui.tools.cc r0 = r4.I1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.f174000a
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r3 == 0) goto L10
            r0 = r2
            goto L17
        L10:
            java.lang.String r3 = "true"
            boolean r0 = r0.equals(r3)
        L17:
            if (r0 == 0) goto L1b
            r0 = r1
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 != 0) goto L1f
            return r2
        L1f:
            com.tencent.mm.ui.widget.dialog.f0 r0 = new com.tencent.mm.ui.widget.dialog.f0
            r0.<init>(r4)
            com.tencent.mm.ui.widget.dialog.a r2 = r0.f198396b
            r2.A = r1
            r2 = 2131774171(0x7f104adb, float:1.917975E38)
            r0.g(r2)
            r2 = 2131774169(0x7f104ad9, float:1.9179746E38)
            r0.e(r2)
            r2 = 2131774170(0x7f104ada, float:1.9179748E38)
            r0.f(r2)
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$b r2 = new com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$b
            r2.<init>()
            com.tencent.mm.ui.widget.dialog.a r3 = r0.f198396b
            r3.E = r2
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$c r2 = new com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$c
            r2.<init>()
            r3.F = r2
            com.tencent.mm.ui.widget.dialog.g0 r0 = r0.a()
            r4.J1 = r0
            r0.show()
            java.lang.String r0 = r4.t7()
            r2 = 25
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            com.tencent.mm.plugin.webview.model.s5.a(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.G8():boolean");
    }

    public void H7() {
        View view;
        if (this.f173809y == null || (view = this.f173785q1) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "hideScreenshotCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "hideScreenshotCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f173785q1.setBackground(null);
        this.f173809y.removeView(this.f173785q1);
        this.f173785q1 = null;
    }

    public void H8(String str) {
        this.f173806x0.i(Scopes.PROFILE, true);
        gj4.m mVar = this.f173806x0;
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGoProfile fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = mVar.f247428f;
        if (q3Var != null) {
            q3Var.post(new gj4.l0(mVar, str));
        }
    }

    public void I7() {
        if (this.G == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard hide hideWebPlusKeyBoard", null);
        this.G.b();
    }

    public void I8() {
        if (vk4.i.p(l7()) || (this.f173784q != null && U7())) {
            this.f173784q.setVisibility(0);
            this.R1 = true;
        }
    }

    public final Boolean J7() {
        if (this.D) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "hold on swipe back", null);
            this.D = false;
            gj4.m mVar = this.f173806x0;
            if (mVar != null) {
                if (mVar.f247431i) {
                    HashMap map = new HashMap();
                    map.put("userHasGoBack", Boolean.TRUE);
                    com.tencent.mm.sdk.platformtools.x3.h(new gj4.n0(mVar, gj4.x2.c("onUserGoBack", map, mVar.f247439q, mVar.f247440r)));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
                }
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public void J8() {
        this.f173764h2.f0();
    }

    public void K7() {
        int intExtra = getIntent().getIntExtra("webview_bg_color_rsID", -1);
        if (vk4.i.p(l7())) {
            intExtra = R.color.aae;
        }
        l7 l7Var = this.P2;
        if (intExtra != -1 && getContentView() != null) {
            setBackGroundColorResource(intExtra);
            getContentView().setBackgroundResource(intExtra);
            this.f173760g.setBackgroundColor(0);
            this.f173805x.setBackgroundResource(android.R.color.transparent);
            this.f173809y.setBackgroundResource(android.R.color.transparent);
            View view = l7Var.f175593m;
            if (view != null) {
                view.setBackgroundColor(0);
            }
        } else if (getIntent().getBooleanExtra(com.tencent.mm.ui.x2.f199149r, false)) {
            this.f173760g.setBackgroundColor(getResources().getColor(R.color.an));
        } else {
            this.f173760g.setBackgroundColor(getResources().getColor(R.color.aaw));
        }
        if (U7()) {
            l7Var.getClass();
            String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
            ga5.a.f236988a.a();
            l7Var.f175597q = true;
            l7Var.b();
        }
    }

    public int K8() {
        WebViewRedesignInputFooter webViewRedesignInputFooter = this.G;
        if (webViewRedesignInputFooter == null) {
            return 0;
        }
        webViewRedesignInputFooter.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewInputFooter", "showSmileyOnly", null);
        webViewRedesignInputFooter.setVisibility(0);
        View view = webViewRedesignInputFooter.f177144q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "showSmileyOnly", "()I", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "showSmileyOnly", "()I", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        webViewRedesignInputFooter.f177150w = true;
        webViewRedesignInputFooter.f177137g = 1;
        return webViewRedesignInputFooter.j();
    }

    public void L7() {
        if (getIntent() != null && getIntent().hasExtra("show_full_screen")) {
            s8(getIntent().getBooleanExtra("show_full_screen", false), true);
        }
    }

    public void L8(Bundle bundle) {
        AppCompatActivity context = getContext();
        com.tencent.mm.ui.widget.dialog.r3 r3VarA = this.I2;
        kotlin.jvm.internal.o.g(context, "context");
        String string = bundle != null ? bundle.getString("status") : null;
        if (string == null) {
            r3VarA = null;
        } else {
            int iHashCode = string.hashCode();
            if (iHashCode != -1867169789) {
                vk4.h hVar = vk4.h.f384002a;
                if (iHashCode != 336650556) {
                    if (iHashCode == 1940070258 && string.equals("dismissloading")) {
                        if (r3VarA != null && r3VarA.isShowing()) {
                            r3VarA.dismiss();
                        }
                    }
                } else if (string.equals("loading")) {
                    String string2 = context.getString(R.string.zq);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    r3VarA = hVar.a(string2, context, r3VarA);
                }
            } else if (string.equals(oa.b.SUCCESS)) {
                tw4.u7.h(context, bundle != null ? bundle.getString("wording") : null);
            }
            r3VarA = null;
        }
        this.I2 = r3VarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M7(boolean r18) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.M7(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M8(java.lang.String r36, java.lang.String r37, int r38, int r39, java.util.Map r40) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.M8(java.lang.String, java.lang.String, int, int, java.util.Map):void");
    }

    public final void N7() {
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        boolean z16 = xVarDa != null && xVarDa.U();
        if (qy1.d.g().c(new RepairerConfigWebViewNewFloatBall()) == 0 || !z16) {
            return;
        }
        if (!((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(t7()) && this.f173786q2 == null) {
            this.f173786q2 = new com.tencent.mm.plugin.webview.ui.tools.floatball.n(((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa() ? new yj4.a0(this) : new wh1.t(this), this.f173760g);
            String stringExtra = getIntent().getStringExtra("float_ball_key");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                this.f173786q2.x(56, com.tencent.mm.sdk.platformtools.z2.a(String.format("web-%s", ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).l(t7()))));
            } else {
                this.f173786q2.x(56, stringExtra);
            }
            this.f173786q2.b2(t7());
            this.f173786q2.e2("rawUrl", t7());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N8(java.lang.String r6) {
        /*
            r5 = this;
            com.tencent.mm.plugin.webview.ui.tools.floatball.w r0 = r5.f173783p2
            if (r0 == 0) goto L1b
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 != 0) goto L1b
            com.tencent.mm.plugin.webview.ui.tools.floatball.w r0 = r5.f173783p2
            java.lang.String r1 = r5.t7()
            boolean r0 = r0.y2(r1)
            if (r0 != 0) goto L1b
            com.tencent.mm.plugin.webview.ui.tools.floatball.w r0 = r5.f173783p2
            r0.b2(r6)
        L1b:
            com.tencent.mm.plugin.webview.ui.tools.floatball.n r0 = r5.f173786q2
            if (r0 == 0) goto L3e
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 != 0) goto L3e
            java.lang.Class<sj1.u> r0 = sj1.u.class
            wg0.a r0 = rg0.j1.s(r0)
            sj1.u r0 = (sj1.u) r0
            java.lang.String r1 = r5.t7()
            rj1.f0 r0 = (rj1.f0) r0
            boolean r0 = r0.o(r1)
            if (r0 != 0) goto L3e
            com.tencent.mm.plugin.webview.ui.tools.floatball.n r0 = r5.f173786q2
            r0.b2(r6)
        L3e:
            mk4.d r0 = r5.f173801v2
            if (r0 == 0) goto L9c
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r0 != 0) goto L9c
            mk4.d r0 = r5.f173801v2
            java.lang.String r1 = r5.t7()
            r0.getClass()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r0 != 0) goto L94
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "https://"
            r0.<init>(r2)
            r2 = 2131769704(0x7f103968, float:1.917069E38)
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.w9.a(r2)
            r0.append(r3)
            java.lang.String r3 = "/"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            boolean r0 = r1.startsWith(r0)
            if (r0 != 0) goto L92
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "http://"
            r0.<init>(r4)
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.w9.a(r2)
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L94
        L92:
            r0 = 1
            goto L95
        L94:
            r0 = 0
        L95:
            if (r0 != 0) goto L9c
            mk4.d r0 = r5.f173801v2
            r0.L(r6)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.N8(java.lang.String):void");
    }

    public final void O7() {
        if (this.f173783p2 != null) {
            return;
        }
        this.f173783p2 = new com.tencent.mm.plugin.webview.ui.tools.floatball.w(((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa() ? new yj4.a0(this) : new wh1.t(this), this);
        String stringExtra = getIntent().getStringExtra("float_ball_key");
        int i16 = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(t7()) ? 50 : 2;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.f173783p2.x(i16, com.tencent.mm.sdk.platformtools.z2.a(String.format("web-%s", ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).l(t7()))));
        } else {
            this.f173783p2.x(i16, stringExtra);
        }
        this.f173783p2.b2(t7());
        this.f173783p2.e2("rawUrl", t7());
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = this.f173783p2;
        wVar.A1().f87674g = t7();
        wVar.G0();
    }

    public final void O8(String str) {
        if (this.f173775m2 == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        if (this.f173783p2 == null && this.f173801v2 == null) {
            return;
        }
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(t7()) || this.f173775m2.getTitle().equals(str)) {
            return;
        }
        this.f173775m2.setTitle(str);
        if (Y7()) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.f173775m2);
        }
    }

    public boolean P7() {
        return !com.tencent.mm.sdk.platformtools.x8.K0(this.Q1) && this.Q1.equals("black");
    }

    public final void P8(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || str.startsWith("data:text/html;charset=utf-8")) {
            return;
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
        String strL0 = c3Var != null ? c3Var.l0() : "";
        String str2 = strL0 != null ? strL0 : "";
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = this.f173783p2;
        if (wVar != null) {
            wVar.e2(HandOffURL.KShareUrl, str2);
        }
        mk4.d dVar = this.f173801v2;
        if (dVar != null) {
            dVar.C.set(2, str2);
        }
        if (!str2.isEmpty()) {
            str = str2;
        }
        if (this.f173775m2 == null || com.tencent.mm.sdk.platformtools.x8.K0(str) || this.f173775m2.getUrl().equals(str)) {
            return;
        }
        this.f173775m2.setUrl(str);
        if (Y7()) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.f173775m2);
        }
    }

    public boolean Q6() {
        com.tencent.mm.plugin.webview.permission.v vVar = this.f173794t1;
        if (vVar == null || vVar.b() == null) {
            return false;
        }
        return (this.f173794t1.b().f181712d & 65536) > 0;
    }

    public boolean Q7() {
        return false;
    }

    public final void Q8(JsapiPermissionWrapper jsapiPermissionWrapper) {
        if (jsapiPermissionWrapper != null) {
            if (jsapiPermissionWrapper.f(34)) {
                setMMSubTitle(R.string.l8e);
                return;
            }
            if (jsapiPermissionWrapper.f(75)) {
                setMMSubTitle(R.string.l8p);
                return;
            }
            rk4.g gVar = this.f173758f2;
            if (gVar == null || !gVar.a()) {
                setMMSubTitle((String) null);
            }
        }
    }

    public void R6() {
        String strL7 = l7();
        cd cdVarK7 = k7();
        boolean zB7 = b7();
        MMWebView mMWebView = this.f173760g;
        String str = mMWebView == null ? "" : mMWebView.f197978w;
        Map map = vk4.o0.f384076a;
        if ((strL7 == null || strL7.length() == 0) || cdVarK7 == null) {
            return;
        }
        if (!(str == null || str.length() == 0) && vk4.i.l(strL7)) {
            if (zB7) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewRestorePageHelper", "is in float window", null);
                return;
            }
            Map map2 = vk4.o0.f384076a;
            if (kotlin.jvm.internal.o.b(((LinkedHashMap) map2).get(str), strL7)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewRestorePageHelper", "url already exists for key: " + str, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewRestorePageHelper", "append start get service", null);
            qr.d1 d1Var = (qr.d1) bv4.n0.c(qr.d1.class);
            if (d1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewRestorePageHelper", "ISecRecoveryDataService is null, skip", null);
                return;
            }
            vk4.o0.a(strL7, str);
            map2.put(str, strL7);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewRestorePageHelper", "append start register, url: " + strL7 + ", key: " + str, null);
            ((so3.y) d1Var).aa(str, 1, new vk4.n0(cdVarK7, strL7));
        }
    }

    public boolean R7() {
        return false;
    }

    public void R8() {
        a6 a6Var = this.f173764h2;
        if (a6Var.A()) {
            a6Var.f0();
        }
    }

    public void S6(Bundle bundle) {
        com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5Var = this.G2;
        if (y5Var != null) {
            y5Var.t();
            y5Var.A.setText("");
        }
    }

    public final boolean S7() {
        return this.C;
    }

    public MMWebView T6() {
        com.tencent.mm.plugin.webview.core.c3 c3VarC;
        MMWebView mMWebView;
        if (!com.tencent.mm.plugin.webview.ui.tools.floatball.h0.d()) {
            return !U8() ? y45.d2.a(this) : y45.d2.b(this);
        }
        String stringExtra = getIntent().getStringExtra("float_ball_key");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) || (c3VarC = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a.c(stringExtra)) == null || (mMWebView = c3VarC.f171880a) == null || mMWebView.f197979x) {
            MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(this);
            return !U8() ? y45.d2.a(mutableContextWrapper) : y45.d2.b(mutableContextWrapper);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "createWebView from cache floatBallKey=%s", stringExtra);
        if (mMWebView.getParent() != null) {
            ((ViewGroup) mMWebView.getParent()).removeView(mMWebView);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1553L, 21L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "createWebView wv has parent", null);
        }
        mMWebView.f(this);
        mMWebView.onShow();
        return mMWebView;
    }

    public boolean T7() {
        return this.C1.D0;
    }

    public final void T8() {
        View view = this.K1;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        if (getResources().getConfiguration().orientation == 1) {
            RelativeLayout relativeLayout = this.L1;
            if (relativeLayout != null) {
                relativeLayout.setPadding(0, getResources().getDimensionPixelSize(R.dimen.df), 0, getResources().getDimensionPixelSize(R.dimen.bu));
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = this.L1;
        if (relativeLayout2 != null) {
            relativeLayout2.setPadding(0, getResources().getDimensionPixelSize(R.dimen.cn), 0, getResources().getDimensionPixelSize(R.dimen.dl));
        }
    }

    @Override // tk4.b
    public void U3(sk4.f fVar) {
        this.f173807x1.U3(fVar);
    }

    public com.tencent.mm.plugin.webview.core.c3 U6() {
        MMWebView mMWebView;
        boolean zD = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.d();
        vk4.l0 l0Var = this.f173804w2;
        if (zD) {
            String stringExtra = getIntent().getStringExtra("float_ball_key");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(1553L, 1L, 1L, false);
                com.tencent.mm.plugin.webview.core.c3 c3VarC = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a.c(stringExtra);
                if (c3VarC != null && (mMWebView = c3VarC.f171880a) != null && !mMWebView.f197979x) {
                    g0Var.idkeyStat(1553L, 2L, 1L, false);
                    this.D1 = true;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "createWebViewController from cache floatBallKey=%s", stringExtra);
                    c3VarC.f171898j = l0Var;
                    return c3VarC;
                }
                g0Var.idkeyStat(1553L, 3L, 1L, false);
            }
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var = new com.tencent.mm.plugin.webview.core.c3(this.f173760g, this.f173752d2, new yb0.g2(new yb0.l2(getIntent()), getIntent().getBooleanExtra("key_trust_url", false), c7(), (R7() || Q7()) ? false : true, getIntent().getBooleanExtra("neverGetA8Key", false), 0, false));
        if (!this.D1) {
            c3Var.F(this.f173756e3);
        }
        c3Var.f171898j = l0Var;
        c3Var.q0();
        return c3Var;
    }

    public boolean U7() {
        q3 q3Var = this.f173779o2;
        if (q3Var == null) {
            return false;
        }
        i3 i3Var = q3Var.f176615b;
        return i3Var.f174776a || i3Var.f174778c;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0060 A[Catch: Exception -> 0x006f, LOOP:0: B:41:0x002e->B:55:0x0060, LOOP_END, TryCatch #0 {Exception -> 0x006f, blocks: (B:40:0x000e, B:42:0x0030, B:44:0x0038, B:47:0x003f, B:49:0x0045, B:59:0x0067, B:55:0x0060), top: B:66:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean U8() {
        /*
            r11 = this;
            java.lang.String r0 = "MicroMsg.WebViewUI"
            java.lang.String r1 = r11.t7()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            java.net.URI r2 = java.net.URI.create(r1)     // Catch: java.lang.Exception -> L6f
            java.lang.String r4 = "useSysWebView, rawUrl:%s, host:"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L6f
            r5[r3] = r1     // Catch: java.lang.Exception -> L6f
            java.lang.String r6 = r2.getHost()     // Catch: java.lang.Exception -> L6f
            r7 = 1
            r5[r7] = r6     // Catch: java.lang.Exception -> L6f
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r5)     // Catch: java.lang.Exception -> L6f
            java.lang.String[] r4 = vk4.p0.f384078a     // Catch: java.lang.Exception -> L6f
            java.lang.String r2 = r2.getHost()     // Catch: java.lang.Exception -> L6f
            java.lang.String[] r4 = vk4.p0.f384078a     // Catch: java.lang.Exception -> L6f
            int r5 = r4.length     // Catch: java.lang.Exception -> L6f
            r6 = r3
        L2e:
            if (r6 >= r5) goto L63
            r8 = r4[r6]     // Catch: java.lang.Exception -> L6f
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r2)     // Catch: java.lang.Exception -> L6f
            if (r9 != 0) goto L5b
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r8)     // Catch: java.lang.Exception -> L6f
            if (r9 == 0) goto L3f
            goto L5b
        L3f:
            boolean r9 = r2.equals(r8)     // Catch: java.lang.Exception -> L6f
            if (r9 != 0) goto L59
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6f
            java.lang.String r10 = "."
            r9.<init>(r10)     // Catch: java.lang.Exception -> L6f
            r9.append(r8)     // Catch: java.lang.Exception -> L6f
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Exception -> L6f
            boolean r8 = r2.endsWith(r8)     // Catch: java.lang.Exception -> L6f
            if (r8 == 0) goto L5b
        L59:
            r8 = r7
            goto L5c
        L5b:
            r8 = r3
        L5c:
            if (r8 == 0) goto L60
            r2 = r7
            goto L64
        L60:
            int r6 = r6 + 1
            goto L2e
        L63:
            r2 = r3
        L64:
            if (r2 == 0) goto L67
            return r3
        L67:
            boolean r0 = com.tencent.xweb.z2.r(r1)     // Catch: java.lang.Exception -> L6f
            if (r0 != 0) goto L6e
            return r7
        L6e:
            return r3
        L6f:
            r1 = move-exception
            java.lang.String r2 = "useSysWebView exception"
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r2, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.U8():boolean");
    }

    @Override // tk4.a
    public boolean V() {
        return this.f173807x1.V();
    }

    @Override // tk4.b
    public void V2(sk4.f fVar) {
        this.f173807x1.V2(fVar);
    }

    public boolean V6() {
        return false;
    }

    public boolean V7() {
        if (this.C || this.f173807x1.c()) {
            return true;
        }
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.H2;
        if (mPVideoPlayFullScreenView != null) {
            if (mPVideoPlayFullScreenView.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public void V8(Bundle bundle) {
        if (bundle != null) {
            "black".equals(bundle.getString("style"));
            B7().setCommentTopicId(bundle.getLong("commentTopicId"));
        }
        com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5VarB7 = B7();
        String strL7 = l7();
        y5VarB7.getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strL7)) {
            y5VarB7.N = strL7;
        }
        com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5VarB72 = B7();
        y5VarB72.s(1);
        y5VarB72.p(false);
        y5VarB72.x(false);
    }

    public final void W6() {
        View view = this.f173810y0;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "dismissInputAlertToast", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "dismissInputAlertToast", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public boolean W7() {
        q3 q3Var = this.f173779o2;
        return q3Var != null && q3Var.f176615b.f174778c;
    }

    public void W8(Bundle bundle) {
        if (bundle != null) {
            B7().setCommentTopicId(bundle.getLong("commentTopicId"));
        }
        com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5VarB7 = B7();
        String strL7 = l7();
        y5VarB7.getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strL7)) {
            y5VarB7.N = strL7;
        }
        com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5VarB72 = B7();
        String replyContent = bundle.getString("reply_content");
        int i16 = bundle.getInt("personal_comment_id");
        y5VarB72.getClass();
        kotlin.jvm.internal.o.g(replyContent, "replyContent");
        y5VarB72.s(2);
        y5VarB72.p(false);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(replyContent) && i16 != 0) {
            if (!y5VarB72.f177451y0) {
                y5VarB72.f177443l1 = true;
                y5VarB72.f177451y0 = true;
            }
            if (y5VarB72.f177443l1) {
                y5VarB72.w(replyContent, i16, false);
                y5VarB72.x(false);
                return;
            }
        }
        y5VarB72.s(1);
        y5VarB72.p(false);
        y5VarB72.x(false);
    }

    public void X6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "doHideMenuEntry ishide: %s", Boolean.valueOf(z16));
        MMWebView mMWebView = this.f173760g;
        if (mMWebView == null) {
            return;
        }
        String url = mMWebView.getUrl();
        HashMap map = this.H1;
        if (z16) {
            this.f173798u2.c();
            showOptionMenu(0, false);
            map.put(url, Boolean.TRUE);
        } else {
            showOptionMenu(0, true);
            if (map.containsKey(url)) {
                map.remove(url);
            }
        }
    }

    public boolean X7() {
        String strJ = rg0.j1.a() ? rg0.j1.b().j() : "MMWebViewTransShouldPullHalfScreenNotice";
        if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "kvName is null", null);
            return true;
        }
        boolean zI = com.tencent.mm.sdk.platformtools.r4.M(strJ).i("MMWebViewTransHasPullBefore", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "show trans notice before: %s", Boolean.toString(zI));
        return zI;
    }

    public void X8(Bundle bundle) {
        if (bundle != null) {
            "black".equals(bundle.getString("style"));
            com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5VarB7 = B7();
            y5VarB7.s(1);
            y5VarB7.p(false);
            y5VarB7.x(true);
        }
    }

    public final void Y6() {
        if (this.Y1) {
            return;
        }
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("webview_invoke_launch_app_when_back", false);
        String stringExtra = intent.getStringExtra("KAppId");
        String stringExtra2 = intent.getStringExtra("webview_invoke_launch_app_ext_info_when_back");
        if (!booleanExtra || stringExtra == null || stringExtra.length() <= 0 || stringExtra2 == null || stringExtra2.length() <= 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", stringExtra);
        bundle.putString("extInfo", stringExtra2);
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, com.tencent.mm.pluginsdk.model.app.j3.class, null);
    }

    public boolean Y7() {
        boolean booleanExtra = getIntent().getBooleanExtra("KRightBtn", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "enableMinimize:%b, banRightBtn %b", Boolean.valueOf(a7()), Boolean.valueOf(booleanExtra));
        return !booleanExtra && F8() && a7();
    }

    public void Z6() {
        View view = this.f173760g.getView();
        view.scrollTo(view.getScrollX(), 0);
        com.tencent.mm.plugin.webview.model.s5.a(t7(), 7);
    }

    public boolean Z7() {
        return false;
    }

    public boolean a7() {
        boolean z16 = false;
        if (getClass().equals(WebViewUI.class) && !getIntent().getBooleanExtra("disable_minimize", false)) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "enableMinimize class:%s enable:%b", getClass(), Boolean.valueOf(z16));
        return z16;
    }

    public void a8() {
        System.currentTimeMillis();
        this.f173760g.goBack();
        m7 m7Var = m7.f175628i;
        if (com.tencent.mm.sdk.platformtools.x8.K0(m7Var.f175629a)) {
            return;
        }
        m7Var.c(5, "", 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        if (!eo.h.c(21)) {
            super.addIconOptionMenu(i16, i17, onMenuItemClickListener);
            return;
        }
        Object obj = u3.j.f369215a;
        Drawable drawableB = u3.e.b(this, i17);
        if (drawableB == null) {
            return;
        }
        if (P7()) {
            drawableB.setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        } else {
            ed edVar = this.f173777n2;
            if (edVar == null || edVar.f174066a) {
                drawableB.clearColorFilter();
            } else {
                drawableB.setColorFilter(getResources().getColor(R.color.FG_0), PorterDuff.Mode.SRC_ATOP);
            }
        }
        addIconOptionMenu(i16, getString(R.string.w_), drawableB, onMenuItemClickListener);
    }

    public final boolean b7() {
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar;
        return ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa() && (wVar = this.f173783p2) != null && wVar.B1();
    }

    public void b8(String str, Map map, boolean z16) {
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
        if (c3Var != null) {
            c3Var.x1(str, map, z16);
        }
    }

    public boolean c7() {
        return true;
    }

    public void c8(int i16) {
        this.C1.z0(i16);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        return getIntent().getBooleanExtra("convertActivityFromTranslucent", false);
    }

    public void d7() {
        if (this.L2 != null) {
            if (this.C) {
                return;
            }
            int iR7 = r7();
            this.L2.getPaddingTop();
            x8(iR7);
        }
    }

    public boolean d8() {
        return true;
    }

    public Map e7() {
        return this.C1.R;
    }

    public boolean e8() {
        return this instanceof TmplWebViewMMUI;
    }

    public int f7() {
        return this.S1 ? R.raw.actionbar_icon_dark_back : R.raw.actionbar_icon_dark_close;
    }

    public boolean f8() {
        b4 b4Var;
        boolean zBooleanValue;
        if (this.M) {
            return true;
        }
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null && ((mMWebView.canGoBack() || this.f173760g.canGoForward()) && (b4Var = this.f173790s) != null)) {
            Boolean bool = b4Var.f173895h;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("WebViewUIShowBottom");
                kotlin.jvm.internal.o.d(r4VarH);
                if (r4VarH.n("WebViewUIShowBottomNav", 0) == 1) {
                    Boolean bool2 = Boolean.TRUE;
                    b4Var.f173895h = bool2;
                    kotlin.jvm.internal.o.d(bool2);
                    zBooleanValue = true;
                } else {
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_webview_bottom_bar, 0) == 1) {
                        Boolean boolValueOf = Boolean.valueOf(((Boolean) ((oh5.n) b4Var.f173898k).getValue()).booleanValue());
                        b4Var.f173895h = boolValueOf;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewBottomNavigatorHelper", "needShowBottomNavigator deviceShowBottomNav %b", boolValueOf);
                        Boolean bool3 = b4Var.f173895h;
                        kotlin.jvm.internal.o.d(bool3);
                        if (bool3.booleanValue()) {
                            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            g0Var.c(18210, 1);
                            g0Var.idkeyStat(1160L, 0L, 1L, false);
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1160L, 2L, 1L, false);
                        }
                        Boolean bool4 = b4Var.f173895h;
                        kotlin.jvm.internal.o.d(bool4);
                        zBooleanValue = bool4.booleanValue();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewBottomNavigatorHelper", "needShowBottomNavigator not open", null);
                        Boolean bool5 = Boolean.FALSE;
                        b4Var.f173895h = bool5;
                        kotlin.jvm.internal.o.d(bool5);
                        zBooleanValue = false;
                    }
                }
            }
            if (zBooleanValue) {
                this.L = false;
                this.M = true;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0050  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void finish() {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.tencent.mm.plugin.webview.core.c3 r2 = r5.C1
            if (r2 == 0) goto L10
            int r2 = r2.V()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L12
        L10:
            java.lang.String r2 = "null"
        L12:
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = "MicroMsg.WebViewUI"
            java.lang.String r4 = "Call finish %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r1)
            r5.hideVKB()
            com.tencent.mm.sdk.platformtools.q3 r1 = r5.F2
            if (r1 == 0) goto L27
            r2 = 0
            r1.removeCallbacksAndMessages(r2)
        L27:
            r5.X1 = r0
            boolean r1 = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.d()
            if (r1 == 0) goto L50
            com.tencent.mm.plugin.webview.stub.v0 r1 = r5.B1
            if (r1 == 0) goto L50
            mk4.d r1 = r5.f173801v2
            if (r1 == 0) goto L3f
            boolean r1 = r1.s()
            if (r1 == 0) goto L3f
            r1 = r0
            goto L40
        L3f:
            r1 = r3
        L40:
            if (r1 != 0) goto L4b
            boolean r1 = r5.b7()
            if (r1 == 0) goto L49
            goto L4b
        L49:
            r1 = r3
            goto L4c
        L4b:
            r1 = r0
        L4c:
            if (r1 == 0) goto L50
            r1 = r0
            goto L51
        L50:
            r1 = r3
        L51:
            com.tencent.mm.plugin.webview.core.c3 r2 = r5.C1
            if (r2 == 0) goto L5a
            r2.O0(r1)
            r2.K = r0
        L5a:
            com.tencent.mm.plugin.webview.ui.tools.floatball.w r1 = r5.f173783p2
            if (r1 == 0) goto L93
            boolean r1 = r1.v2()
            if (r1 == 0) goto L72
            xh1.m.e(r5)
            com.tencent.mm.plugin.webview.ui.tools.floatball.w r1 = r5.f173783p2
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$d r2 = new com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$d
            r2.<init>()
            r1.i2(r2)
            goto L8d
        L72:
            com.tencent.mm.plugin.webview.ui.tools.floatball.n r1 = r5.f173786q2
            if (r1 == 0) goto L8a
            boolean r1 = r1.m2()
            if (r1 == 0) goto L8a
            xh1.m.e(r5)
            com.tencent.mm.plugin.webview.ui.tools.floatball.n r1 = r5.f173786q2
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$e r2 = new com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$e
            r2.<init>()
            r1.i2(r2)
            goto L8d
        L8a:
            super.finish()
        L8d:
            com.tencent.mm.plugin.webview.ui.tools.floatball.w r1 = r5.f173783p2
            r1.w1()
            goto L96
        L93:
            super.finish()
        L96:
            com.tencent.mm.plugin.webview.ui.tools.floatball.n r1 = r5.f173786q2
            if (r1 == 0) goto L9d
            r1.w1()
        L9d:
            mk4.d r1 = r5.f173801v2
            if (r1 == 0) goto La8
            boolean r1 = r1.a()
            if (r1 == 0) goto La8
            goto La9
        La8:
            r0 = r3
        La9:
            boolean r1 = com.tencent.mm.ui.oj.s0()
            if (r1 == 0) goto Lbc
            boolean r1 = com.tencent.mm.ui.oj.y()
            if (r1 == 0) goto Lbc
            if (r0 != 0) goto Lbc
            int r0 = com.tencent.mm.ui.nc.f196252h
            r5.overridePendingTransition(r3, r0)
        Lbc:
            android.content.Intent r0 = r5.getIntent()
            java.lang.String r1 = "KPopUpTransition"
            boolean r0 = r0.getBooleanExtra(r1, r3)
            if (r0 == 0) goto Ld1
            r0 = 2130771992(0x7f010018, float:1.714709E38)
            r1 = 2130772150(0x7f0100b6, float:1.714741E38)
            r5.overridePendingTransition(r0, r1)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.finish():void");
    }

    public int g7() {
        int height;
        androidx.appcompat.app.b bVar = this.f173780p;
        return ((bVar != null ? bVar.j() : null) == null || (height = bVar.j().getHeight()) <= 0) ? getResources().getDimensionPixelSize(R.dimen.ael) > is4.a.b(this, 48) ? getResources().getDimensionPixelSize(R.dimen.ael) : com.tencent.mm.sdk.platformtools.d2.j(this) ? getResources().getDimensionPixelSize(R.dimen.ay) : getResources().getDimensionPixelSize(R.dimen.ax) : height;
    }

    public final void g8(String str) {
        gj4.m mVar = this.f173806x0;
        if (mVar == null || !mVar.f247431i || str == null) {
            return;
        }
        mVar.y(str, null);
        try {
            if (str.equals("onPause")) {
                com.tencent.mm.plugin.webview.stub.v0 v0Var = this.B1;
                if (v0Var != null) {
                    v0Var.c7(h7());
                }
                this.f173806x0.v0(false);
                return;
            }
            if (str.equals("onResume")) {
                com.tencent.mm.plugin.webview.stub.v0 v0Var2 = this.B1;
                if (v0Var2 != null) {
                    v0Var2.cb(h7());
                }
                this.f173806x0.v0(true);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "onResume, ex = " + e16.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public int getActionBarHeightFromTheme() {
        return g7();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return this.f173807x1.c() ? getRequestedOrientation() : this.B;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9p;
    }

    public int h7() {
        return this.C1.V();
    }

    public void h8() {
        if (i8()) {
            return;
        }
        Y6();
        if (G8()) {
            return;
        }
        this.W1 = true;
        m7.f175628i.a();
        if (!this.Y1) {
            com.tencent.mm.plugin.webview.model.p5.a(l7(), 1);
        }
        mk4.d dVar = this.f173801v2;
        if (dVar == null || !dVar.U(1, dVar.f305695y)) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB() {
        super.hideVKB();
        this.f173797u1 = true;
        this.f173762g3 = -2;
    }

    public String i7(String str) {
        return this.C1.W(str);
    }

    public boolean i8() throws ClassNotFoundException {
        int intExtra = getIntent().getIntExtra("key_close_action", 0);
        Bundle bundleExtra = getIntent().getBundleExtra("key_close_data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "close action %s", Integer.valueOf(intExtra));
        if (intExtra != 1) {
            if (intExtra == 2 && bundleExtra != null) {
                String string = bundleExtra.getString("close_jump_url");
                int i16 = bundleExtra.getInt("close_jump_url_request_code", 0);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    Intent intent = new Intent(this, (Class<?>) WebViewUI.class);
                    intent.putExtra("rawUrl", string);
                    intent.putExtra("showShare", false);
                    intent.putExtra("show_bottom", false);
                    intent.putExtra("needRedirect", false);
                    intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                    intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                    startActivityForResult(intent, i16);
                    tw4.f.f(this);
                    return true;
                }
            }
        } else if (bundleExtra != null) {
            String string2 = bundleExtra.getString("close_dialog_title");
            String string3 = bundleExtra.getString("close_dialog_msg");
            String string4 = bundleExtra.getString("close_dialog_ok");
            String string5 = bundleExtra.getString("close_dialog_cancel");
            boolean z16 = bundleExtra.getBoolean("close_dialog_ok_close", true);
            if (!com.tencent.mm.sdk.platformtools.x8.N0(string3, string4, string5)) {
                if (z16) {
                    tw4.e1.B(this, string2, string3, string4, string5, false, new sb(this), null);
                } else {
                    tw4.e1.B(this, string2, string3, string4, string5, false, null, new tb(this));
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public void initActivityCloseAnimation() {
        mk4.d dVar = this.f173801v2;
        boolean z16 = dVar != null && dVar.a();
        if (oj.s0() && oj.y() && !z16) {
            overridePendingTransition(0, com.tencent.mm.ui.nc.f196252h);
        } else {
            super.initActivityCloseAnimation();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity
    public void initSwipeBack() {
        super.initSwipeBack();
        if (getSwipeBackLayout() == null) {
            return;
        }
        this.O1 = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f173805x = (WebViewKeyboardLinearLayout) findViewById(R.id.pil);
        this.f173809y = (FrameLayout) findViewById(R.id.m7j);
        this.X = getIntent().getBooleanExtra("finishviewifloadfailed", false);
        this.U = getIntent().getBooleanExtra("is_favorite_item", false);
        this.T = getIntent().getBooleanExtra("isWebwx", true);
        boolean booleanExtra = getIntent().getBooleanExtra("show_feedback", false);
        getIntent().getStringExtra("sentUsername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (booleanExtra) {
            addTextOptionMenu(1, getString(R.string.ir4), new ma(this));
        }
        this.f173784q = (ProgressBar) findViewById(R.id.cma);
        if (U7() && this.f173779o2.f176615b.f174777b) {
            try {
                this.f173784q.setIndeterminateDrawable(getResources().getDrawable(R.drawable.avq));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "%s", e16.getMessage());
            }
        }
        this.K1 = findViewById(R.id.lr_);
        this.M1 = (TextView) findViewById(R.id.pir);
        this.L1 = (RelativeLayout) findViewById(R.id.lra);
        TextView textView = this.M1;
        if (textView != null) {
            oj.p0(textView.getPaint());
            this.M1.setOnClickListener(new ob(this));
        }
        if (this.T) {
            String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String str = stringExtra != null ? stringExtra : "";
            if (str.length() > 0) {
                this.f173754e = true;
            }
            this.f173757f = getIntent().getBooleanExtra("key_show_web_page_title", false);
            setMMTitle((CharSequence) str);
        } else {
            setMMTitle("");
        }
        View viewFindViewById = findViewById(R.id.pho);
        this.f173793t = viewFindViewById;
        if (viewFindViewById != null) {
            this.f173790s = new b4(viewFindViewById, this.f173805x, this.f173760g);
            View view = this.f173793t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "initBottomNavigator", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "initBottomNavigator", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageButton imageButton = (ImageButton) findViewById(R.id.phk);
            this.f173796u = imageButton;
            imageButton.setOnClickListener(new mb(this));
            ImageButton imageButton2 = (ImageButton) findViewById(R.id.phn);
            this.f173799v = imageButton2;
            imageButton2.setOnClickListener(new nb(this));
        }
        if (this.f173760g == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "initView viewWV is null", null);
            finish();
            return;
        }
        if (f173739k3 == WebSettings.RenderPriority.NORMAL) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "initView, set render priority to HIGH", null);
            this.f173760g.getSettings().K(WebSettings.RenderPriority.HIGH);
            f173739k3 = WebSettings.RenderPriority.HIGH;
        }
        View contentView = getContentView();
        l7 l7Var = this.P2;
        l7Var.getClass();
        l7Var.f175583c = (LogoWebViewWrapper) contentView.findViewById(R.id.ipl);
        l7Var.f175582b = (ImageView) contentView.findViewById(R.id.pio);
        View viewFindViewById2 = contentView.findViewById(R.id.pim);
        l7Var.f175593m = viewFindViewById2;
        if (viewFindViewById2 != null) {
            View viewFindViewById3 = viewFindViewById2.findViewById(R.id.piq);
            l7Var.f175594n = viewFindViewById3;
            l7Var.f175595o = (TextView) viewFindViewById3.findViewById(R.id.pip);
        }
        l7Var.f175584d = com.tencent.mm.sdk.platformtools.j.d(l7Var.f175583c.getContext(), 72);
        ImageView imageView = l7Var.f175582b;
        if (imageView != null) {
            String.valueOf(imageView.getId());
        }
        LogoWebViewWrapper logoWebViewWrapper = l7Var.f175583c;
        if (logoWebViewWrapper != null) {
            String.valueOf(logoWebViewWrapper.getId());
        }
        MMWebView mMWebView = this.f173760g;
        l7Var.getClass();
        mMWebView.Q0();
        LogoWebViewWrapper logoWebViewWrapper2 = l7Var.f175583c;
        logoWebViewWrapper2.getWebViewContainer();
        FrameLayout frameLayout = logoWebViewWrapper2.f173555e;
        if (frameLayout != null) {
            logoWebViewWrapper2.f173554d = mMWebView;
            frameLayout.addView(mMWebView);
        }
        if (mMWebView.isXWalkKernel()) {
            l7Var.f175596p = true;
        } else {
            l7Var.f175596p = false;
        }
        if (!l7Var.f175596p || l7Var.f175597q) {
            l7Var.e(true);
        } else {
            l7Var.e(false);
            l7Var.g();
        }
        K7();
        this.f173813z = (FrameLayout) findViewById(R.id.cg7);
        this.f173760g.setWebViewClientExtension(new l(this));
        this.f173760g.setWebViewCallbackClient(this.B2);
        this.H = findViewById(R.id.pij);
        WebViewRedesignInputFooter webViewRedesignInputFooter = (WebViewRedesignInputFooter) findViewById(R.id.pib);
        this.G = webViewRedesignInputFooter;
        if (webViewRedesignInputFooter != null) {
            webViewRedesignInputFooter.setInputShadowView(this.H);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard init hide", null);
            this.G.b();
            this.G.setOnTextSendListener(new na(this));
            this.G.setOnSmileyChosenListener(new oa(this));
        }
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = (WebViewSearchContentInputFooter) findViewById(R.id.mdt);
        this.I = webViewSearchContentInputFooter;
        if (webViewSearchContentInputFooter != null) {
            webViewSearchContentInputFooter.setActionDelegate(new pa(this));
            this.f173760g.setFindListener(new qa(this));
        }
        this.A = (MovingImageButton) findViewById(R.id.gh6);
        View viewFindViewById4 = findViewById(R.id.pi9);
        this.f173810y0 = viewFindViewById4;
        if (viewFindViewById4 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f173760g.setWebChromeClient(y7());
        this.f173760g.setDownloadListener(new ra(this));
        this.f173760g.requestFocus(130);
        this.f173760g.setOnTouchListener(new ta(this));
        this.f173760g.R0();
        setBackBtn(new va(this), f7());
        if (d8()) {
            this.f173805x.setOnkbdStateListener(new jb(this));
        }
        this.f173776n = (MMFalseProgressBar) findViewById(R.id.phm);
        this.f173778o = new MultiCodeMaskView(this);
        this.f173778o.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f173778o.setVisibility(8);
        ((ViewGroup) getWindow().getDecorView()).addView(this.f173778o);
        super.setTitleBarDoubleClickListener(new wa(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean isContentAtTop() {
        return this.f173760g.getWebScrollY() == 0;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isSupportNavigationSwipeBack() {
        if (!getIntent().getBooleanExtra("hide_close_btn", false)) {
            return super.isSupportNavigationSwipeBack();
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "Close and return are not allowed", null);
        return false;
    }

    public int j7() {
        cd cdVarK7 = k7();
        int i16 = cdVarK7 != null ? cdVarK7.f174007g : -1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "getCurrentMPPageItemShowType  itemShowType:" + i16, null);
        return i16;
    }

    public void j8(WebView webView, String str) {
        com.tencent.mm.plugin.webview.model.w5 w5Var = this.f173752d2;
        Intent intent = getIntent();
        String strT7 = t7();
        w5Var.getClass();
        int intExtra = intent.getIntExtra("geta8key_scene", 0);
        int intExtra2 = intent.getIntExtra("bizEnterId", w5Var.f173120o);
        int intExtra3 = intent.getIntExtra("webview_scene_type", 1);
        String stringExtra = intent.getStringExtra("webview_scene_note");
        String stringExtra2 = intent.getStringExtra("srcUsername");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            stringExtra2 = intent.getStringExtra("geta8key_username");
        }
        String stringExtra3 = intent.getStringExtra("KAppId");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(intExtra2);
        Integer numValueOf2 = Integer.valueOf(intExtra);
        com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
        g0Var.c(18452, numValueOf, numValueOf2, com.tencent.mm.sdk.platformtools.ba.a(strT7), com.tencent.mm.sdk.platformtools.ba.a(str), Integer.valueOf(intExtra3), stringExtra, stringExtra3, stringExtra2);
        G7();
    }

    public cd k7() {
        ed edVar = this.f173777n2;
        if (edVar == null) {
            return null;
        }
        return edVar.c(l7());
    }

    /* JADX WARN: Removed duplicated region for block: B:405:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0bac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k8() {
        /*
            Method dump skipped, instructions count: 3072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.k8():void");
    }

    public String l7() {
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
        return (c3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(c3Var.a0())) ? t7() : this.C1.a0();
    }

    public void l8(Bundle bundle) {
        customfixStatusbar(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        getIntent().putExtra("createTime", jCurrentTimeMillis);
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("isReCreateUI", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onRestoreInstanceState %s, now: %s", Boolean.valueOf(z16), Long.valueOf(jCurrentTimeMillis));
            if (z16) {
                getIntent().putExtra("startTime", jCurrentTimeMillis);
                getIntent().putExtra("isReCreateUI", true);
            }
        }
    }

    public ij4.a m7() {
        gj4.m mVar = this.f173806x0;
        if (mVar == null) {
            return new ij4.a();
        }
        if (mVar.E == null) {
            mVar.E = new ij4.a();
        }
        ij4.a aVar = mVar.E;
        aVar.f270531a = mVar.f247423a;
        return aVar;
    }

    public void m8(ResolveInfo resolveInfo) {
        com.tencent.mm.plugin.webview.stub.v0 v0Var = this.B1;
        this.R2.getClass();
        if (isFinishing()) {
            return;
        }
        String strL7 = l7();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL7)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrowserChooserHelper", "open in browser fail, url is null", null);
            return;
        }
        if (v0Var != null) {
            try {
                strL7 = v0Var.i3(strL7);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrowserChooserHelper", "showAndOpenInBrowser, getShareUrl, exception = %s", e16);
            }
        }
        if (!strL7.startsWith("http://") && !strL7.startsWith("https://")) {
            strL7 = "http://".concat(strL7);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strL7));
        intent.putExtra("targeturl", strL7);
        zj4.r.e(this, intent, resolveInfo);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public boolean moveTaskToBack(boolean z16) {
        boolean zMoveTaskToBack = super.moveTaskToBack(z16);
        initActivityCloseAnimation();
        return zMoveTaskToBack;
    }

    public List n7() throws InterruptedException {
        if (this.f173767i2 == null) {
            return null;
        }
        if (this.f173760g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "viewwv is null, maybe has destroyed", null);
            return null;
        }
        String strT7 = t7();
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            String url = mMWebView.getUrl();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(url)) {
                strT7 = url;
            }
        }
        try {
            String host = new URL(strT7).getHost();
            if (com.tencent.mm.sdk.platformtools.x8.K0(host)) {
                return null;
            }
            o4 o4Var = this.f173767i2;
            o4Var.getClass();
            kotlin.jvm.internal.o.g(host, "host");
            try {
                o4Var.f176563b.await();
            } catch (InterruptedException unused) {
            }
            if (Pattern.compile(".*(\\.wanggou\\.com|\\.jd\\.com)").matcher(!wk5.i0.w(host, ".", false) ? ".".concat(host) : host).matches()) {
                for (WebViewProto.DynamicMenuConfig dynamicMenuConfig : o4Var.f176562a) {
                    if (kotlin.jvm.internal.o.b(dynamicMenuConfig.getName(), "JDWebViewMenu")) {
                        List<WebViewProto.DynamicMenuItem> itemsList = dynamicMenuConfig.getItemsList();
                        kotlin.jvm.internal.o.f(itemsList, "getItemsList(...)");
                        return itemsList;
                    }
                }
            }
            for (WebViewProto.DynamicMenuConfig dynamicMenuConfig2 : o4Var.f176562a) {
                if (dynamicMenuConfig2.getDomainsList().contains(host)) {
                    List<WebViewProto.DynamicMenuItem> itemsList2 = dynamicMenuConfig2.getItemsList();
                    kotlin.jvm.internal.o.f(itemsList2, "getItemsList(...)");
                    return itemsList2;
                }
            }
            return ph5.p0.f327427d;
        } catch (MalformedURLException unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "getDynamicMenuItems, url is malformed, url = %s", strT7);
            return null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean needShowIdcError() {
        return false;
    }

    public int o7() {
        return (!(eo.h.c(21) && P7()) && oj.C()) ? -1 : -16777216;
    }

    /* JADX WARN: Code restructure failed: missing block: B:363:0x044f, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v55, types: [com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o8() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1131
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.o8():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r9, int r10, android.content.Intent r11) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        MultiCodeMaskView multiCodeMaskView = this.f173778o;
        if (multiCodeMaskView == null || multiCodeMaskView.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            z4 z4Var = this.f173761g2;
            this.f173778o.d(z4Var != null ? z4Var.f177523k.longValue() : 0L, false);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onCancel() {
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            if (this.T2) {
                mMWebView.setOnLongClickListener(this.U2);
            } else {
                this.f173761g2.n();
            }
        }
        super.onCancel();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int identifier;
        super.onConfigurationChanged(configuration);
        if (this.M2 != configuration.orientation) {
            T8();
            com.tencent.mm.plugin.webview.ui.tools.floatball.v vVar = this.f173798u2;
            vVar.getClass();
            rd5.u0 u0Var = rd5.t0.f344539d;
            com.tencent.mm.plugin.webview.ui.tools.floatball.u uVar = new com.tencent.mm.plugin.webview.ui.tools.floatball.u(this, vVar);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(uVar, 200L, false);
            try {
                identifier = Resources.getSystem().getIdentifier("action_bar_container", gl.d4.COL_ID, Platform.ANDROID);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "get resId action_bar_container, exp = %s", e16);
                identifier = -1;
            }
            View viewFindViewById = identifier > 0 ? findViewById(identifier) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "getActionBarContainer, viewResId = %d, get view = %s", Integer.valueOf(identifier), viewFindViewById);
            View view = viewFindViewById != null ? (View) viewFindViewById.getParent() : null;
            if (view == null) {
                return;
            }
            view.dispatchConfigurationChanged(configuration);
            view.requestLayout();
            this.M2 = configuration.orientation;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        boolean z16 = vk4.l0.f384044q;
        vk4.l0 l0Var = this.f173804w2;
        l0Var.f384061p = z16 ? 1 : 0;
        if (z16) {
            vk4.l0.f384044q = false;
        }
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b + ":xweb_sandboxed_process_ex_0";
        String str2 = com.tencent.mm.sdk.platformtools.a3.f181961b + ":xweb_privileged_process_0";
        l0Var.f384058m = com.tencent.mm.sdk.platformtools.a3.r(str);
        l0Var.f384059n = com.tencent.xweb.z2.h() > 0;
        l0Var.f384060o = com.tencent.mm.sdk.platformtools.a3.r(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long longExtra = getIntent().getLongExtra("startTime", 0L);
        l0Var.f384046a = longExtra;
        l0Var.f384049d = jCurrentTimeMillis - longExtra;
        l0Var.f384056k = getIntent().getBooleanExtra("renderRecoverMode", false);
        com.tencent.mm.sdk.platformtools.b.c();
        l8(bundle);
        super.onCreate(bundle);
        this.f173811y1 = qy1.d.g().c(new RepairerConfigWebviewSaveScreenshotSide()) == 1;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        k8();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        this.C1.U.a("onUIInitStart", jCurrentTimeMillis2);
        this.C1.U.a("onUIInitEnd", jCurrentTimeMillis3);
        Intent intent = getIntent();
        if (oj.s0() && oj.y()) {
            overridePendingTransition(com.tencent.mm.ui.nc.f196249e, 0);
        }
        if (intent.hasExtra("nextAnimIn") || intent.hasExtra("currentAnimOut")) {
            overridePendingTransition(intent.getIntExtra("nextAnimIn", R.anim.ea), intent.getIntExtra("currentAnimOut", R.anim.e6));
        }
        if (intent.getBooleanExtra("KPopUpTransition", false)) {
            overridePendingTransition(R.anim.df, R.anim.p);
        }
        if (getIntent() != null && getIntent().getBooleanExtra("key_enter_content_by_red_dot", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("ENTER_CONTENT_BY_RED_DOT", "Set result ok", null);
            setResult(-1, new Intent());
        }
        this.f173808x2 = findViewById(R.id.s3f);
        this.f173812y2 = findViewById(R.id.s3g);
        if (getIntent() == null) {
            stringExtra = null;
            stringExtra2 = null;
        } else {
            stringExtra = getIntent().getStringExtra("ad_ux_info_for_jsapi_pay");
            stringExtra2 = getIntent().getStringExtra("common_ux_info_for_jsapi_pay");
        }
        he3.a.b("onActivityCreated-%s, adUxInfo=%s, commonUxInfo=%s", getClass(), stringExtra, stringExtra2);
        com.tencent.mm.plugin.webview.model.w5.k(0L);
        ((kq1.a) ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.WebViewUI)).ae(this, 8, 26451)).da(this, new bc(this, intent));
        if (qy1.d.g().c(new RepairerConfigThirdPartyDisclaimer()) == 1) {
            rk4.g gVar = new rk4.g();
            this.f173758f2 = gVar;
            WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_aea21419", "WebViewHostShowRuleJson");
            if (wxUdrResourceMa != null) {
                gVar.b(wxUdrResourceMa);
            } else {
                ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).da(new CheckParameterModel("ilinkres_aea21419", new ArrayList(ph5.b0.c("WebViewHostShowRuleJson")), 0, null), new rk4.e(gVar));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        supportRequestWindowFeature(5);
        supportRequestWindowFeature(9);
        setProgressBarIndeterminateVisibility(false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean zOnCreateOptionsMenu = super.onCreateOptionsMenu(menu);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.F2;
        Runnable runnable = this.Y2;
        q3Var.removeCallbacks(runnable);
        this.F2.postDelayed(runnable, 1000L);
        return zOnCreateOptionsMenu;
    }

    /* JADX WARN: Removed duplicated region for block: B:544:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:857:0x085f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:860:0x0819 A[SYNTHETIC] */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 2164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.WebViewUI.onDestroy():void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onDrag() {
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            mMWebView.setOnLongClickListener(new xa(this));
        }
        super.onDrag();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        com.tencent.mm.plugin.webview.ui.tools.widget.y5 y5Var;
        boolean z16;
        com.tencent.xweb.s0 s0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onKeyDown keyCode %d", Integer.valueOf(i16));
        if (i16 == 4) {
            MMWebView mMWebView = this.f173760g;
            if (mMWebView != null && mMWebView.s()) {
                this.f173760g.m();
                return true;
            }
            if (this.f173807x1.a(false)) {
                return true;
            }
        }
        if (i16 == 4 && this.f173782p1 != null && this.f173772l1 != null && (s0Var = this.f173788r1) != null) {
            try {
                s0Var.h();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUI", e16, "onkeydown", new Object[0]);
            }
            com.tencent.mm.plugin.webview.model.p5.a(l7(), 7);
            com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
            c3Var.f171912q++;
            c3Var.f171914r = System.currentTimeMillis();
            return true;
        }
        if (i16 == 4) {
            WebViewRedesignInputFooter webViewRedesignInputFooter = this.G;
            if (webViewRedesignInputFooter == null || !webViewRedesignInputFooter.isShown()) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard shouldHideWebPlusKeyBoard", null);
                this.G.b();
                W6();
                z16 = true;
            }
            if (z16) {
                return true;
            }
        }
        if (i16 == 4) {
            MMWebView mMWebView2 = this.f173760g;
            if (mMWebView2 != null && mMWebView2.canGoBack() && this.L) {
                a8();
                com.tencent.mm.plugin.webview.model.p5.a(l7(), 7);
                com.tencent.mm.plugin.webview.core.c3 c3Var2 = this.C1;
                c3Var2.f171912q++;
                c3Var2.f171914r = System.currentTimeMillis();
                return true;
            }
            m7.f175628i.a();
            com.tencent.mm.plugin.webview.model.p5.a(l7(), 8);
            com.tencent.mm.plugin.webview.core.c3 c3Var3 = this.C1;
            c3Var3.f171912q++;
            c3Var3.f171914r = System.currentTimeMillis();
        }
        if (getIntent().getBooleanExtra("hide_close_btn", false)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "Close and return are not allowed", null);
            return true;
        }
        if (i16 == 4 && i8() && G8()) {
            return true;
        }
        if (i16 == 4 && this.f173801v2 != null) {
            if (J7().booleanValue()) {
                return true;
            }
            mk4.d dVar = this.f173801v2;
            if (dVar.U(2, dVar.f305695y)) {
                return true;
            }
        }
        if (i16 == 4 && (y5Var = this.G2) != null) {
            if (y5Var.getVisibility() == 0) {
                this.G2.t();
                return true;
            }
        }
        if (i16 == 4) {
            if (J7().booleanValue()) {
                return true;
            }
            Y6();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 82 || this.O2) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        WeakReference weakReference;
        MMWebView mMWebView;
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebViewUI-LifeCycle onPause#%s", Integer.valueOf(h7()));
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = this.f173783p2;
        if (wVar != null) {
            wVar.F1();
        }
        com.tencent.mm.plugin.webview.ui.tools.floatball.n nVar = this.f173786q2;
        if (nVar != null) {
            if ((xh1.m.g(getIntent()) || nVar.f174160w) && (weakReference = nVar.f174159v) != null && (mMWebView = (MMWebView) weakReference.get()) != null) {
                mMWebView.evaluateJavascript("javascript:(function() {if (window._WXJS && _WXJS.mediaTracker && typeof _WXJS.mediaTracker.isPlaying === 'function') {    return _WXJS.mediaTracker.isPlaying();} else {    return false;}})()", new com.tencent.mm.plugin.webview.ui.tools.floatball.l(new com.tencent.mm.plugin.webview.ui.tools.floatball.m(nVar)));
            }
            nVar.F1();
        }
        mk4.d dVar = this.f173801v2;
        if (dVar != null) {
            dVar.A();
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
        if (c3Var != null && c3Var.g0() != null && this.G != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "keyboard onPause", null);
            gj4.m jsApiHandler = this.C1.g0();
            String text = this.G.getEditText();
            kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
            kotlin.jvm.internal.o.g(text, "text");
            if (com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob.f176296e == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowKeyBoard", "callbackID == null, return", null);
            } else {
                HashMap map = new HashMap();
                map.put(MimeTypes.BASE_TYPE_TEXT, text);
                jsApiHandler.c(com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob.f176296e, "showKeyboard:cancel", map);
                com.tencent.mm.plugin.webview.ui.tools.newjsapi.ob.f176296e = null;
            }
        }
        com.tencent.mm.plugin.webview.model.h5 h5VarH = this.f173752d2.h();
        long j16 = h5VarH.f172901v;
        if (j16 != -1) {
            long j17 = h5VarH.f172886g;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            h5VarH.f172886g = j17 + ((SystemClock.elapsedRealtime() - j16) / 1000);
        }
        com.tencent.mm.plugin.webview.model.m3 m3VarG = this.f173752d2.g();
        long j18 = m3VarG.f172955g;
        if (j18 != -1) {
            long j19 = m3VarG.f172951c;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            m3VarG.f172951c = j19 + (SystemClock.elapsedRealtime() - j18);
        }
        m7 m7Var = m7.f175628i;
        String str = m7Var.f175629a;
        if (m7Var.f175635g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewReportUtil", "isFinish is true", null);
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            m7Var.c(6, "", 0);
        }
        pk4.d dVar2 = this.A2.f328010b;
        pk4.c cVar = dVar2.f328007a;
        if (cVar != null) {
            cVar.stopWatching();
        }
        pk4.c cVar2 = dVar2.f328008b;
        if (cVar2 != null) {
            cVar2.stopWatching();
        }
        W6();
        if (f173740l3) {
            pk4.d0 d0Var = this.A2;
            d0Var.getClass();
            a15.a1 a1Var = (a15.a1) ((vr.c2) bv4.n0.c(vr.c2.class));
            a1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j(a15.a1.f577r, "setScreenShotShareContentProvider", null);
            a1Var.f587o = null;
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).ga(this, d0Var.f328009a, Boolean.TRUE);
            d0Var.f328009a = null;
        } else {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, this);
        }
        g8("onPause");
        if (this.f173788r1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onPause, now try to hide customview", null);
            try {
                this.f173788r1.h();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUI", e16, "onPause", new Object[0]);
            }
        }
        tk4.f fVar = this.f173807x1;
        synchronized (fVar) {
            Iterator it = fVar.f365240f.iterator();
            while (it.hasNext()) {
                ((ze.e) it.next()).a(0);
            }
        }
        sj1.q qVar = this.f173777n2.f174076k;
        if (qVar != null) {
            ((com.tencent.mm.pluginsdk.model.f) qVar).b();
        }
        MMWebView mMWebView2 = this.f173760g;
        if (mMWebView2 != null) {
            mMWebView2.onPause();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onRequestPermissionsResult grantResults length 0. requestCode=%d", Integer.valueOf(i16));
            return;
        }
        super.onRequestPermissionsResult(i16, strArr, iArr);
        ue.h.a(this).h(i16, strArr, iArr);
        this.Q2.g(this, i16, strArr, iArr);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        k3 k3Var = this.f173803w1;
        if (!k3Var.f175537d) {
            k3Var.f175536c = 2;
            com.tencent.mm.sdk.platformtools.m2.j(k3Var.f175535b, "onRestoreInstanceState#" + k3Var.c().hashCode(), null);
        }
        boolean z16 = bundle.getBoolean("isReCreateUI", false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebViewUI-LifeCycle onRestoreInstanceState %s, now: %s", Boolean.valueOf(z16), Long.valueOf(jCurrentTimeMillis));
        if (z16) {
            getIntent().putExtra("startTime", jCurrentTimeMillis);
            com.tencent.mm.plugin.webview.core.c3 c3Var = this.C1;
            if (c3Var != null) {
                c3Var.U.f384033s = jCurrentTimeMillis;
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        a6 a6Var;
        super.onResume();
        this.f173800v1 = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebViewUI-LifeCycle onResume#%s", Integer.valueOf(h7()));
        O7();
        N7();
        com.tencent.mm.plugin.webview.ui.tools.floatball.w wVar = this.f173783p2;
        if (wVar != null) {
            wVar.E1();
        }
        com.tencent.mm.plugin.webview.ui.tools.floatball.n nVar = this.f173786q2;
        if (nVar != null) {
            nVar.E1();
        }
        mk4.d dVar = this.f173801v2;
        if (dVar != null) {
            dVar.z();
        }
        if (l7() != null) {
            vk4.p0.a(l7());
        } else {
            vk4.p0.a(t7());
        }
        com.tencent.mm.plugin.webview.model.h5 h5VarH = this.f173752d2.h();
        h5VarH.getClass();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        h5VarH.f172901v = SystemClock.elapsedRealtime();
        com.tencent.mm.plugin.webview.model.m3 m3VarG = this.f173752d2.g();
        m3VarG.getClass();
        m3VarG.f172955g = SystemClock.elapsedRealtime();
        m7 m7Var = m7.f175628i;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(m7Var.f175629a)) {
            m7Var.c(7, "", 0);
        }
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(t7())) {
            pk4.d0 d0Var = this.A2;
            d0Var.getClass();
            vj.v6 v6Var = (vj.v6) bv4.n0.c(vj.v6.class);
            if (v6Var != null && ((xt.s) v6Var).aa()) {
                pk4.d dVar2 = d0Var.f328010b;
                pk4.c cVar = dVar2.f328007a;
                if (cVar != null) {
                    cVar.startWatching();
                }
                pk4.c cVar2 = dVar2.f328008b;
                if (cVar2 != null) {
                    cVar2.startWatching();
                }
            }
        }
        L7();
        S8();
        R6();
        if (getIntent().getBooleanExtra("disable_swipe_back", false) && getSwipeBackLayout() != null) {
            getSwipeBackLayout().setEnableGesture(false);
        }
        try {
            if (oq4.l.f()) {
                if (f173740l3) {
                    this.A2.e(this, false);
                } else {
                    ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(com.tencent.mm.sdk.platformtools.a3.f181960a, this);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUI", "setScreenShotCallback fail e:%s", e16.getMessage());
        }
        g8("onResume");
        com.tencent.mm.sdk.platformtools.x8.i1();
        if (this.f173750c2) {
            finish();
        }
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = this.f173805x;
        if (webViewKeyboardLinearLayout != null && webViewKeyboardLinearLayout.f173717n) {
            hideVKB();
            this.f173805x.e(-2);
        }
        tk4.f fVar = this.f173807x1;
        synchronized (fVar) {
            Iterator it = fVar.f365240f.iterator();
            while (it.hasNext()) {
                ((ze.e) it.next()).b();
            }
        }
        ed edVar = this.f173777n2;
        if (edVar.k()) {
            Bundle bundle = (Bundle) ((HashMap) ed.f174065s).get(edVar.f(edVar.f174073h));
            if (bundle != null && edVar.f174070e != null && bundle.getBoolean("key_show_live_top_bar", true)) {
                String string = bundle.getString("key_brand_user_name");
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
                if (com.tencent.mm.pluginsdk.model.z.f179197p && com.tencent.mm.pluginsdk.model.z.f179198q != 2) {
                    zVar.s(9L);
                    zVar.a(com.tencent.mm.pluginsdk.model.z.f179186e, true, 5, com.tencent.mm.pluginsdk.model.s.f179144d);
                }
                com.tencent.mm.pluginsdk.model.z.f179197p = false;
                edVar.r(string);
            }
        }
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            mMWebView.onResume();
        }
        if (this.f173767i2 == null && rg0.j1.a()) {
            this.f173767i2 = new o4();
        }
        if (!Y7() || (a6Var = this.f173764h2) == null) {
            return;
        }
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa() && a6Var.m(58)) {
            com.tencent.mm.plugin.webview.ui.tools.floatball.v vVar = this.f173798u2;
            String url = l7();
            zb zbVar = new zb(this);
            vVar.getClass();
            kotlin.jvm.internal.o.g(url, "url");
            if (((Boolean) ((oh5.n) vVar.f174174e).getValue()).booleanValue()) {
                vVar.f174173d = vk4.i.l(url) ? wt.b0.f416949e : wt.b0.f416950f;
                wt.d0 d0Var2 = (wt.d0) bv4.n0.c(wt.d0.class);
                wt.b0 b0Var = vVar.f174173d;
                kotlin.jvm.internal.o.d(b0Var);
                boolean zGa = ((vt.f0) d0Var2).ga(b0Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewFloatBallEduHelper", "addFloatBallEduView url: " + url + ", hasShown: " + zGa, null);
                if (zGa) {
                    return;
                }
                if (vVar.f174171b != null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewFloatBallEduHelper", "addFloatBallEduView already added", null);
                    return;
                }
                SwipeBackLayout swipeBackLayout = getSwipeBackLayout();
                if (swipeBackLayout != null) {
                    swipeBackLayout.setDragListener(new com.tencent.mm.plugin.webview.ui.tools.floatball.s(vVar));
                }
                vVar.f174171b = new ContentFloatBallEduView(this);
                vVar.f174170a = true;
                rd5.u0 u0Var = rd5.t0.f344539d;
                com.tencent.mm.plugin.webview.ui.tools.floatball.q qVar = new com.tencent.mm.plugin.webview.ui.tools.floatball.q(vVar, this, zbVar);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(qVar, 600L, false);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        try {
            k3 k3Var = this.f173803w1;
            if (!k3Var.f175537d) {
                k3Var.f175536c = 1;
                com.tencent.mm.sdk.platformtools.m2.j(k3Var.f175535b, "onSaveInstanceState#" + k3Var.c().hashCode(), null);
            }
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(h7());
            objArr[1] = Boolean.valueOf(bundle != null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebViewUI-LifeCycle onSaveInstanceState#%s, outState != null: %s", objArr);
            if (bundle != null) {
                bundle.putBoolean("isReCreateUI", true);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUI", e16, "onSaveInstanceState exception", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.f173775m2 != null && Y7()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "[Handoff] onStart, call onWebViewCreate " + this.f173775m2.toString(), null);
            ((mx2.i) bv4.n0.c(mx2.i.class)).Ga(this.f173775m2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "edw onStart", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebViewUI-LifeCycle onStop#%s, WebViewUI#%s", Integer.valueOf(h7()), Integer.valueOf(hashCode()));
        if (this.f173775m2 != null && Y7()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "[Handoff] onStop, call onWebViewDestroy " + this.f173775m2.toString(), null);
            ((mx2.i) bv4.n0.c(mx2.i.class)).be(this.f173775m2);
        }
        this.f173776n.a();
        D8(true, true);
        super.onStop();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        hideVKB();
        super.onSwipeBack();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean onSwipeBackFinish() {
        this.Y1 = true;
        com.tencent.mm.plugin.webview.model.p5.a(l7(), 2);
        return super.onSwipeBackFinish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        gj4.m mVar = this.f173806x0;
        if (mVar != null) {
            mVar.t0(z16, false);
        }
        if (z16 && V7()) {
            P6(getWindow().getDecorView(), 5894);
        }
        if (z16 && W7()) {
            P6(getWindow().getDecorView(), 4866);
        }
    }

    public gj4.p2 p7() {
        return null;
    }

    public void p8(Callable callable) {
        String strJ = rg0.j1.a() ? rg0.j1.b().j() : "MMWebViewTransShouldPullHalfScreenNotice";
        if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "kvName is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.r4.M(strJ).C("MMWebViewTransHasPullBefore", true);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 2, 2);
        o3Var.q(getResources().getString(R.string.l6y));
        o3Var.w(getResources().getString(R.string.vj));
        o3Var.v(1);
        TextView textView = new TextView(getContext());
        textView.setTextColor(getResources().getColor(R.color.FG_0));
        textView.setText(getResources().getString(R.string.l6x));
        o3Var.F = new pb(this, callable, o3Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "show trans notice", null);
        o3Var.j(textView);
        o3Var.A();
    }

    public JsapiPermissionWrapper q7() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        xj4.o oVar = this.F;
        if (!oVar.f424325c) {
            return this.C1.Q.c();
        }
        com.tencent.mm.plugin.webview.core.c3 c3Var = oVar.f424338p;
        if (c3Var == null || (vVar = c3Var.Q) == null) {
            return null;
        }
        return vVar.c();
    }

    public void q8(Bundle bundle) {
        this.J2 = bundle.getInt("state", 0);
    }

    @Override // tk4.c
    public void r0(ze.e eVar) {
        this.f173807x1.r0(eVar);
    }

    public final int r7() {
        if (U7()) {
            return 0;
        }
        int i16 = s35.m.f351716g ? s35.m.b(this).f351724e : 0;
        androidx.appcompat.app.b bVar = this.f173780p;
        if (bVar == null || !bVar.q()) {
            return i16;
        }
        int iG7 = g7();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "getNewTopMargin mayReturnStatusBarHeight: %d, actionBarHeight: %d", Integer.valueOf(i16), Integer.valueOf(iG7));
        return i16 + iG7;
    }

    public void r8(String str, Drawable drawable) {
        addIconOptionMenu(0, str, drawable, new bb(this, this.C1.t1(), getIntent().getStringExtra("srcUsername")));
    }

    public String s7() {
        return this.C1.f171759h1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v24, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.view.View] */
    public void s8(boolean z16, boolean z17) {
        this.C = z16;
        s35.h hVar = null;
        if (!z16) {
            this.A.setVisibility(8);
            getWindow().clearFlags(1024);
            View decorView = getWindow().getDecorView();
            if (decorView != null) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-5895));
            }
            androidx.appcompat.app.b bVar = this.f173780p;
            if (bVar != null) {
                bVar.L();
                if (this.L2 != null) {
                    x8(r7());
                }
            }
            ?? r66 = this.L2;
            s35.h hVar2 = r66;
            if (r66 != 0) {
                while (true) {
                    if (hVar2 instanceof s35.h) {
                        hVar = hVar2;
                        break;
                    }
                    Object parent = hVar2.getParent();
                    if (parent == null || !(parent instanceof ViewGroup)) {
                        break;
                    } else {
                        hVar2 = (View) parent;
                    }
                }
            }
            if (hVar != null) {
                hVar.C(false);
                return;
            }
            return;
        }
        androidx.appcompat.app.b bVar2 = this.f173780p;
        if (bVar2 != null) {
            bVar2.o();
        }
        if (this.L2 != null) {
            x8(0);
        }
        ?? r67 = this.L2;
        s35.h hVar3 = r67;
        if (r67 != 0) {
            while (true) {
                if (hVar3 instanceof s35.h) {
                    hVar = hVar3;
                    break;
                }
                Object parent2 = hVar3.getParent();
                if (parent2 == null || !(parent2 instanceof ViewGroup)) {
                    break;
                } else {
                    hVar3 = (View) parent2;
                }
            }
        }
        if (hVar != null) {
            hVar.C(true);
        }
        getWindow().addFlags(1024);
        View decorView2 = getWindow().getDecorView();
        decorView2.setOnSystemUiVisibilityChangeListener(new ka(this, decorView2));
        P6(decorView2, 5894);
        if (!z17) {
            this.A.setVisibility(8);
        } else {
            this.A.setOnClickListener(new la(this));
            this.A.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setActionbarColor(int i16) {
        super.setActionbarColor(i16);
        if (((i16 >> 24) & 255) < 255 && this.L2 != null && !U7()) {
            this.L2.setBackgroundColor(getResources().getColor(R.color.BW_93));
        }
        View view = this.E2;
        if (view != null) {
            view.setBackgroundColor(getWindow().getStatusBarColor());
            s35.n.e(getWindow());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i16) {
        super.setBackBtn(onMenuItemClickListener, i16);
        if (eo.h.c(21) && P7()) {
            setBackBtnColorFilter(R.color.BW_0);
        }
        if (getIntent().getBooleanExtra("hide_close_btn", false)) {
            setBackBtnVisible(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void setMMOrientation() {
        if (getForceOrientation() != -1) {
            setRequestedOrientation(getForceOrientation());
            return;
        }
        boolean z16 = getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 4).getBoolean("settings_landscape_mode", false);
        this.landscapeMode = z16;
        if (!z16) {
            setRequestedOrientation(1);
            return;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigBizOrientation()) == 1) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(2);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(String str) {
        super.setMMTitle(str);
        N8(str);
        O8(str);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i16) {
        this.B = i16;
        S8();
        super.setRequestedOrientation(i16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void showOptionMenu(boolean z16) {
        if (getIntent().getBooleanExtra("hide_option_menu", false)) {
            super.showOptionMenu(false);
        } else {
            super.showOptionMenu(z16);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        super.showVKB();
        if (this.f173762g3 == -3) {
            this.f173762g3 = -2;
        } else {
            this.f173762g3 = -3;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        if (!com.tencent.mm.sdk.platformtools.x8.D0(intent.getType(), "application/vnd.android.package-archive")) {
            try {
                intent.putExtra("key_appbrand_source_android_task_id", getTaskId());
            } catch (Exception unused) {
            }
            super.startActivity(intent);
            return;
        }
        n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Uri data = intent.getData();
        ((m70.c) yVar).getClass();
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.ipcinvoker.d0.d(MainProcessIPCService.f64459e, new IPCInstallApp.IPCInstallAppParam(2, "", data, false), IPCInstallApp.class, new com.tencent.mm.pluginsdk.model.app.n1(null));
            return;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        com.tencent.mm.sdk.platformtools.i1.d(context, intent2, data, "application/vnd.android.package-archive", false);
        intent2.addFlags(268435456);
        com.tencent.mm.pluginsdk.model.app.o1.c(context, intent2, null, false);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        a6 a6Var;
        MMWebView mMWebView;
        View view;
        boolean z17 = false;
        if (this.f173806x0 != null && this.f173760g != null) {
            yo3.l.INSTANCE.id(getIntent(), this.f173760g.getUrl());
            gj4.m mVar = this.f173806x0;
            this.f173760g.getUrl();
            Intent intent = getIntent();
            boolean z18 = (this.f173794t1.b().f181712d & 1048576) > 0;
            if (mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onScreenShot hasPermission: %b", Boolean.valueOf(z18));
                if (z18) {
                    mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + gj4.x2.c("onScreenShot", new HashMap(), mVar.f247439q, mVar.f247440r) + ")", null);
                }
                MMWebView mMWebView2 = mVar.f247423a;
                String url = "";
                String strQ = mVar.q(mMWebView2 == null ? "" : mMWebView2.getUrl());
                if (intent != null) {
                    try {
                        MMWebView mMWebView3 = mVar.f247423a;
                        if (mMWebView3 != null) {
                            url = mMWebView3.getUrl();
                        }
                        Bundle bundleExtra = intent.getBundleExtra("ad_report_bundle");
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(url) && bundleExtra != null) {
                            String string = bundleExtra.getString("ad_report_ux_info");
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                Uri uri = Uri.parse(url);
                                String queryParameter = uri.getQueryParameter("mid");
                                String queryParameter2 = uri.getQueryParameter("idx");
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "reportAdOnScreenShot appId: %s, mid: %s, idx: %s, adUxInfo: %s, url: %s", strQ, queryParameter, queryParameter2, string, url);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19213, Integer.valueOf(iCurrentTimeMillis), 6, string, strQ, queryParameter, queryParameter2, url);
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "reportAdOnScreenShot exception", new Object[0]);
                    }
                }
            }
            this.A2.f(this, 0L);
        }
        if (!this.f173811y1 || this.f173815z2 || (a6Var = this.f173764h2) == null || !a6Var.x(q7(), 456) || !this.f173764h2.m(57) || (mMWebView = this.f173760g) == null || !mMWebView.L0() || Boolean.TRUE.equals(this.H1.get(l7()))) {
            StringBuilder sb6 = new StringBuilder(", canShowLongScreenshot = ");
            sb6.append(this.f173811y1);
            sb6.append(", canShowMenuItem = ");
            sb6.append(this.f173764h2.m(57));
            sb6.append("isXwebKernel = ");
            MMWebView mMWebView4 = this.f173760g;
            if (mMWebView4 != null && mMWebView4.L0()) {
                z17 = true;
            }
            sb6.append(z17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", sb6.toString(), null);
            return;
        }
        this.A2.h(this, str);
        if (this.f173812y2 == null || (view = this.f173808x2) == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.webview.ui.tools.WebViewUI$$f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WebSettings.RenderPriority renderPriority = WebViewUI.f173739k3;
                WebViewUI webViewUI = this.f173820d;
                webViewUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view2);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", webViewUI, array);
                WebviewFullSnapshotActionReportStruct webviewFullSnapshotActionReportStruct = new WebviewFullSnapshotActionReportStruct();
                webviewFullSnapshotActionReportStruct.f60044e = 2L;
                webviewFullSnapshotActionReportStruct.f60046g = 1L;
                webviewFullSnapshotActionReportStruct.p(webViewUI.l7());
                webviewFullSnapshotActionReportStruct.k();
                pk4.d0 d0Var = webViewUI.A2;
                d0Var.getClass();
                d0Var.g(webViewUI, true, false, null);
                ie0.a.h(webViewUI, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        View view2 = this.f173812y2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "onScreenShot", "(Ljava/lang/String;JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "onScreenShot", "(Ljava/lang/String;JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f173808x2;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "onScreenShot", "(Ljava/lang/String;JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "onScreenShot", "(Ljava/lang/String;JZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        WebviewFullSnapshotActionReportStruct webviewFullSnapshotActionReportStruct = new WebviewFullSnapshotActionReportStruct();
        webviewFullSnapshotActionReportStruct.f60044e = 1L;
        webviewFullSnapshotActionReportStruct.f60046g = 1L;
        webviewFullSnapshotActionReportStruct.p(l7());
        webviewFullSnapshotActionReportStruct.k();
        rd5.u0 u0Var = rd5.t0.f344539d;
        yb ybVar = new yb(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(ybVar, 5000L, false);
    }

    public String t7() {
        try {
            return com.tencent.mm.plugin.webview.core.q0.N0.a(getIntent());
        } catch (Exception unused) {
            finish();
            return null;
        }
    }

    public void t8(int i16) {
        this.f173806x0.i("sendAppMessage", true);
        this.f173806x0.h0(this.f173764h2.u(), i16);
        this.f173752d2.i("mm_send_friend_count");
    }

    public String u7() {
        return this.C1.f171880a.getSettings().g();
    }

    public void u8(boolean z16) {
        TextView textView;
        if (dw4.b.f216875a.g(true)) {
            androidx.appcompat.app.b bVar = this.f173780p;
            View viewJ = bVar == null ? null : bVar.j();
            if (z16) {
                this.f173751c3 = isOptionMenuShow(0);
                this.f173753d3 = viewJ != null ? viewJ.getVisibility() : 0;
                showOptionMenu(0, false);
                if (viewJ != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewJ, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "setAccessibilityFocusable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewJ.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewJ, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "setAccessibilityFocusable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                showOptionMenu(0, this.f173751c3);
                if (viewJ != null) {
                    int i16 = this.f173753d3;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewJ, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "setAccessibilityFocusable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewJ.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewJ, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "setAccessibilityFocusable", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            l7 l7Var = this.P2;
            if (l7Var == null || (textView = l7Var.f175595o) == null) {
                return;
            }
            yi1.e eVar = yi1.e.f437041a;
            if (!z16) {
                WeakHashMap weakHashMap = g4.o1.f235921a;
                g4.x0.s(textView, 1);
            } else {
                WeakHashMap weakHashMap2 = g4.o1.f235921a;
                g4.x0.s(textView, 2);
            }
        }
    }

    public MPVideoPlayFullScreenView v7() {
        if (this.H2 == null) {
            MPVideoPlayFullScreenView mPVideoPlayFullScreenView = new MPVideoPlayFullScreenView(this, null);
            this.H2 = mPVideoPlayFullScreenView;
            mPVideoPlayFullScreenView.setVisibility(8);
            ViewParent viewParent = (ViewParent) getWindow().getDecorView();
            if (viewParent instanceof ViewGroup) {
                ((ViewGroup) viewParent).addView(this.H2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        return this.H2;
    }

    public void v8(int i16) {
        Drawable drawableMutate = getResources().getDrawable(f7()).mutate();
        drawableMutate.setColorFilter(i16, PorterDuff.Mode.SRC_IN);
        updateBackBtn(drawableMutate);
    }

    public int w7() {
        if (this.f173760g != null) {
            return (getWindow().getDecorView().getMeasuredHeight() - this.f173760g.getMeasuredHeight()) - nk.c(this);
        }
        return 0;
    }

    public void w8(boolean z16) {
        b4 b4Var = this.f173790s;
        if (b4Var != null) {
            b4Var.f173894g = z16;
            if (z16) {
                b4Var.c();
            } else {
                b4Var.b();
            }
        }
        MMWebView mMWebView = this.f173760g;
        if (mMWebView == null || this.f173793t == null) {
            return;
        }
        this.f173796u.setEnabled(mMWebView.canGoBack());
        ImageButton imageButton = this.f173799v;
        MMWebView mMWebView2 = this.f173760g;
        imageButton.setEnabled(mMWebView2 != null && mMWebView2.canGoForward());
    }

    public ViewGroup x7() {
        k3 k3Var = this.f173803w1;
        if (k3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "getWalletKeyboard error, walletHelper is null", null);
            return null;
        }
        if (k3Var.f175539f == null) {
            View viewFindViewById = k3Var.c().findViewById(R.id.ps1);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            viewGroup.setVisibility(0);
            k3Var.f175539f = ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).aa(k3Var.c(), viewGroup, new j3(k3Var));
        }
        return k3Var.f175539f;
    }

    public final void x8(int i16) {
        if (isFragmentMode() || i16 == this.L2.getPaddingTop()) {
            return;
        }
        this.L2.setPadding(0, i16, 0, 0);
    }

    public synchronized com.tencent.xweb.s0 y7() {
        if (this.f173788r1 == null) {
            this.f173788r1 = new y45.f2(new mc(this));
        }
        return this.f173788r1;
    }

    public void y8(boolean z16) {
        this.f173800v1 = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "setForbidResponseKbStateWhenInActive:" + z16, null);
    }

    public mk4.d z7() {
        return this.f173801v2;
    }

    public void z8(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public void setMMTitle(CharSequence charSequence) {
        super.setMMTitle(charSequence);
        N8(charSequence.toString());
        O8(charSequence.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void showOptionMenu(int i16, boolean z16) {
        pj4.b bVar;
        pj4.b bVar2;
        if (getIntent().getBooleanExtra("hide_option_menu", false)) {
            if (i16 == 0 && (bVar2 = this.f173789r2) != null) {
                bVar2.a(false, l7());
            }
            super.showOptionMenu(i16, false);
            return;
        }
        if (i16 == 0 && (bVar = this.f173789r2) != null) {
            bVar.a(z16, l7());
        }
        super.showOptionMenu(i16, z16);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebViewUI-LifeCycle onSaveInstanceStateWithPersistentState#%s", Integer.valueOf(h7()));
            bundle.putBoolean("isReCreateUI", true);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewUI", e16, "onSaveInstanceStateWithPersistentState exception", new Object[0]);
        }
    }
}
