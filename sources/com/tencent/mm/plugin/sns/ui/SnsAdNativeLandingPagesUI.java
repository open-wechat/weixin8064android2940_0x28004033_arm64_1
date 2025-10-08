package com.tencent.mm.plugin.sns.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.autogen.events.OpenSnsAdFloatPageEvent;
import com.tencent.mm.autogen.events.SnsAdFloatPageLifecycleEvent;
import com.tencent.mm.autogen.events.SnsAdNativePageLifecycleEvent;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatJumpCompHelper;
import com.tencent.mm.plugin.sns.ad.widget.advideo.AdLandingVideoPlayerToolBar;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdlandingDummyViewPager;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.helper.FloatWebViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.s06;
import wq4.t06;

@tw4.a(32)
@p55.d(0)
/* loaded from: classes4.dex */
public class SnsAdNativeLandingPagesUI extends MMActivity implements md {

    /* renamed from: k3 */
    public static final List f156951k3 = Collections.synchronizedList(new ArrayList());
    public int A;
    public AdlandingDummyViewPager A1;
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 A2;
    public boolean B;
    public nx3.z0 B1;
    public final androidx.lifecycle.j0 B2;
    public rs3.f C;
    public int C1;
    public boolean C2;
    public String D;
    public int D1;
    public String D2;
    public String E;
    public final com.tencent.mm.sdk.platformtools.q3 E1;
    public boolean E2;
    public String F;
    public FrameLayout F1;
    public boolean F2;
    public String G;
    public View G1;
    public String G2;
    public String H;
    public View H1;
    public String H2;
    public String I;
    public boolean I1;
    public boolean I2;

    /* renamed from: J */
    public int f156952J;
    public int J1;
    public FrameLayout J2;
    public int K;
    public int K1;
    public FrameLayout K2;
    public String L;
    public SnsInfo L1;
    public FrameLayout L2;
    public String M;
    public Map M1;
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 M2;
    public String N;
    public List N1;
    public ImageView N2;
    public jy3.f O1;
    public boolean O2;
    public String P;
    public jy3.i P1;
    public final BroadcastReceiver P2;
    public String Q;
    public volatile boolean Q1;
    public final BroadcastReceiver Q2;
    public String R;
    public boolean R1;
    public String R2;
    public boolean S;
    public nx3.n0 S1;
    public final tx3.p S2;
    public long T;
    public final Map T1;
    public final ViewPager.OnPageChangeListener T2;
    public long U;
    public us3.a U1;
    public final com.tencent.mm.plugin.sns.model.t U2;
    public long V;
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y V1;
    public final IListener V2;
    public String W;
    public boolean W1;
    public final IListener W2;
    public String X;
    public boolean X1;
    public boolean X2;
    public String Y;
    public boolean Y1;
    public final Runnable Y2;
    public int Z;
    public boolean Z1;
    public boolean Z2;

    /* renamed from: a2 */
    public final Collection f156953a2;

    /* renamed from: a3 */
    public final Map f156954a3;

    /* renamed from: b2 */
    public String f156955b2;

    /* renamed from: b3 */
    public boolean f156956b3;

    /* renamed from: c2 */
    public String f156957c2;

    /* renamed from: c3 */
    public final com.tencent.mm.ui.widget.snackbar.g f156958c3;

    /* renamed from: d2 */
    public volatile boolean f156959d2;

    /* renamed from: d3 */
    public final com.tencent.mm.ui.s0 f156960d3;

    /* renamed from: e */
    public final String f156961e;

    /* renamed from: e2 */
    public volatile boolean f156962e2;

    /* renamed from: e3 */
    public final BroadcastReceiver f156963e3;

    /* renamed from: f */
    public final String f156964f;

    /* renamed from: f2 */
    public volatile boolean f156965f2;

    /* renamed from: f3 */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2 f156966f3;

    /* renamed from: g */
    public final String f156967g;

    /* renamed from: g2 */
    public volatile boolean f156968g2;

    /* renamed from: g3 */
    public com.tencent.mm.ui.widget.dialog.r3 f156969g3;

    /* renamed from: h */
    public LinkedList f156970h;

    /* renamed from: h2 */
    public final com.tencent.mm.sdk.platformtools.q3 f156971h2;

    /* renamed from: h3 */
    public FloatJumpCompHelper f156972h3;

    /* renamed from: i */
    public nx3.j0 f156973i;

    /* renamed from: i2 */
    public String f156974i2;

    /* renamed from: i3 */
    public final View.OnClickListener f156975i3;

    /* renamed from: j2 */
    public FloatWebViewHelper f156976j2;

    /* renamed from: j3 */
    public final View.OnClickListener f156977j3;

    /* renamed from: k2 */
    public com.tencent.mm.ui.widget.dialog.i1 f156978k2;

    /* renamed from: l1 */
    public final mx3.g1 f156979l1;

    /* renamed from: l2 */
    public boolean f156980l2;

    /* renamed from: m */
    public ImageView f156981m;

    /* renamed from: m2 */
    public boolean f156982m2;

    /* renamed from: n */
    public ImageView f156983n;

    /* renamed from: n2 */
    public com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 f156984n2;

    /* renamed from: o */
    public ImageView f156985o;

    /* renamed from: o2 */
    public boolean f156986o2;

    /* renamed from: p */
    public TextView f156987p;

    /* renamed from: p0 */
    public String f156988p0;

    /* renamed from: p1 */
    public int f156989p1;

    /* renamed from: p2 */
    public long f156990p2;

    /* renamed from: q */
    public int f156991q;

    /* renamed from: q1 */
    public boolean f156992q1;

    /* renamed from: q2 */
    public boolean f156993q2;

    /* renamed from: r */
    public int f156994r;

    /* renamed from: r1 */
    public String f156995r1;

    /* renamed from: r2 */
    public AdLandingGeneralVideoWrapper f156996r2;

    /* renamed from: s */
    public int f156997s;

    /* renamed from: s1 */
    public String f156998s1;

    /* renamed from: s2 */
    public boolean f156999s2;

    /* renamed from: t */
    public int f157000t;

    /* renamed from: t1 */
    public int f157001t1;

    /* renamed from: t2 */
    public String f157002t2;

    /* renamed from: u */
    public ImageView f157003u;

    /* renamed from: u1 */
    public boolean f157004u1;

    /* renamed from: u2 */
    public final ss3.f f157005u2;

    /* renamed from: v */
    public Bundle f157006v;

    /* renamed from: v1 */
    public int f157007v1;

    /* renamed from: v2 */
    public String f157008v2;

    /* renamed from: w */
    public boolean f157009w;

    /* renamed from: w1 */
    public String f157010w1;

    /* renamed from: w2 */
    public String f157011w2;

    /* renamed from: x */
    public boolean f157012x;

    /* renamed from: x0 */
    public String f157013x0;

    /* renamed from: x1 */
    public String f157014x1;

    /* renamed from: x2 */
    public fs3.e f157015x2;

    /* renamed from: y */
    public boolean f157016y;

    /* renamed from: y0 */
    public final Map f157017y0;

    /* renamed from: y1 */
    public String f157018y1;

    /* renamed from: y2 */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 f157019y2;

    /* renamed from: z */
    public boolean f157020z;

    /* renamed from: z1 */
    public String f157021z1;

    /* renamed from: z2 */
    public final androidx.lifecycle.j0 f157022z2;

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$6 */
    public class AnonymousClass6 extends IListener<OpenSnsAdFloatPageEvent> {
        public AnonymousClass6(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 509324304;
        }

        /* JADX WARN: Removed duplicated region for block: B:73:0x022f  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r18) {
            /*
                Method dump skipped, instructions count: 571
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.AnonymousClass6.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7 */
    public class AnonymousClass7 extends IListener<SnsAdFloatPageLifecycleEvent> {
        public AnonymousClass7(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1959790896;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
            dl.yu yuVar = ((SnsAdFloatPageLifecycleEvent) iEvent).f52132g;
            String str = yuVar.f214681a;
            if (yuVar.f214682b == 123 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = SnsAdNativeLandingPagesUI.this;
                if (((HashMap) SnsAdNativeLandingPagesUI.P6(snsAdNativeLandingPagesUI)).containsKey(str)) {
                    SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).removeView((View) ((HashMap) SnsAdNativeLandingPagesUI.P6(snsAdNativeLandingPagesUI)).get(str));
                    snsAdNativeLandingPagesUI.onResume();
                    snsAdNativeLandingPagesUI.q7().onResume();
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
            return false;
        }
    }

    public SnsAdNativeLandingPagesUI() {
        String strU7 = u7();
        this.f156961e = strU7;
        this.f156964f = strU7 + ".launch";
        this.f156967g = strU7 + ".uxInfo";
        this.f156970h = new LinkedList();
        this.f156991q = 0;
        this.f156994r = 0;
        this.f156997s = 0;
        this.f157000t = 0;
        this.f157009w = false;
        this.f157012x = false;
        this.f157016y = false;
        this.f157020z = false;
        this.A = 0;
        this.B = false;
        this.S = false;
        this.U = 0L;
        this.V = 0L;
        this.f157017y0 = new HashMap();
        this.f156979l1 = new mx3.g1();
        this.f156992q1 = false;
        this.f157001t1 = 0;
        this.f157004u1 = false;
        this.E1 = new com.tencent.mm.sdk.platformtools.q3();
        this.I1 = false;
        this.T1 = new HashMap();
        this.W1 = false;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.f156953a2 = new HashSet();
        this.f156959d2 = false;
        this.f156962e2 = false;
        this.f156965f2 = false;
        this.f156968g2 = false;
        this.f156971h2 = new com.tencent.mm.sdk.platformtools.q3();
        this.f156974i2 = "";
        this.f156980l2 = false;
        this.f156982m2 = false;
        this.f156986o2 = false;
        this.f157002t2 = "";
        this.f157005u2 = new ss3.f();
        this.f157008v2 = "";
        this.f157011w2 = "";
        this.f157022z2 = new androidx.lifecycle.j0(0);
        this.B2 = new androidx.lifecycle.j0();
        this.C2 = false;
        this.D2 = "";
        this.E2 = false;
        this.F2 = false;
        this.G2 = "";
        this.H2 = "";
        this.I2 = false;
        this.N2 = null;
        this.O2 = false;
        new HashSet();
        this.P2 = new mb(this);
        this.Q2 = new zb(this);
        this.R2 = "";
        this.S2 = new kc(this);
        this.T2 = new lc(this);
        this.U2 = new oc(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.V2 = new IListener<OpenSnsAdFloatPageEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.6
            public AnonymousClass6(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 509324304;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent v16) {
                /*
                    Method dump skipped, instructions count: 571
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.AnonymousClass6.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.W2 = new IListener<SnsAdFloatPageLifecycleEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1959790896;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
                dl.yu yuVar = ((SnsAdFloatPageLifecycleEvent) iEvent).f52132g;
                String str = yuVar.f214681a;
                if (yuVar.f214682b == 123 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = SnsAdNativeLandingPagesUI.this;
                    if (((HashMap) SnsAdNativeLandingPagesUI.P6(snsAdNativeLandingPagesUI)).containsKey(str)) {
                        SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI).removeView((View) ((HashMap) SnsAdNativeLandingPagesUI.P6(snsAdNativeLandingPagesUI)).get(str));
                        snsAdNativeLandingPagesUI.onResume();
                        snsAdNativeLandingPagesUI.q7().onResume();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$7");
                return false;
            }
        };
        this.X2 = false;
        this.Y2 = new jb(this);
        this.Z2 = false;
        this.f156954a3 = new HashMap();
        this.f156956b3 = false;
        this.f156958c3 = new yb(this);
        this.f156960d3 = new cc(this);
        this.f156963e3 = new ec(this);
        this.f156966f3 = null;
        this.f156969g3 = null;
        this.f156975i3 = new hc(this);
        this.f156977j3 = new ic(this);
    }

    public static boolean I7(int i16) {
        SnsMethodCalculate.markStartTimeMs("isFromShare", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = i16 == 3 || i16 == 5 || i16 == 4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI", "isFromShare, source=" + i16 + ", ret=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isFromShare", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public static boolean J7(int i16) {
        SnsMethodCalculate.markStartTimeMs("isFromTimeLine", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = true;
        if (i16 != 1 && i16 != 2 && i16 != 16) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI", "isFromTimeLine, source=" + i16 + ", ret=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isFromTimeLine", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public static /* synthetic */ AdlandingDummyViewPager K6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        AdlandingDummyViewPager adlandingDummyViewPager = snsAdNativeLandingPagesUI.A1;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return adlandingDummyViewPager;
    }

    public static /* synthetic */ View L6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        View view = snsAdNativeLandingPagesUI.H1;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return view;
    }

    public static /* synthetic */ boolean M6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = snsAdNativeLandingPagesUI.f157012x;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public static /* synthetic */ ImageView N6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        ImageView imageView = snsAdNativeLandingPagesUI.f156985o;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return imageView;
    }

    public static /* synthetic */ String O6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str = snsAdNativeLandingPagesUI.D;
        SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return str;
    }

    public static /* synthetic */ Map P6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        Map map = snsAdNativeLandingPagesUI.T1;
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return map;
    }

    public static boolean P7(int i16) {
        SnsMethodCalculate.markStartTimeMs("isNeedUpdateUxinfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = I7(i16) || pt3.a.c(i16) || i16 == 33;
        SnsMethodCalculate.markEndTimeMs("isNeedUpdateUxinfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y Q6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = snsAdNativeLandingPagesUI.V1;
        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return yVar;
    }

    public static boolean Q7() {
        int iSa;
        SnsMethodCalculate.markStartTimeMs("isReqDynamicCanvasXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_native_landing_page_share_do_request_page, 0);
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI", "isReqDynamicCanvasXml value is " + iSa, null);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            iSa = 0;
        }
        boolean z16 = iSa > 0;
        SnsMethodCalculate.markEndTimeMs("isReqDynamicCanvasXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public static /* synthetic */ int R6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        int i16 = snsAdNativeLandingPagesUI.C1;
        SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return i16;
    }

    public static /* synthetic */ FrameLayout S6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        FrameLayout frameLayout = snsAdNativeLandingPagesUI.F1;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return frameLayout;
    }

    public static /* synthetic */ int T6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        int i16 = snsAdNativeLandingPagesUI.K1;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return i16;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 U6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = snsAdNativeLandingPagesUI.f156984n2;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return i0Var;
    }

    public static /* synthetic */ boolean V6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = snsAdNativeLandingPagesUI.f157016y;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public static /* synthetic */ rs3.f W6(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        rs3.f fVar = snsAdNativeLandingPagesUI.C;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return fVar;
    }

    public static void e7(String str, String str2, String str3, int i16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doExposureReport", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewid", str);
            jSONObject.put("commInfo", str2);
            jSONObject.put("uxinfo", str3);
            jSONObject.put("exposureType", i16);
            pw3.l0.a("rewarded_canvas_exposure", jSONObject.toString());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdNativeLandingPagesUI", "doCanvasExposureReport exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doExposureReport", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void A7() {
        String str = "";
        String str2 = this.f156961e;
        SnsMethodCalculate.markStartTimeMs("initCfgBlackFixDevList", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (!TextUtils.isEmpty(this.R2)) {
            SnsMethodCalculate.markEndTimeMs("initCfgBlackFixDevList", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        try {
            String lowerCase = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_ad_landing_black_fix_device_list, "", true).toLowerCase();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (lowerCase != null) {
                str = lowerCase;
            }
            this.R2 = str;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "initCfgBlackFixDevList, devList=" + this.R2, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "initCfgBlackFixDevList, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initCfgBlackFixDevList", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void B7(mx3.x0 x0Var) {
        js3.l lVar;
        FrameLayout frameLayout;
        us3.a aVar;
        FloatJumpCompHelper floatJumpCompHelper;
        SnsMethodCalculate.markStartTimeMs("initFloatJump", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            SnsMethodCalculate.markStartTimeMs("ensureFloatCompHelperManager", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (this.U1 == null) {
                this.U1 = new us3.a();
            }
            SnsMethodCalculate.markEndTimeMs("ensureFloatCompHelperManager", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (x0Var != null && (lVar = x0Var.f307664d) != null && (frameLayout = this.L2) != null && (aVar = this.U1) != null) {
                SnsMethodCalculate.markStartTimeMs("createFloatJumpCompHelper", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
                try {
                    floatJumpCompHelper = new FloatJumpCompHelper(lVar, frameLayout);
                    ((ConcurrentHashMap) aVar.f375385a).put(Integer.valueOf(lVar.f315134q), floatJumpCompHelper);
                    SnsMethodCalculate.markEndTimeMs("createFloatJumpCompHelper", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
                } catch (Throwable unused) {
                    SnsMethodCalculate.markEndTimeMs("createFloatJumpCompHelper", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
                    floatJumpCompHelper = null;
                }
                if (floatJumpCompHelper != null) {
                    this.f156972h3 = floatJumpCompHelper;
                    getLifecycle().a(floatJumpCompHelper);
                    nx3.u uVar = x0Var.f307664d.I;
                    if (uVar != null) {
                        String str = uVar.G;
                        if (!TextUtils.isEmpty(str)) {
                            ((HashSet) this.f156953a2).add(str);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("initFloatJump", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void C7(mx3.x0 x0Var) {
        SnsMethodCalculate.markStartTimeMs("initFloatLinearLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
        } catch (Throwable th6) {
            th6.toString();
        }
        if (x0Var.f307666f == null) {
            SnsMethodCalculate.markEndTimeMs("initFloatLinearLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) this.M1.get("." + this.E + ".adCanvasInfo.sizeType"), 0);
        int iD12 = com.tencent.mm.sdk.platformtools.x8.D1((String) this.M1.get("." + this.E + ".adCanvasInfo.basicRootFontSize"), 0);
        int iD13 = com.tencent.mm.sdk.platformtools.x8.D1((String) this.M1.get("." + this.E + ".adCanvasInfo.basicWidth"), 0);
        if (iD12 == 0 && iD1 == 1) {
            iD12 = 10;
        }
        int i16 = iD12;
        if (iD13 == 0 && iD1 == 1) {
            iD13 = 750;
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5(this, x0Var.f307666f, this.L2, iD1, iD13, i16, this.f157022z2);
        this.f157019y2 = e5Var;
        e5Var.N();
        SnsMethodCalculate.markEndTimeMs("initFloatLinearLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003d A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:38:0x0007, B:40:0x0010, B:41:0x0017, B:43:0x001e, B:45:0x0028, B:52:0x003d, B:60:0x006e, B:48:0x0033, B:49:0x0037, B:47:0x002c), top: B:65:0x0007, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D7(mx3.x0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "initFloatPageView"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "ensureFloatCompHelperManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)     // Catch: java.lang.Throwable -> L71
            us3.a r3 = r7.U1     // Catch: java.lang.Throwable -> L71
            if (r3 != 0) goto L17
            us3.a r3 = new us3.a     // Catch: java.lang.Throwable -> L71
            r3.<init>()     // Catch: java.lang.Throwable -> L71
            r7.U1 = r3     // Catch: java.lang.Throwable -> L71
        L17:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)     // Catch: java.lang.Throwable -> L71
            us3.a r2 = r7.U1     // Catch: java.lang.Throwable -> L71
            if (r2 == 0) goto L71
            java.lang.String r3 = "createFloatPageViewHelper"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)     // Catch: java.lang.Throwable -> L71
            r5 = 0
            if (r8 != 0) goto L2c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)     // Catch: java.lang.Throwable -> L71
            goto L3a
        L2c:
            us3.b r6 = new us3.b     // Catch: java.lang.Throwable -> L37
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L37
            r2.f375386b = r6     // Catch: java.lang.Throwable -> L37
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)     // Catch: java.lang.Throwable -> L71
            goto L3b
        L37:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)     // Catch: java.lang.Throwable -> L71
        L3a:
            r6 = r5
        L3b:
            if (r6 == 0) goto L71
            android.widget.FrameLayout r8 = r7.L2     // Catch: java.lang.Throwable -> L71
            r6.a(r8, r5)     // Catch: java.lang.Throwable -> L71
            java.lang.String r8 = "showFloatPageViewIfAttached"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatPageViewHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r2)     // Catch: java.lang.Throwable -> L71
            com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView r3 = r6.f375389c     // Catch: java.lang.Throwable -> L6e
            if (r3 == 0) goto L66
            java.lang.String r4 = "playEnterAnimation"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)     // Catch: java.lang.Throwable -> L6e
            boolean r6 = r3.f160969n     // Catch: java.lang.Throwable -> L6e
            if (r6 != 0) goto L62
            android.animation.AnimatorSet r6 = r3.f160972q     // Catch: java.lang.Throwable -> L6e
            r6.start()     // Catch: java.lang.Throwable -> L6e
            r6 = 1
            r3.f160969n = r6     // Catch: java.lang.Throwable -> L6e
        L62:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)     // Catch: java.lang.Throwable -> L6e
            goto L6e
        L66:
            java.lang.String r3 = "SnsAd.FloatPageHelper"
            java.lang.String r4 = "the float view is null, is it attached??"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r4, r5)     // Catch: java.lang.Throwable -> L6e
        L6e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r2)     // Catch: java.lang.Throwable -> L71
        L71:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.D7(mx3.x0):void");
    }

    public final void E7(mx3.x0 x0Var) {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("initFloatWebView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (x0Var != null) {
            try {
                nx3.f fVar = x0Var.f307663c;
                if (fVar != null && (frameLayout = this.L2) != null) {
                    this.f156976j2 = FloatWebViewHelper.b(fVar, frameLayout);
                    getLifecycle().a(this.f156976j2);
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("initFloatWebView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void F7(mx3.x0 x0Var) {
        SnsMethodCalculate.markStartTimeMs("initGlobalBackgroundView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (x0Var == null || (TextUtils.isEmpty(x0Var.f307670j) && x0Var.f307672l == 0)) {
            SnsMethodCalculate.markEndTimeMs("initGlobalBackgroundView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        this.N2.setVisibility(0);
        this.N2.setScaleType(ImageView.ScaleType.FIT_XY);
        int i16 = x0Var.f307671k;
        if (i16 == 1) {
            this.N2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else if (i16 == 2) {
            this.N2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        this.N2.setBackgroundColor(x0Var.f307672l);
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "initGlobalBackgroundView, scaleMode=" + x0Var.f307671k + ", defColor=" + x0Var.f307672l + ", url=" + x0Var.f307670j, null);
        bv3.z.f(x0Var.f307670j, this.N2);
        SnsMethodCalculate.markEndTimeMs("initGlobalBackgroundView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:360:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x06a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G7() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.G7():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H7(mx3.x0 x0Var) {
        int intrinsicWidth;
        int intrinsicHeight;
        SnsMethodCalculate.markStartTimeMs("initToolBarVoiceBtn", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        js3.a aVar = x0Var.f307667g;
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("initToolBarVoiceBtn", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        this.A2 = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2(this, aVar, null, this.S);
        Drawable drawable = this.f156983n.getDrawable();
        String str = this.f156961e;
        if (drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(str, "initToolBarVoiceBtn() get drawable wh error!", null);
            intrinsicWidth = 102;
            intrinsicHeight = 102;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "initToolBarVoiceBtn() moreBtnHeight = " + intrinsicHeight + " , moreBtnWidth = " + intrinsicWidth, null);
        final ImageView imageView = (ImageView) findViewById(R.id.n5_);
        imageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams.height = intrinsicHeight;
            layoutParams.width = intrinsicWidth;
            ((FrameLayout.LayoutParams) layoutParams).rightMargin = intrinsicWidth + is4.a.b(getContext(), 12);
        }
        final com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
        d2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("initComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        d2Var.A = new nt0.i();
        final Context context = d2Var.f155402s;
        final androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar == null) {
            SnsMethodCalculate.markEndTimeMs("initComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        } else {
            if (d2Var.O()) {
                imageView.setImageDrawable(is4.a.i(context, R.raw.icon_volume_on));
            } else {
                imageView.setImageDrawable(is4.a.i(context, R.raw.icon_volume_off));
            }
            imageView.setOnClickListener(new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.b2(d2Var, imageView, context));
            String strA = yt0.c.a("sns_ad_landing_page_ui", v93.h.a());
            kotlin.jvm.internal.o.f(strA, "createAudioPlayer(...)");
            d2Var.f155406w = strA;
            String str2 = "snsvoice  create mBgmVoiceAudioPlayerId = [" + d2Var.f155406w + ']';
            String str3 = d2Var.H;
            com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
            if (d2Var.O()) {
                yt0.b bVar = new yt0.b();
                bVar.f439313a = d2Var.f155406w;
                try {
                    js3.a aVar2 = d2Var.f155403t;
                    String str4 = aVar2 != null ? aVar2.F : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    bVar.f439314b = str4;
                    bVar.f439320h = false;
                    bVar.f439319g = true;
                    yt0.c.g(bVar);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(str3, "snsvoice initToolBarVoiceBtn() called", e16);
                }
            } else {
                d2Var.f155409z = true;
            }
            IListener<AudioPlayerEvent> iListener = new IListener<AudioPlayerEvent>(yVar) { // from class: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2
                {
                    this.__eventId = 1218151603;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    String str5;
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                    AudioPlayerEvent event = (AudioPlayerEvent) iEvent;
                    SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                    kotlin.jvm.internal.o.g(event, "event");
                    d2 d2Var2 = d2Var;
                    dl.g0 g0Var = event.f51336g;
                    if (g0Var != null) {
                        try {
                            str5 = g0Var.f212879c;
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.e(d2Var2.P(), "voice event error", th6);
                        }
                        if (str5 == null) {
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                        } else if (kotlin.jvm.internal.o.b(str5, d2.N(d2Var2))) {
                            com.tencent.mm.sdk.platformtools.m2.j(d2Var2.P(), "mAudioPlayerEventListener  event = [" + g0Var.f212877a + ']', null);
                            int i16 = g0Var.f212877a;
                            if (i16 == 4) {
                                SnsMethodCalculate.markStartTimeMs("access$setPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                d2Var2.f155408y = false;
                                SnsMethodCalculate.markEndTimeMs("access$setPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                SnsMethodCalculate.markStartTimeMs("access$setFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                d2Var2.f155407x = false;
                                SnsMethodCalculate.markEndTimeMs("access$setFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                SnsMethodCalculate.markStartTimeMs("access$setShouldPrepare$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                d2Var2.f155409z = true;
                                SnsMethodCalculate.markEndTimeMs("access$setShouldPrepare$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                imageView.setImageDrawable(is4.a.i(context, R.raw.icon_volume_off));
                                com.tencent.mm.sdk.platformtools.m2.e(d2Var2.P(), "snsvoice onError() called with: code = [" + g0Var.f212882f + "], msg = [" + g0Var.f212883g + ']', null);
                            } else if (i16 == 5) {
                                com.tencent.mm.sdk.platformtools.m2.j(d2Var2.P(), "completed", null);
                                SnsMethodCalculate.markStartTimeMs("access$getPlayCompletedCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                int i17 = d2Var2.D;
                                SnsMethodCalculate.markEndTimeMs("access$getPlayCompletedCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                SnsMethodCalculate.markStartTimeMs("access$setPlayCompletedCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                d2Var2.D = i17 + 1;
                                SnsMethodCalculate.markEndTimeMs("access$setPlayCompletedCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                try {
                                    SnsMethodCalculate.markStartTimeMs("getAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                    SnsMethodCalculate.markEndTimeMs("getAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                    js3.a aVar3 = d2Var2.f155403t;
                                    String str6 = aVar3 != null ? aVar3.F : null;
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    yt0.b bVar2 = new yt0.b();
                                    bVar2.f439313a = d2.N(d2Var2);
                                    bVar2.f439314b = str6;
                                    bVar2.f439320h = false;
                                    bVar2.f439319g = true;
                                    yt0.c.g(bVar2);
                                } catch (Exception e17) {
                                    com.tencent.mm.sdk.platformtools.m2.e(d2Var2.P(), "snsvoice initToolBarVoiceBtn() called", e17);
                                }
                            } else if (i16 == 7) {
                                com.tencent.mm.sdk.platformtools.m2.j(d2Var2.P(), "snsvoice onPrepared() called with: id = [" + g0Var.f212879c + ']', null);
                                d2Var2.P();
                                SnsMethodCalculate.markStartTimeMs("access$isPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                boolean z16 = d2Var2.f155408y;
                                SnsMethodCalculate.markEndTimeMs("access$isPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                if (z16) {
                                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                                } else {
                                    int i18 = (int) g0Var.f212878b;
                                    SnsMethodCalculate.markStartTimeMs("access$setMusicDuration$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                    d2Var2.F = i18;
                                    SnsMethodCalculate.markEndTimeMs("access$setMusicDuration$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                    try {
                                        SnsMethodCalculate.markStartTimeMs("access$setPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                        d2Var2.f155408y = true;
                                        SnsMethodCalculate.markEndTimeMs("access$setPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                        SnsMethodCalculate.markStartTimeMs("access$isFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                        boolean z17 = d2Var2.f155407x;
                                        SnsMethodCalculate.markEndTimeMs("access$isFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                        if (z17) {
                                            nt0.i iVarL = d2.L(d2Var2);
                                            if (iVarL != null) {
                                                SnsMethodCalculate.markStartTimeMs("access$getMAudioRespond$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                                nt0.g gVar = d2Var2.G;
                                                SnsMethodCalculate.markEndTimeMs("access$getMAudioRespond$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                                iVarL.c(gVar);
                                            }
                                            SnsMethodCalculate.markStartTimeMs("onResumePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                            d2Var2.f155405v.b();
                                            SnsMethodCalculate.markEndTimeMs("onResumePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                            SnsMethodCalculate.markStartTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                            int i19 = d2Var2.C;
                                            SnsMethodCalculate.markEndTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                            SnsMethodCalculate.markStartTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                            d2Var2.C = i19 + 1;
                                            SnsMethodCalculate.markEndTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                                        } else {
                                            nt0.i iVarL2 = d2.L(d2Var2);
                                            if (iVarL2 != null) {
                                                iVarL2.a();
                                            }
                                            yt0.c.e(d2.N(d2Var2));
                                        }
                                    } catch (Exception e18) {
                                        com.tencent.mm.sdk.platformtools.m2.e(d2Var2.P(), "snsvoice onPrepared() error", e18);
                                    }
                                }
                            }
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$2");
                    return false;
                }
            };
            d2Var.B = iListener;
            iListener.alive();
            if (d2Var.O()) {
                d2Var.f155407x = true;
            }
            SnsMethodCalculate.markEndTimeMs("initComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
        }
        SnsMethodCalculate.markEndTimeMs("initToolBarVoiceBtn", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K7() {
        /*
            r4 = this;
            java.lang.String r0 = "isHalfEggCardCanvas"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 r2 = r4.f156984n2
            if (r2 == 0) goto L1d
            r2.getClass()
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r3)
            boolean r2 = r2.T
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r3)
            if (r2 == 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.K7():boolean");
    }

    public boolean L7() {
        SnsMethodCalculate.markStartTimeMs("isHalfModeFloatLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
        if (e5Var != null) {
            SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            if (e5Var.f155428t != null) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var2 = this.f157019y2;
                e5Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
                SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
                boolean z16 = e5Var2.f155428t.f315133p == 2;
                SnsMethodCalculate.markEndTimeMs("isHalfModeFloatLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return z16;
            }
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
        if (yVar == null) {
            SnsMethodCalculate.markEndTimeMs("isHalfModeFloatLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return false;
        }
        boolean zX = yVar.X();
        SnsMethodCalculate.markEndTimeMs("isHalfModeFloatLayout", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return zX;
    }

    public boolean M7() {
        SnsMethodCalculate.markStartTimeMs("isKeyboardShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = this.X1;
        SnsMethodCalculate.markEndTimeMs("isKeyboardShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public boolean N7() {
        SnsMethodCalculate.markStartTimeMs("isMMLandingPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("isMMLandingPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return false;
    }

    public boolean O7() {
        SnsMethodCalculate.markStartTimeMs("isNeedAlphaBackground", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        Intent intent = getIntent();
        String str = this.f156961e;
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("sns_landing_pages_is_from_jspi", false);
            int intExtra = intent.getIntExtra("sns_landig_pages_from_source", 0);
            boolean z16 = intExtra == 24;
            boolean booleanExtra2 = intent.getBooleanExtra("sns_landing_pages_need_alpha_bkg", false);
            boolean booleanExtra3 = intent.getBooleanExtra("sns_landing_page_open_from_half_screen_mode", false);
            com.tencent.mm.sdk.platformtools.m2.j(str, "isNeedAlphaBackground, isFromJsapi=" + booleanExtra + ", openSource=" + intExtra + ", isFromLivingRoom=" + z16 + ", isNeedAlphaAnim=" + booleanExtra2 + ", isOpenFromHalfScreenMode=" + booleanExtra3, null);
            if ((booleanExtra || z16 || booleanExtra3) && !booleanExtra2) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "isNeedAlphaBackground, false", null);
                SnsMethodCalculate.markEndTimeMs("isNeedAlphaBackground", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "isNeedAlphaBackground, true", null);
        SnsMethodCalculate.markEndTimeMs("isNeedAlphaBackground", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return true;
    }

    public void R7() {
        String str = this.f156961e;
        SnsMethodCalculate.markStartTimeMs("jumpNextPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            boolean zV7 = v7();
            com.tencent.mm.sdk.platformtools.m2.j(str, "jumpNextPage, hasNextPage=" + zV7, null);
            if (zV7) {
                AdlandingDummyViewPager adlandingDummyViewPager = this.A1;
                adlandingDummyViewPager.A(adlandingDummyViewPager.getCurrentItem() + 1, true);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "jumpNextPage exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpNextPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void S7() {
        SnsMethodCalculate.markStartTimeMs("loadFirstPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        g8();
        tx3.r rVar = (tx3.r) this.A1.getAdapter();
        if (rVar == null) {
            rVar = new tx3.r(getSupportFragmentManager(), new ArrayList());
            this.A1.setAdapter(rVar);
        }
        ArrayList arrayList = (ArrayList) o7();
        if (arrayList.size() > 0) {
            mx3.g0 g0Var = (mx3.g0) arrayList.get(0);
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "loadFirstPage load id %s", Integer.valueOf(g0Var.f307534f));
            HashMap map = (HashMap) this.f156954a3;
            ContentFragment contentFragment = (ContentFragment) map.get(Integer.valueOf(g0Var.f307534f));
            if (contentFragment == null) {
                HashMap map2 = new HashMap();
                map2.put(WxaLiteAppInfo.KEY_PAGE_INFO, g0Var);
                map2.put("pageCount", Integer.valueOf(arrayList.size()));
                map2.put("viewPager", this.A1);
                map2.put("pageDownIconInfo", this.B1);
                Boolean bool = Boolean.TRUE;
                map2.put("is_first_show_page", bool);
                if (arrayList.size() == 1) {
                    map2.put("is_last_shown_page", bool);
                }
                map2.put("needEnterAnimation", Boolean.valueOf(this.f157009w));
                SnsMethodCalculate.markStartTimeMs("canShowDownArrow", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                boolean z16 = (this.C1 & 8) == 0;
                SnsMethodCalculate.markEndTimeMs("canShowDownArrow", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                map2.put("needDirectionAnimation", Boolean.valueOf(z16));
                map2.put("groupListCompShowIndex", Integer.valueOf(this.f157001t1));
                ContentFragment contentFragment2 = new ContentFragment();
                SnsMethodCalculate.markStartTimeMs("putParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                contentFragment2.E = map2;
                SnsMethodCalculate.markEndTimeMs("putParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                tx3.p pVar = this.S2;
                SnsMethodCalculate.markStartTimeMs("setLifecycleLsn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                contentFragment2.A = pVar;
                SnsMethodCalculate.markEndTimeMs("setLifecycleLsn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                map.put(Integer.valueOf(g0Var.f307534f), contentFragment2);
                contentFragment = contentFragment2;
            } else {
                SnsMethodCalculate.markStartTimeMs("setPageInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                if (contentFragment.B != g0Var) {
                    contentFragment.B = g0Var;
                    contentFragment.U(g0Var);
                    contentFragment.b0();
                }
                SnsMethodCalculate.markEndTimeMs("setPageInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            }
            rVar.b(contentFragment, 0);
            rVar.notifyDataSetChanged();
            this.A1.setOffscreenPageLimit(arrayList.size());
        }
        SnsMethodCalculate.markEndTimeMs("loadFirstPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void T7() {
        SnsMethodCalculate.markStartTimeMs("loadLandingPages", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        g8();
        tx3.r rVar = (tx3.r) this.A1.getAdapter();
        if (rVar == null) {
            rVar = new tx3.r(getSupportFragmentManager(), new ArrayList());
            this.A1.setAdapter(rVar);
        }
        List listO7 = o7();
        int i16 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listO7;
            if (i16 >= arrayList.size()) {
                rVar.notifyDataSetChanged();
                this.A1.setOffscreenPageLimit(arrayList.size());
                SnsMethodCalculate.markEndTimeMs("loadLandingPages", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return;
            }
            mx3.g0 g0Var = (mx3.g0) this.f156970h.get(i16);
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "loadLandingPages load id %s", Integer.valueOf(g0Var.f307534f));
            HashMap map = (HashMap) this.f156954a3;
            ContentFragment contentFragment = (ContentFragment) map.get(Integer.valueOf(g0Var.f307534f));
            if (contentFragment == null) {
                HashMap map2 = new HashMap();
                map2.put(WxaLiteAppInfo.KEY_PAGE_INFO, g0Var);
                map2.put("pageCount", Integer.valueOf(arrayList.size()));
                map2.put("viewPager", this.A1);
                map2.put("pageDownIconInfo", this.B1);
                map2.put("is_first_show_page", Boolean.valueOf(i16 == 0));
                map2.put("is_last_shown_page", Boolean.valueOf(i16 == arrayList.size() - 1));
                map2.put("needEnterAnimation", Boolean.valueOf(this.f157009w));
                SnsMethodCalculate.markStartTimeMs("canShowDownArrow", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                boolean z16 = (this.C1 & 8) == 0;
                SnsMethodCalculate.markEndTimeMs("canShowDownArrow", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                map2.put("needDirectionAnimation", Boolean.valueOf(z16));
                map2.put("groupListCompShowIndex", Integer.valueOf(i16 == 0 ? this.f157001t1 : 0));
                ContentFragment contentFragment2 = new ContentFragment();
                SnsMethodCalculate.markStartTimeMs("putParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                contentFragment2.E = map2;
                SnsMethodCalculate.markEndTimeMs("putParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                if (i16 == 0) {
                    tx3.p pVar = this.S2;
                    SnsMethodCalculate.markStartTimeMs("setLifecycleLsn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                    contentFragment2.A = pVar;
                    SnsMethodCalculate.markEndTimeMs("setLifecycleLsn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                }
                map.put(Integer.valueOf(g0Var.f307534f), contentFragment2);
                contentFragment = contentFragment2;
            } else {
                SnsMethodCalculate.markStartTimeMs("setPageInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                if (contentFragment.B != g0Var) {
                    contentFragment.B = g0Var;
                    contentFragment.U(g0Var);
                    contentFragment.b0();
                }
                SnsMethodCalculate.markEndTimeMs("setPageInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            }
            rVar.b(contentFragment, i16);
            i16++;
        }
    }

    public void U7() {
        SnsMethodCalculate.markStartTimeMs("onMoreBtnClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (this.f156983n.getVisibility() != 0) {
            SnsMethodCalculate.markEndTimeMs("onMoreBtnClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        y7();
        X7();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        this.f156978k2 = i1Var;
        i1Var.f198461i = new hb(this);
        i1Var.O1 = true;
        i1Var.f198469q = new ib(this);
        hideVKB();
        this.f156978k2.u();
        SnsMethodCalculate.markEndTimeMs("onMoreBtnClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void V7(Context context, String str, String str2, int i16, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("openUxCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        Intent intent = new Intent();
        intent.putExtra("sns_landig_pages_from_source", i17);
        int i18 = this.K;
        if (i18 == 0) {
            i18 = this.f156952J;
        }
        intent.putExtra("sns_landig_pages_origin_from_source", i18);
        intent.putExtra("sns_landing_pages_canvasid", str);
        intent.putExtra("sns_landing_pages_canvas_ext", str2);
        intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
        intent.putExtra("sns_landing_pages_no_store", i16);
        Activity activity = (Activity) context;
        String stringExtra = activity.getIntent().getStringExtra("sns_landing_pages_sessionId");
        String stringExtra2 = activity.getIntent().getStringExtra("sns_landing_pages_ad_buffer");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sessionId", strValueOf);
                jSONObject.put("cid", "");
                jSONObject.put("adBuffer", com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2) ? "" : stringExtra2);
                jSONObject.put("preSessionId", stringExtra);
            } catch (Exception unused) {
            }
            intent.putExtra("sns_landing_pages_search_extra", jSONObject.toString());
            intent.putExtra("sns_landing_pages_sessionId", strValueOf);
            intent.putExtra("sns_landing_pages_ad_buffer", stringExtra2);
        }
        oq4.l.j(context, "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("openUxCanvas", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void W7() {
        Map map;
        boolean zY;
        SnsMethodCalculate.markStartTimeMs("pageLoaded", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        this.f157022z2.setValue(2);
        LinkedList linkedList = this.f156970h;
        if (linkedList == null) {
            SnsMethodCalculate.markEndTimeMs("pageLoaded", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f156954a3;
            if (!zHasNext) {
                break;
            }
            ContentFragment contentFragment = (ContentFragment) ((HashMap) map).get(Integer.valueOf(((mx3.g0) it.next()).f307534f));
            if (contentFragment != null) {
                SnsMethodCalculate.markStartTimeMs("setMainPageLoaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                SnsMethodCalculate.markStartTimeMs("toggleFloatBarView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIZ = contentFragment.Z();
                if (snsAdNativeLandingPagesUIZ != null) {
                    snsAdNativeLandingPagesUIZ.m8(0L);
                }
                SnsMethodCalculate.markEndTimeMs("toggleFloatBarView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                SnsMethodCalculate.markEndTimeMs("setMainPageLoaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            }
        }
        ContentFragment contentFragment2 = (ContentFragment) ((HashMap) map).get(Integer.valueOf(((mx3.g0) this.f156970h.getFirst()).f307534f));
        SnsMethodCalculate.markStartTimeMs("startPageArrowViewAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markStartTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
        if (yVar != null) {
            zY = yVar.Y();
            SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("isFloatBarShowing", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            zY = false;
        }
        if (!zY) {
            contentFragment2.e0();
        }
        SnsMethodCalculate.markEndTimeMs("startPageArrowViewAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("pageLoaded", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final boolean X6() {
        SnsMethodCalculate.markStartTimeMs("canShowRightBarTitle", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = (com.tencent.mm.sdk.platformtools.x8.K0(this.G) || com.tencent.mm.sdk.platformtools.x8.K0(this.H)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("canShowRightBarTitle", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    public final void X7() {
        SnsMethodCalculate.markStartTimeMs("refreshAuthStatus", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("sns_ad_landing_page_key");
        if (r4VarH != null) {
            this.E2 = r4VarH.getBoolean("canAutoFillData", false);
            this.F2 = r4VarH.getBoolean("canRequestLBS", false);
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "mmkv read canAutoFillData = " + this.E2 + " canRequestLBS =" + this.F2, null);
        }
        SnsMethodCalculate.markEndTimeMs("refreshAuthStatus", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final boolean Y6() {
        SnsMethodCalculate.markStartTimeMs("canShowRightBarTitleInActionSheet", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = (this.C1 & 16) == 0;
        SnsMethodCalculate.markEndTimeMs("canShowRightBarTitleInActionSheet", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y7() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.Y7():void");
    }

    public final void Z6() {
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("checkInflateFloatBottomContainer", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (this.J2 == null && (viewStub = (ViewStub) findViewById(R.id.g8u)) != null) {
            this.J2 = (FrameLayout) viewStub.inflate();
        }
        SnsMethodCalculate.markEndTimeMs("checkInflateFloatBottomContainer", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void Z7() throws JSONException, UnsupportedEncodingException {
        long jE0;
        String strEncode;
        List listA;
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (this.X2) {
            SnsMethodCalculate.markStartTimeMs("isFilterReport", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            boolean z16 = pw3.l0.l0(iw1.d0.clicfg_ad_landingpage_filter_report, 1) > 0;
            SnsMethodCalculate.markEndTimeMs("isFilterReport", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "report again, return, hash=" + hashCode(), null);
                pw3.p.a("SnsAdNativeLandingPagesUI 13387KV", "report again " + this.f156952J, 10);
                SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, "report again, hash=" + hashCode(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 11);
        }
        this.X2 = true;
        List<com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2> listN7 = n7();
        Iterator it = ((HashMap) this.T1).values().iterator();
        while (it.hasNext()) {
            listN7.addAll(((SnsAdLandingPageFloatView) it.next()).getAllComp());
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
        if (yVar != null) {
            listN7.add(yVar);
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar2 = this.V1;
            yVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getBtnComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.o2 o2Var = yVar2.B;
            SnsMethodCalculate.markEndTimeMs("getBtnComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
            if (o2Var != null) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar3 = this.V1;
                yVar3.getClass();
                SnsMethodCalculate.markStartTimeMs("adJustBtnClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.o2 o2Var2 = yVar3.B;
                if (o2Var2 != null) {
                    o2Var2.P(o2Var2.O() - yVar3.D);
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "btn kv, clickCount=" + yVar3.B.O() + ", stayTime=" + yVar3.B.u(), null);
                }
                SnsMethodCalculate.markEndTimeMs("adJustBtnClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                listN7.add(o2Var);
            }
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
        if (e5Var != null) {
            listN7.add(e5Var);
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var2 = this.f157019y2;
            e5Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("getBtnCompList", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            List list = e5Var2.A;
            SnsMethodCalculate.markEndTimeMs("getBtnCompList", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            listN7.addAll(list);
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
        if (d2Var != null) {
            listN7.add(d2Var);
        }
        us3.a aVar = this.U1;
        if (aVar != null) {
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAllComponents", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
            try {
                listA = aVar.a();
                SnsMethodCalculate.markEndTimeMs("getAllComponents", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("getAllComponents", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperManager");
                listA = null;
            }
            if (bv3.b0.e(listA)) {
                listN7.addAll(listA);
            }
        }
        long jCurrentTimeMillis = this.U + (System.currentTimeMillis() - this.T);
        this.U = jCurrentTimeMillis;
        mx3.g1 g1Var = this.f156979l1;
        g1Var.f307546i = (int) jCurrentTimeMillis;
        g1Var.f307545h = listN7.size();
        if (!TextUtils.isEmpty(this.X)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "13387 report, use updatedUxInfo", null);
            this.f156979l1.f307539b = this.X;
        }
        this.f156979l1.a("adAntiAbuseState=" + (this.I2 ? 1 : 0));
        this.f156979l1.a("pageId=" + this.f157011w2);
        mx3.g1 g1Var2 = this.f156979l1;
        String str = N7() ? "1" : "0";
        g1Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("appendExtra2", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPagesReportInfo", "appendExtra2, key=isMMLandingPage, value=".concat(str), null);
        if (!TextUtils.isEmpty("isMMLandingPage")) {
            try {
                JSONObject jSONObject = TextUtils.isEmpty(g1Var2.f307554q) ? new JSONObject() : new JSONObject(g1Var2.f307554q);
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                jSONObject.put("isMMLandingPage", str);
                g1Var2.f307554q = jSONObject.toString();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPagesReportInfo", "appendExtra2, exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("appendExtra2", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        mx3.g1 g1Var3 = this.f156979l1;
        g1Var3.getClass();
        SnsMethodCalculate.markStartTimeMs("genComponentStatStr", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        for (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var : listN7) {
            if (!a2Var.m().f315141x) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = g1Var3.f307558u;
                if (!a2Var.A(jSONArray) && a2Var.B(jSONObject2)) {
                    jSONArray.put(jSONObject2);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("genComponentStatStr", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        String str2 = this.f156961e;
        mx3.g1 g1Var4 = this.f156979l1;
        g1Var4.getClass();
        SnsMethodCalculate.markStartTimeMs("getComponentStatData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        JSONArray jSONArray2 = g1Var4.f307558u;
        SnsMethodCalculate.markEndTimeMs("getComponentStatData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        com.tencent.mm.sdk.platformtools.m2.j(str2, "landingPage report json %s", jSONArray2);
        mx3.g1 g1Var5 = this.f156979l1;
        g1Var5.getClass();
        SnsMethodCalculate.markStartTimeMs("genStatString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        String string = g1Var5.f307558u.toString();
        g1Var5.f307550m = string;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            try {
                g1Var5.f307550m = URLEncoder.encode(g1Var5.f307550m, com.tencent.mapsdk.internal.rv.f32703b);
            } catch (UnsupportedEncodingException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPagesReportInfo", "not support encode " + e17.toString(), null);
            }
        }
        try {
            jE0 = pw3.x0.E0(g1Var5.f307538a);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesReportInfo", "", e18);
            jE0 = 0;
        }
        if (TextUtils.isEmpty(g1Var5.f307554q)) {
            strEncode = "";
        } else {
            try {
                strEncode = URLEncoder.encode(g1Var5.f307554q, com.tencent.mapsdk.internal.rv.f32703b);
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPagesReportInfo", "extra2 encode exp=" + e19.toString(), null);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(pw3.x0.t0(jE0));
        sb6.append(",");
        sb6.append(g1Var5.f307539b);
        sb6.append(",");
        sb6.append(g1Var5.f307540c);
        sb6.append(",");
        sb6.append(g1Var5.f307541d);
        sb6.append(",");
        sb6.append(g1Var5.f307542e);
        sb6.append(",0,0,");
        sb6.append(g1Var5.f307543f);
        sb6.append(",");
        sb6.append(g1Var5.f307544g);
        sb6.append(",");
        sb6.append(g1Var5.f307545h);
        sb6.append(",");
        sb6.append(g1Var5.f307546i);
        sb6.append(",");
        sb6.append(g1Var5.f307547j);
        sb6.append(",");
        sb6.append(g1Var5.f307548k);
        sb6.append(",");
        sb6.append(g1Var5.f307549l);
        sb6.append(",");
        sb6.append(g1Var5.f307550m);
        sb6.append(",");
        sb6.append(g1Var5.f307557t);
        sb6.append(",");
        sb6.append(g1Var5.f307551n);
        sb6.append(",");
        String str3 = g1Var5.f307552o;
        sb6.append(str3 != null ? str3 : "");
        sb6.append(",");
        sb6.append(g1Var5.f307553p);
        sb6.append(",");
        sb6.append(g1Var5.f307555r);
        sb6.append(",");
        sb6.append(g1Var5.f307556s);
        sb6.append(",");
        sb6.append(strEncode);
        String string2 = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("genStatString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesReportInfo");
        try {
            if (this.f157007v1 == 2) {
                AdLandingPagesProxy.getInstance().doCgiReportCanvasBrowseInfo(15041, string2);
                com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "post cgi stat 15041 data: " + string2, null);
            } else if (AdLandingPagesProxy.getInstance().isRecExpAd(this.f156979l1.f307538a)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(14650, string2);
                com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "post kv stat 14650 data: " + string2, null);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(13387, string2);
                com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "post kv stat 13387, size:" + string2.length() + ", hash=" + hashCode() + ", data: " + string2, null);
            }
            ss3.f fVar = this.f157005u2;
            fVar.a();
            fVar.b();
            ss3.d dVar = new ss3.d();
            dVar.a(listN7, this.W);
            SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder");
            ((rd5.t0) rd5.t0.f344539d).g(new ss3.c(dVar));
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, "report exp=" + th6.toString(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, 12);
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void a7() {
        SnsMethodCalculate.markStartTimeMs("checkUpdateUxinfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean zP7 = P7(this.f156952J);
        String str = this.f156961e;
        if (!zP7 || TextUtils.isEmpty(this.W)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkUpdateUxinfo, no need, uxInfo=" + this.W, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "doUpdateUxInfoScene, uxInfo=" + this.W + ", source=" + this.f156952J, null);
            AdLandingPagesProxy.getInstance().doUpdateUxInfoScene(this.W, this.f156952J, new cb(this));
            SnsMethodCalculate.markStartTimeMs("checkPreloadScanRes", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            try {
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkPreloadScanRes, uxinfo=" + this.W, null);
                nr3.q5.b(com.tencent.mm.plugin.sns.storage.h.a(this.M1, ".adxml.adScanInfo"), this.W);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "checkPreloadScanRes exp=" + e16.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("checkPreloadScanRes", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("checkUpdateUxinfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void a8() {
        SnsMethodCalculate.markStartTimeMs("reportEnter", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (this.f156989p1 != 2) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[7];
            mx3.g1 g1Var = this.f156979l1;
            objArr[0] = pw3.x0.t0(pw3.x0.E0(g1Var.f307538a));
            String str = this.W;
            if (str == null) {
                str = "";
            }
            objArr[1] = str;
            objArr[2] = Integer.valueOf(g1Var.f307540c);
            objArr[3] = Integer.valueOf(g1Var.f307542e);
            objArr[4] = Long.valueOf(this.V);
            objArr[5] = Integer.valueOf(this.K);
            objArr[6] = g1Var.f307556s;
            g0Var.c(14655, objArr);
        }
        if (pt3.a.c(this.f156952J)) {
            if (this.f157006v == null) {
                pt3.a.d(this.f157002t2, 8);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, "OpenSdkAdHelper, skip adOpenSucc report, for re open", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportEnter", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void b7() {
        SnsMethodCalculate.markStartTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        for (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var : q7().W()) {
            if (a2Var instanceof nx3.b) {
                ((nx3.b) a2Var).N();
                a2Var.z();
            } else if (a2Var instanceof AdLandingHBCardComponent) {
                ((AdLandingHBCardComponent) a2Var).X();
            } else if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
                c7((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var, 0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void b8() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportOriginalExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "reportOriginalExposure viewId = " + this.f156955b2 + ", commInfo = " + this.f156957c2 + ", uxInfo = " + this.W + ", exposureType = 0", null);
        this.f156962e2 = true;
        e7(this.f156955b2, this.f156957c2, this.W, 0);
        SnsMethodCalculate.markEndTimeMs("reportOriginalExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void c7(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a aVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (!AdLandingGeneralVideoWrapper.t()) {
            SnsMethodCalculate.markEndTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        if (i16 > 100) {
            SnsMethodCalculate.markEndTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        List<com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2> listL = aVar.L();
        if (bv3.b0.b(listL)) {
            SnsMethodCalculate.markEndTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        for (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var : listL) {
            if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
                i16++;
                c7((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var, i16);
            } else if (a2Var instanceof nx3.b) {
                ((nx3.b) a2Var).N();
                a2Var.z();
            } else if (a2Var instanceof AdLandingHBCardComponent) {
                ((AdLandingHBCardComponent) a2Var).X();
            }
        }
        SnsMethodCalculate.markEndTimeMs("closeCurPageVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void c8() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportValidExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "reportValidExposure viewId = " + this.f156955b2 + ", commInfo = " + this.f156957c2 + ", uxInfo = " + this.W + ", exposureType = 1", null);
        this.f156965f2 = true;
        e7(this.f156955b2, this.f156957c2, this.W, 1);
        SnsMethodCalculate.markEndTimeMs("reportValidExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean convertActivityFromTranslucent() {
        SnsMethodCalculate.markStartTimeMs("convertActivityFromTranslucent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (O7()) {
            SnsMethodCalculate.markEndTimeMs("convertActivityFromTranslucent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("convertActivityFromTranslucent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return true;
    }

    public final void d7() {
        SnsMethodCalculate.markStartTimeMs("doBackToThirdApp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String strA = pt3.a.a(this.f157002t2);
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "doBackToThirdApp, appId=" + strA, null);
        if (!TextUtils.isEmpty(strA)) {
            AdLandingPagesProxy.getInstance().launchBackApp(strA);
        }
        SnsMethodCalculate.markEndTimeMs("doBackToThirdApp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void d8() {
        SnsMethodCalculate.markStartTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "runExitAnimation, hash=" + hashCode(), null);
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = this.f156984n2;
            if (i0Var != null) {
                i0Var.H();
            }
            this.f157022z2.setValue(3);
            for (SnsAdLandingPageFloatView snsAdLandingPageFloatView : ((HashMap) this.T1).values()) {
                snsAdLandingPageFloatView.g();
                snsAdLandingPageFloatView.setVisibility(8);
            }
            hideVKB();
            y7();
            i7();
            Z7();
            this.f156992q1 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f156961e, e16, "play exit animation error", new Object[0]);
            finish();
        }
        if (this.f157016y) {
            b7();
            k7();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
            if (yVar == null || !yVar.W()) {
                x7(false, 0L);
            } else {
                this.V1.P();
            }
            rs3.f fVar = this.C;
            if (fVar != null) {
                SnsMethodCalculate.markStartTimeMs("runExitAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
                fVar.f349208b.d();
                SnsMethodCalculate.markEndTimeMs("runExitAnim", "com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.AdHalfScreenLandingPageHelper");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, "AdHalfScreenLandingPageHelper==null", null);
            }
            SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        View view = this.G1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI", "runExitAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI", "runExitAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var2 = this.f156984n2;
        if (i0Var2 != null) {
            SnsMethodCalculate.markStartTimeMs("isShowSimpleShakeAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            boolean z16 = i0Var2.f153387k;
            SnsMethodCalculate.markEndTimeMs("isShowSimpleShakeAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            if (z16 && I7(this.f156952J)) {
                this.f157009w = false;
            }
        }
        if (!this.f157009w) {
            finish();
            SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        if (this.Q1) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "is playing animation", null);
            SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "run exit animation, %s", Boolean.valueOf(this.f157009w));
        this.Q1 = true;
        if (isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setEnableGesture(false);
        }
        b7();
        k7();
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var3 = this.f156984n2;
        if (i0Var3 != null && i0Var3.I(new sb(this))) {
            SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        } else {
            com.tencent.mm.sdk.platformtools.x3.i(new tb(this), 30L);
            SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
    }

    public void e8() {
        SnsMethodCalculate.markStartTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "setFullScreen", null);
        if (this.f157016y) {
            rs3.f.d(this);
        } else if (this.O2) {
            SnsMethodCalculate.markStartTimeMs("setFullScreenIncludeCutOut", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "setFullScreenIncludeCutOut", null);
            getWindow().getDecorView().setSystemUiVisibility((getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0 ? 13826 : 5634);
            getWindow().setStatusBarColor(0);
            SnsMethodCalculate.markEndTimeMs("setFullScreenIncludeCutOut", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        } else {
            SnsMethodCalculate.markStartTimeMs("setFullScreenExcludeCutOut", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            boolean zU = com.tencent.mm.ui.oj.u(this, false);
            com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "setFullScreenExcludeCutout, hasCut=" + zU, null);
            getWindow().getDecorView().setSystemUiVisibility((!zU ? 1542 : 514) | 4096);
            SnsMethodCalculate.markEndTimeMs("setFullScreenExcludeCutOut", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        }
        SnsMethodCalculate.markEndTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void f7(di5.l lVar) {
        mx3.a aVar;
        long jE0;
        String strOpenForAd;
        String str = this.f156961e;
        SnsMethodCalculate.markStartTimeMs("doRequestDynamicCanvasXmlAndTransmit", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            aVar = new mx3.a();
            aVar.f307504d = true;
            jE0 = pw3.x0.E0(this.f157011w2);
            com.tencent.mm.sdk.platformtools.m2.j(str, "doRequestDynamicCanvasXml, pageId is " + this.f157011w2 + ", pageIdParam is " + jE0 + ", source is " + this.f156952J + ", uxInfo is " + this.W + ", canvasDynamicInfo is " + this.G2 + ", adCanvasParams is " + aVar, null);
            strOpenForAd = AdLandingPagesProxy.getInstance().openForAd(jE0, 0, 0, 0, this.f156952J, this.W, this.G2, aVar);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "doRequestDynamicCanvasXml, exp is " + th6, null);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOpenForAd)) {
            h8(getString(R.string.j7w));
            AdLandingPagesProxy.getInstance().requestAdCanvasXmlFromNet(jE0, 0, 0, this.f156952J, this.W, this.G2, aVar, new wb(this, jE0, lVar));
            SnsMethodCalculate.markEndTimeMs("doRequestDynamicCanvasXmlAndTransmit", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "doRequestDynamicCanvasXml, canvasPageXml is existed", null);
            if (lVar != null) {
                lVar.invoke(strOpenForAd);
            }
            SnsMethodCalculate.markEndTimeMs("doRequestDynamicCanvasXmlAndTransmit", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
    }

    public final void f8(String str, String str2, String str3, String str4, String str5, String str6) {
        SnsMethodCalculate.markStartTimeMs("shareGiveHbCardInternal", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String strL7 = l7(new y7(str, str2, false, false));
        if (!TextUtils.isEmpty(str3)) {
            strL7 = strL7.replace("<adCanvasInfo>", "<adCanvasInfo>" + str3);
        }
        String str7 = strL7;
        SnsMethodCalculate.markStartTimeMs("doTransimtForHBCard", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        mx3.g1 g1Var = this.f156979l1;
        g1Var.f307548k++;
        String strM7 = m7();
        String strB = pw3.x0.b(this.P, this.W);
        if (!strB.contains("isInteractiveCanvas") && (this.f156993q2 || str7.contains("isInteractiveCanvas"))) {
            strB = pw3.x0.d(strB, "isInteractiveCanvas", "1");
        }
        String str8 = strB;
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "doTransimtForHBCard, shareUrl=" + str8, null);
        AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
        String str9 = this.W;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str10 = str9 == null ? "" : str9;
        String str11 = g1Var.f307556s;
        adLandingPagesProxy.doTransimt(this, str7, str4, str6, str5, str8, strM7, str10, str11 == null ? "" : str11);
        SnsMethodCalculate.markEndTimeMs("doTransimtForHBCard", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("shareGiveHbCardInternal", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.finish();
        if (pt3.a.c(this.f156952J)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1667, 15);
        }
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void g7(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("doShareToChatInternal", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String strL7 = l7(new y7(str, str2, true, false));
        SnsMethodCalculate.markStartTimeMs("doTransimt", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str3 = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "doTransimt snsAdNativeLadingPagesUI", null);
        mx3.g1 g1Var = this.f156979l1;
        g1Var.f307548k++;
        String strM7 = m7();
        sc scVarS7 = s7();
        String strB = pw3.x0.b(this.P, this.W);
        if (!strB.contains("isInteractiveCanvas") && (this.f156993q2 || strL7.contains("isInteractiveCanvas"))) {
            strB = pw3.x0.d(strB, "isInteractiveCanvas", "1");
        }
        String str4 = strB;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "doTransimt, shareUrl=" + str4, null);
        if (scVarS7 != null) {
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
            String str5 = scVarS7.f160545a;
            String strT7 = t7(scVarS7.f160547c);
            String str6 = scVarS7.f160546b;
            String str7 = this.W;
            String str8 = str7 == null ? "" : str7;
            String str9 = g1Var.f307556s;
            adLandingPagesProxy.doTransimt(this, strL7, str5, strT7, str6, str4, strM7, str8, str9 == null ? "" : str9);
        } else {
            AdLandingPagesProxy adLandingPagesProxy2 = AdLandingPagesProxy.getInstance();
            String str10 = this.M;
            String strT72 = t7(this.L);
            String str11 = this.N;
            String str12 = this.W;
            if (str12 == null) {
                str12 = "";
            }
            String str13 = g1Var.f307556s;
            adLandingPagesProxy2.doTransimt(this, strL7, str10, strT72, str11, str4, strM7, str12, str13 == null ? "" : str13);
        }
        SnsMethodCalculate.markEndTimeMs("doTransimt", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("doShareToChatInternal", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void g8() {
        SnsMethodCalculate.markStartTimeMs("showDownloadAppLawInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        FrameLayout frameLayout = this.K2;
        if (frameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("showDownloadAppLawInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        if (this.M2 == null) {
            frameLayout.setVisibility(8);
        } else if (frameLayout.getChildCount() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "showDownloadAppLawInfoView, show downloadAppLawComp", null);
            this.K2.addView(this.M2.v());
            this.K2.setVisibility(0);
            this.M2.H();
            this.M2.G();
        }
        SnsMethodCalculate.markEndTimeMs("showDownloadAppLawInfoView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        SnsMethodCalculate.markStartTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return R.layout.cq5;
    }

    public final void h7(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("doShareToTimelineInternal", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String strL7 = l7(new y7(str, str2, true, false));
        SnsMethodCalculate.markStartTimeMs("doShareToTimeline", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str3 = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "doShareToTimeline snsAdNativeLadingPagesUI", null);
        this.f156979l1.f307547j++;
        String str4 = this.P;
        sc scVarS7 = s7();
        if (str4 == null || str4.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e(str3, "doTimeline fail, link is null", null);
            SnsMethodCalculate.markEndTimeMs("doShareToTimeline", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        } else {
            String strB = pw3.x0.b(this.P, this.W);
            if (!strB.contains("isInteractiveCanvas") && (this.f156993q2 || strL7.contains("isInteractiveCanvas"))) {
                strB = pw3.x0.d(strB, "isInteractiveCanvas", "1");
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "doShareToTimeline, shareUrl=" + strB, null);
            int i16 = this.f156997s;
            com.tencent.mm.sdk.platformtools.m2.j(str3, "doTimeline, init intent", null);
            Intent intent = new Intent();
            intent.putExtra("Ksnsupload_width", i16);
            intent.putExtra("Ksnsupload_height", i16);
            intent.putExtra("Ksnsupload_link", strB);
            if (scVarS7 != null) {
                intent.putExtra("Ksnsupload_title", scVarS7.f160545a);
                intent.putExtra("Ksnsupload_imgurl", t7(scVarS7.f160547c));
            } else {
                intent.putExtra("Ksnsupload_title", this.M);
                intent.putExtra("Ksnsupload_imgurl", t7(this.L));
            }
            intent.putExtra("Ksnsupload_canvas_info", strL7);
            intent.putExtra("Ksnsupload_contentattribute", 0);
            intent.putExtra("Ksnsupload_source", 1);
            intent.putExtra("Ksnsupload_type", 1);
            String strM7 = m7();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strM7)) {
                intent.putExtra("key_snsad_statextstr", strM7);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str3, "doTimeline, start activity", null);
            intent.putExtra("need_result", true);
            int i17 = this.f156952J;
            String str5 = "sns_";
            if (i17 == 1 || i17 == 2 || i17 == 3 || i17 == 4 || i17 == 9 || i17 == 10 || i17 == 11) {
                str5 = "sns_" + this.Q;
            } else if (i17 == 5 || i17 == 6) {
                str5 = "msg_" + getIntent().getExtras().getLong("msg_id", -2147483648L);
            } else if (i17 == 7) {
                str5 = "fav_" + getIntent().getExtras().getString("sns_landing_favid");
            }
            String strA = nt0.k2.a(str5);
            nt0.k2.d().c(strA, true).i("prePublishId", str5);
            intent.putExtra("reportSessionId", strA);
            intent.putExtra("KSnsIsUploadAdLandingPage", true);
            oq4.l.o(getContext(), "sns", ".ui.SnsUploadUI", intent, 2001, false);
            SnsMethodCalculate.markEndTimeMs("doShareToTimeline", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("doShareToTimelineInternal", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void h8(String str) {
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        fs3.e eVar = this.f157015x2;
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        ((rd5.t0) rd5.t0.f344539d).B(new fs3.c(eVar, str));
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void i7() {
        SnsMethodCalculate.markStartTimeMs("endCompExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        tx3.r rVar = (tx3.r) this.A1.getAdapter();
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("endCompExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getAllFragment", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
        SnsMethodCalculate.markEndTimeMs("getAllFragment", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
        Iterator it = rVar.f368037i.iterator();
        while (it.hasNext()) {
            ContentFragment contentFragment = (ContentFragment) ((Fragment) it.next());
            contentFragment.getClass();
            SnsMethodCalculate.markStartTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            if (contentFragment.f156010f != null && contentFragment.getUserVisibleHint()) {
                contentFragment.f156010f.b();
            }
            SnsMethodCalculate.markEndTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
        if (yVar != null) {
            yVar.K();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
        if (e5Var != null) {
            e5Var.K();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
        if (d2Var != null) {
            d2Var.K();
        }
        SnsMethodCalculate.markEndTimeMs("endCompExposure", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void i8() {
        SnsMethodCalculate.markStartTimeMs("signFirstSightVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        List listN7 = n7();
        if (listN7 != null && listN7.size() > 0) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2) listN7.get(0);
            boolean z16 = a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.x7;
            String str = this.f156961e;
            if (z16) {
                ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.x7) a2Var).B1 = true;
                com.tencent.mm.sdk.platformtools.m2.j(str, "snsId = " + this.Q + ", adSightVideoSeekTime = " + this.f156990p2 + ", isFirstSightVideoComp = true", null);
            } else if (a2Var instanceof com.tencent.mm.plugin.sns.ad.landingpage.component.comp.e1) {
                ((com.tencent.mm.plugin.sns.ad.landingpage.component.comp.e1) a2Var).M = true;
                com.tencent.mm.sdk.platformtools.m2.j(str, "snsId = " + this.Q + ", adVideoSeekTime = " + this.f156990p2 + ", isFirstVideoComp = true", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("signFirstSightVideoComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.initView();
        this.F1 = (FrameLayout) findViewById(R.id.m7g);
        this.H1 = findViewById(R.id.cgz);
        this.A1 = (AdlandingDummyViewPager) findViewById(R.id.oxo);
        this.L2 = (FrameLayout) findViewById(R.id.p2a);
        this.G1 = findViewById(R.id.jgd);
        this.N2 = (ImageView) findViewById(R.id.r0y);
        String str = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "before, assistActivity", null);
        SnsMethodCalculate.markStartTimeMs("adjustLayoutForCutOut", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z17 = false;
        if (com.tencent.mm.ui.oj.u(getContext(), false)) {
            int iP = com.tencent.mm.ui.oj.p(this);
            if (this.f157016y) {
                View viewFindViewById = findViewById(R.id.gw6);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.topMargin = iP;
                viewFindViewById.setLayoutParams(layoutParams);
            } else if (this.O2) {
                this.G1.getLayoutParams().height += iP;
                this.G1.setPadding(0, iP, 0, 0);
                this.G1.setBackgroundResource(R.raw.sns_ad_native_landing_page_navigation_fullscreen);
            } else {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.F1.getLayoutParams();
                layoutParams2.height = this.K1 - iP;
                layoutParams2.topMargin = iP;
                this.F1.setLayoutParams(layoutParams2);
                this.B2.setValue(Integer.valueOf(layoutParams2.height));
                getController().q0(getResources().getColor(R.color.bk));
            }
            if (this.f157016y || !this.O2) {
                SnsMethodCalculate.markStartTimeMs("fixContentHeight", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                this.F1.addOnLayoutChangeListener(new ob(this, iP));
                SnsMethodCalculate.markEndTimeMs("fixContentHeight", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            }
            com.tencent.mm.sdk.platformtools.x3.i(new lb(this), 1500L);
        } else {
            com.tencent.mm.sdk.platformtools.x3.i(new nb(this), 1500L);
        }
        SnsMethodCalculate.markEndTimeMs("adjustLayoutForCutOut", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        this.f157003u = (ImageView) findViewById(R.id.ght);
        this.f156985o = (ImageView) findViewById(R.id.v3);
        this.f156981m = (ImageView) findViewById(R.id.n4m);
        TextView textView = (TextView) findViewById(R.id.n51);
        ImageView imageView = this.f156981m;
        View.OnClickListener onClickListener = this.f156975i3;
        imageView.setOnClickListener(onClickListener);
        textView.setOnClickListener(this.f156977j3);
        boolean zC = pt3.a.c(this.f156952J);
        if (zC && this.Z1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1667, 19);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "isFromOpenSdk=" + zC + ", forbidBackToBizApp=" + this.Z1, null);
        if (zC && !this.Z1) {
            textView.setVisibility(0);
            this.f156981m.setVisibility(8);
            this.f156980l2 = true;
            this.f157009w = false;
            String str2 = this.f157002t2;
            SnsMethodCalculate.markStartTimeMs("setBackViewText", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper");
            String strA = pt3.a.a(str2);
            com.tencent.mm.sdk.platformtools.m2.j("LandingPageOpenSdkBackHelper", "initBackLayout, extra=" + str2, null);
            if (TextUtils.isEmpty(strA)) {
                com.tencent.mm.sdk.platformtools.m2.e("LandingPageOpenSdkBackHelper", "appId is empty", null);
                SnsMethodCalculate.markEndTimeMs("setBackViewText", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper");
            } else {
                AdLandingPagesProxy.getInstance().getOpenSdkAppInfo(strA, new zs3.b(new WeakReference(textView), getString(R.string.j6c)));
                SnsMethodCalculate.markEndTimeMs("setBackViewText", "com.tencent.mm.plugin.sns.ad.landingpage.opensdk.LandingPageOpenSdkBackHelper");
            }
        } else if (!this.f157016y) {
            textView.setVisibility(8);
            this.f156981m.setVisibility(0);
        } else if (this.f156952J == 24 || this.K == 24) {
            ((ViewStub) findViewById(R.id.gwo)).inflate().setOnClickListener(onClickListener);
            View view = this.G1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ImageView imageView2 = (ImageView) findViewById(R.id.gwf);
            imageView2.setImageResource(R.drawable.bur);
            imageView2.setOnClickListener(onClickListener);
            View view2 = this.G1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f156983n = (ImageView) findViewById(R.id.n52);
        this.f156987p = (TextView) findViewById(R.id.n53);
        if (this.f157016y) {
            this.f157009w = false;
        }
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = this.f156984n2;
        if (i0Var != null) {
            i0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            boolean z18 = i0Var.f153391o;
            Float fValueOf = Float.valueOf(0.0f);
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = i0Var.f153377a;
            if (z18 || i0Var.I) {
                View view3 = i0Var.f153392p;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (i0Var.f153401y) {
                    z16 = true;
                    i0Var.S(true);
                } else {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i0Var.f153393q, "alpha", 0.0f, 0.2f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                    View view4 = i0Var.f153394r;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(fValueOf);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    i0Var.f153396t.setAlpha(0.0f);
                    i0Var.S(i0Var.G);
                    z16 = true;
                }
                pw3.l0.k(snsAdNativeLandingPagesUI);
                SnsMethodCalculate.markEndTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                z17 = z16;
            } else {
                if (i0Var.f153380d) {
                    View view5 = i0Var.f153392p;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (!i0Var.f153401y) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i0Var.f153393q, "alpha", 0.0f, 0.2f);
                        objectAnimatorOfFloat2.setDuration(200L);
                        objectAnimatorOfFloat2.start();
                        View view6 = i0Var.f153394r;
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(fValueOf);
                        Collections.reverse(arrayList6);
                        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view6.setAlpha(((Float) arrayList6.get(0)).floatValue());
                        ie0.a.f(view6, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                    pw3.l0.k(snsAdNativeLandingPagesUI);
                    SnsMethodCalculate.markEndTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                } else if (i0Var.f153386j) {
                    View view7 = i0Var.f153392p;
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (!i0Var.f153401y) {
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(i0Var.f153393q, "alpha", 0.0f, 0.2f);
                        objectAnimatorOfFloat3.setDuration(200L);
                        objectAnimatorOfFloat3.start();
                        View view8 = i0Var.f153394r;
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.add(fValueOf);
                        Collections.reverse(arrayList8);
                        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view8.setAlpha(((Float) arrayList8.get(0)).floatValue());
                        ie0.a.f(view8, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                    pw3.l0.k(snsAdNativeLandingPagesUI);
                    SnsMethodCalculate.markEndTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                } else if (i0Var.f153387k) {
                    View view9 = i0Var.f153392p;
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList9.add(8);
                    Collections.reverse(arrayList9);
                    ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(view9, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(i0Var.f153393q, "alpha", 0.0f, 0.2f);
                    objectAnimatorOfFloat4.setDuration(200L);
                    objectAnimatorOfFloat4.start();
                    View view10 = i0Var.f153394r;
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(fValueOf);
                    Collections.reverse(arrayList10);
                    ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view10.setAlpha(((Float) arrayList10.get(0)).floatValue());
                    ie0.a.f(view10, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    pw3.l0.k(snsAdNativeLandingPagesUI);
                    SnsMethodCalculate.markEndTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                } else if (i0Var.f153389m) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageEggCardHelper", "initBeforeAnimation, longpressAnim", null);
                    View view11 = i0Var.f153392p;
                    ArrayList arrayList11 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList11.add(8);
                    Collections.reverse(arrayList11);
                    ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
                    ie0.a.f(view11, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view12 = i0Var.f153393q;
                    ArrayList arrayList12 = new ArrayList();
                    arrayList12.add(8);
                    Collections.reverse(arrayList12);
                    ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
                    ie0.a.f(view12, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view13 = i0Var.f153394r;
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(fValueOf);
                    Collections.reverse(arrayList13);
                    ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view13.setAlpha(((Float) arrayList13.get(0)).floatValue());
                    ie0.a.f(view13, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "initBeforeAnimation", "()Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    pw3.l0.k(snsAdNativeLandingPagesUI);
                    SnsMethodCalculate.markEndTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                } else {
                    SnsMethodCalculate.markEndTimeMs("initBeforeAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                }
                z17 = true;
            }
            if (z17) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return;
            }
        }
        if (this.f157009w) {
            this.F1.setAlpha(0.0f);
            this.f157003u.setAlpha(0.0f);
            pw3.l0.k(this);
        } else if (this.f157016y) {
            this.f157003u.setAlpha(0.0f);
            pw3.l0.k(this);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public void j7() {
        LinearLayoutManager linearLayoutManager;
        View view;
        SnsMethodCalculate.markStartTimeMs("exitFullScreenVideo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        this.f156999s2 = false;
        ws3.c cVarA = ws3.c.a();
        cVarA.getClass();
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        v63.d dVar = cVarA.f416939f;
        if (dVar != null) {
            dVar.disable();
            cVarA.f416939f.f379358g = null;
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = this.f156996r2;
        if (adLandingGeneralVideoWrapper != null) {
            adLandingGeneralVideoWrapper.z();
            this.f156996r2.setFullScreen(this.f156999s2);
            AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper2 = this.f156996r2;
            adLandingGeneralVideoWrapper2.getClass();
            SnsMethodCalculate.markStartTimeMs("removeFullScreenFloatBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var = adLandingGeneralVideoWrapper2.f153273J;
            if (q0Var != null) {
                SnsMethodCalculate.markStartTimeMs("removeFromParent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                ViewGroup viewGroup = q0Var.f155686x;
                if (viewGroup != null) {
                    viewGroup.removeView(q0Var.f155683u);
                }
                SnsMethodCalculate.markEndTimeMs("removeFromParent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                adLandingGeneralVideoWrapper2.f153273J.I();
            }
            SnsMethodCalculate.markEndTimeMs("removeFullScreenFloatBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            ViewGroup videoCompContainer = this.f156996r2.getVideoCompContainer();
            AdLandingVideoPlayerToolBar toolBar = this.f156996r2.getToolBar();
            toolBar.a(false);
            this.f156996r2.setAnimImmediately(true);
            this.f156996r2.v(0);
            this.f156996r2.f(false);
            ViewGroup viewGroup2 = (ViewGroup) this.f156996r2.getParent();
            this.F1.removeView(viewGroup2);
            viewGroup2.removeView(this.f156996r2);
            viewGroup2.removeView(toolBar);
            if (!this.f156980l2) {
                getSwipeBackLayout().setEnableGesture(true);
            }
            videoCompContainer.addView(this.f156996r2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            videoCompContainer.addView(toolBar, layoutParams);
            SnsMethodCalculate.markStartTimeMs("landingPagesFullScreenResume", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            u4.d.a(this).b(this.P2, new IntentFilter("com.tencent.mm.adlanding.video_progressbar_change"));
            this.V2.alive();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
            if (yVar != null && yVar.Y()) {
                this.V1.H();
            }
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
            if (e5Var != null) {
                e5Var.H();
            }
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
            if (d2Var != null) {
                d2Var.H();
            }
            ContentFragment contentFragmentQ7 = q7();
            contentFragmentQ7.getClass();
            SnsMethodCalculate.markStartTimeMs("fragmentFullScreenResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            contentFragmentQ7.f156026y = false;
            contentFragmentQ7.f156012h = true;
            tx3.q qVar = contentFragmentQ7.C;
            if (qVar != null && (view = qVar.f368029a) != null) {
                ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                while (viewGroup3 != null && viewGroup3.getId() != R.id.m7g) {
                    viewGroup3 = (ViewGroup) viewGroup3.getParent();
                }
                if (viewGroup3 instanceof FrameLayout) {
                    int childCount = viewGroup3.getChildCount();
                    for (int i16 = 0; i16 < childCount; i16++) {
                        if (viewGroup3.getChildAt(i16) instanceof SnsAdLandingPageFloatView) {
                            contentFragmentQ7.f156012h = false;
                        }
                    }
                }
            }
            contentFragmentQ7.f156010f.c(contentFragmentQ7.f156012h);
            if (contentFragmentQ7.f156010f != null && contentFragmentQ7.getUserVisibleHint()) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.e0 e0Var = contentFragmentQ7.f156010f;
                mx3.g0 g0Var = contentFragmentQ7.B;
                String str = contentFragmentQ7.f156027z;
                e0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("notifyOtherChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                if (e0Var.f155910d && (linearLayoutManager = e0Var.f155908b) != null) {
                    int iW = linearLayoutManager.w();
                    int iY = linearLayoutManager.y();
                    if (iW == iY && iW == -1) {
                        com.tencent.mm.sdk.platformtools.m2.j("RecyclerViewExposureMgr", "no exposuring child", null);
                        SnsMethodCalculate.markEndTimeMs("notifyOtherChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                    } else {
                        SnsMethodCalculate.markStartTimeMs("startOtherItemsExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                        while (iW <= iY) {
                            if (!((nx3.d0) g0Var.f307531c.get(iW)).f315124d.equals(str)) {
                                HashMap map = (HashMap) e0Var.f155907a;
                                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a0 a0Var = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a0) map.get(Integer.valueOf(iW));
                                if (a0Var == null) {
                                    a0Var = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a0(e0Var, null);
                                    map.put(Integer.valueOf(iW), a0Var);
                                }
                                tx3.b bVar = (tx3.b) e0Var.f155909c;
                                if (bVar.F(iW)) {
                                    if (!a0Var.f155895a) {
                                        bVar.w(iW, e0Var);
                                        a0Var.a();
                                    } else if (bVar.C(iW)) {
                                        bVar.G(iW);
                                    }
                                }
                            }
                            iW++;
                        }
                        SnsMethodCalculate.markEndTimeMs("startOtherItemsExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                        SnsMethodCalculate.markEndTimeMs("notifyOtherChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("notifyOtherChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                }
            }
            SnsMethodCalculate.markEndTimeMs("fragmentFullScreenResume", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            SnsMethodCalculate.markEndTimeMs("landingPagesFullScreenResume", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("exitFullScreenVideo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void j8() {
        SnsMethodCalculate.markStartTimeMs("startExposureCalculate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.N0(this.f156955b2, this.f156957c2)) {
                if (!this.f156962e2) {
                    b8();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1673, 30);
                }
                if (!this.f156965f2 && this.f156971h2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "execute mValidExposureRunnable onCreate", null);
                    this.f156971h2.removeCallbacks(this.Y2);
                    this.f156971h2.postDelayed(this.Y2, 1000L);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("startExposureCalculate", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k7() {
        /*
            r12 = this;
            java.lang.String r0 = r12.f156961e
            java.lang.String r1 = "fixActivityTranslucent, device="
            java.lang.String r2 = "fixActivityTranslucent"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            android.content.Context r5 = r12.getApplicationContext()     // Catch: java.lang.Throwable -> L9e
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo()     // Catch: java.lang.Throwable -> L9e
            int r5 = r5.targetSdkVersion     // Catch: java.lang.Throwable -> L9e
            r6 = 29
            boolean r7 = eo.h.c(r6)     // Catch: java.lang.Throwable -> L9e
            r8 = 0
            r9 = 1
            if (r7 == 0) goto L2c
            r7 = 30
            boolean r7 = eo.h.c(r7)     // Catch: java.lang.Throwable -> L9e
            if (r7 != 0) goto L2a
            if (r5 < r6) goto L2c
        L2a:
            r6 = r9
            goto L2d
        L2c:
            r6 = r8
        L2d:
            java.lang.String r7 = vn.w0.m()     // Catch: java.lang.Throwable -> L9e
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L9e
            if (r6 != 0) goto L48
            boolean r10 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L9e
            if (r10 != 0) goto L48
            java.lang.String r10 = "huawei nxt-al10|mix 2s|sm-g9350"
            java.lang.String r11 = r7.toLowerCase()     // Catch: java.lang.Throwable -> L9e
            boolean r10 = r10.contains(r11)     // Catch: java.lang.Throwable -> L9e
            if (r10 == 0) goto L48
            r6 = r9
        L48:
            if (r6 != 0) goto L66
            r12.A7()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r10 = r12.R2     // Catch: java.lang.Throwable -> L9e
            boolean r11 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L9e
            if (r11 != 0) goto L66
            boolean r11 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L9e
            if (r11 != 0) goto L66
            java.lang.String r11 = r7.toLowerCase()     // Catch: java.lang.Throwable -> L9e
            boolean r10 = r10.contains(r11)     // Catch: java.lang.Throwable -> L9e
            if (r10 == 0) goto L66
            goto L67
        L66:
            r9 = r6
        L67:
            boolean r6 = r12.O7()     // Catch: java.lang.Throwable -> L9e
            if (r6 != 0) goto L6e
            goto L6f
        L6e:
            r8 = r9
        L6f:
            if (r8 == 0) goto L74
            pw3.l0.k(r12)     // Catch: java.lang.Throwable -> L9e
        L74:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L9e
            r6.append(r7)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = ", api="
            r6.append(r1)     // Catch: java.lang.Throwable -> L9e
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L9e
            r6.append(r1)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = ", targetSdkVer="
            r6.append(r1)     // Catch: java.lang.Throwable -> L9e
            r6.append(r5)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = ", needFix="
            r6.append(r1)     // Catch: java.lang.Throwable -> L9e
            r6.append(r8)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L9e
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L9e
            goto Lb4
        L9e:
            r1 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "fixActivityTranslucent exp="
            r5.<init>(r6)
            java.lang.String r1 = r1.toString()
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        Lb4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.k7():void");
    }

    public void k8(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("syncDynamicPageData", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.model.t tVar = this.U2;
        if (z16 && this.f157007v1 == 1) {
            AdLandingPagesProxy.getInstance().doDynamicUpdateScene(this.f157010w1, this.f157014x1, this.f157018y1, tVar);
        }
        if (this.f157007v1 == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(this.f157021z1)) {
            AdLandingPagesProxy.getInstance().doSearchDynamicUpdateScene(this.f157021z1, tVar);
        }
        this.f157004u1 = true;
        SnsMethodCalculate.markEndTimeMs("syncDynamicPageData", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final String l7(y7 y7Var) {
        String strG;
        String str;
        SnsMethodCalculate.markStartTimeMs("genForwardXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str2 = this.f156961e;
        if (y7Var != null) {
            String str3 = y7Var.f161731b;
            String str4 = y7Var.f161730a;
            if (str4 != null) {
                try {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                        strG = str4;
                    } else {
                        strG = bv3.o0.g(str3, str4);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                            com.tencent.mm.sdk.platformtools.m2.e(str2, "replaceAdCanvasInfo but forwardXml return null", null);
                            SnsMethodCalculate.markEndTimeMs("genForwardXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                            return str4;
                        }
                    }
                    String strReplaceAll = strG.replaceAll("(?s)<adDynamicFeedInfo[^>]*>.*?</adDynamicFeedInfo>", "").replaceAll("(?s)<adCanvasInfoLeft[^>]*>.*?</adCanvasInfoLeft>", "").replaceAll("(?s)<adCanvasInfoRight[^>]*>.*?</adCanvasInfoRight>", "");
                    if (strReplaceAll.contains("<adFullCardGestureCanvasInfo>")) {
                        strReplaceAll = strReplaceAll.replaceAll("(?s)<adFullCardGestureCanvasInfo[^>]*>.*?</adFullCardGestureCanvasInfo>", "");
                    }
                    if (y7Var.f161732c && strReplaceAll.contains("<shareAdCanvasInfo>")) {
                        strReplaceAll = strReplaceAll.replaceAll("(?s)<adCanvasInfo[^>]*>.*?</adCanvasInfo>", "").replace("shareAdCanvasInfo", "adCanvasInfo");
                    }
                    if (strReplaceAll.contains("<giveHBCardInfo>")) {
                        strReplaceAll = strReplaceAll.replaceAll("(?s)<giveHBCardInfo[^>]*>.*?</giveHBCardInfo>", "");
                    }
                    if (this.f156993q2 && !strReplaceAll.contains("isInteractiveCanvas")) {
                        strReplaceAll = strReplaceAll.replace("<adCanvasInfo>", "<adCanvasInfo><isInteractiveCanvas>1</isInteractiveCanvas>");
                    }
                    if (!y7Var.f161733d) {
                        strReplaceAll = o8(strReplaceAll, ".adxml.canvasShareInfo");
                    }
                    String str5 = "null";
                    if (str4 == null) {
                        str = "null";
                    } else {
                        str = "" + str4.length();
                    }
                    if (str3 != null) {
                        str5 = "" + str3.length();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "before transmitXml, landingPagesXml length is " + str + ", dynamicXml length is " + str5 + ", forwardXml length is " + strReplaceAll.length(), null);
                    SnsMethodCalculate.markEndTimeMs("genForwardXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    return strReplaceAll;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n(str2, th6, "genForwardXml, error ", new Object[0]);
                    SnsMethodCalculate.markEndTimeMs("genForwardXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    return str4;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e(str2, "genForwardXml, processForwardParams == null! " + y7Var, null);
        String str6 = this.D;
        SnsMethodCalculate.markEndTimeMs("genForwardXml", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return str6;
    }

    public void l8() {
        SnsMethodCalculate.markStartTimeMs("toggleFloatBarView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        m8(300L);
        SnsMethodCalculate.markEndTimeMs("toggleFloatBarView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final String m7() {
        SnsMethodCalculate.markStartTimeMs("genStatExtString", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        s06 s06Var = new s06();
        t06 t06Var = new t06();
        s06Var.f409490d = t06Var;
        mx3.g1 g1Var = this.f156979l1;
        t06Var.f410368f = g1Var.f307539b;
        t06Var.f410367e = g1Var.f307538a;
        t06Var.f410366d = this.Z;
        try {
            String strEncodeToString = Base64.encodeToString(s06Var.toByteArray(), 2);
            SnsMethodCalculate.markEndTimeMs("genStatExtString", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return strEncodeToString;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("genStatExtString", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return "";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:191|(2:193|(1:195)(1:196))(1:197)|198|(1:203)(1:202)|204|335|205|(18:216|(17:218|219|(3:331|221|(1:(2:231|(2:234|235))))(0)|242|327|243|(1:254)(3:246|(1:252)(1:251)|253)|255|333|256|(8:260|(5:262|263|329|264|(5:267|(1:275)(1:274)|(1:277)|278|(2:280|281)(2:282|(2:284|285)(1:(2:287|288)(1:(1:(1:(2:302|(2:304|305)(4:306|(2:308|(2:310|(2:314|(1:316)))(2:317|(1:319)))|320|321))(2:300|301))(2:295|296))(2:291|292))))))(1:269)|270|271|(1:275)(0)|(0)|278|(0)(0))|268|271|(0)(0)|(0)|278|(0)(0))(1:236)|237|241|242|327|243|(1:254)(0)|255|333|256|(8:260|(0)(0)|270|271|(0)(0)|(0)|278|(0)(0))|268|271|(0)(0)|(0)|278|(0)(0))(2:213|214)|215|242|327|243|(0)(0)|255|333|256|(0)|268|271|(0)(0)|(0)|278|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01a9 A[Catch: Exception -> 0x01d9, TRY_LEAVE, TryCatch #3 {Exception -> 0x01d9, blocks: (B:256:0x0198, B:260:0x01a3, B:262:0x01a9), top: B:333:0x0198 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8(long r19) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.m8(long):void");
    }

    public List n7() {
        SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        this.N1 = new ArrayList();
        tx3.r rVar = (tx3.r) this.A1.getAdapter();
        if (rVar != null) {
            SnsMethodCalculate.markStartTimeMs("getAllFragment", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
            SnsMethodCalculate.markEndTimeMs("getAllFragment", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
            for (Fragment fragment : rVar.f368037i) {
                ((ArrayList) this.N1).addAll(((ContentFragment) fragment).W());
            }
        }
        mx3.z0.e(this.N1);
        List list = this.N1;
        SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return list;
    }

    public final List o7() {
        ArrayList arrayList;
        Iterator it;
        int i16;
        Collection collection;
        SnsMethodCalculate.markStartTimeMs("getAllShowPageInfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = this.f156970h.iterator();
        while (it5.hasNext()) {
            mx3.g0 g0Var = (mx3.g0) it5.next();
            if (g0Var.f307533e) {
                arrayList2.add(g0Var);
            }
        }
        String str = this.f156961e;
        SnsMethodCalculate.markStartTimeMs("preProcessAllComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            arrayList = new ArrayList();
            it = arrayList2.iterator();
            i16 = 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "giveIdxForApkBtnInfo, exp=" + e16.toString(), null);
        }
        while (true) {
            boolean zHasNext = it.hasNext();
            collection = this.f156953a2;
            if (!zHasNext) {
                break;
            }
            Iterator it6 = ((mx3.g0) it.next()).f307531c.iterator();
            while (it6.hasNext()) {
                nx3.d0 d0Var = (nx3.d0) it6.next();
                if (d0Var instanceof nx3.c) {
                    ((nx3.c) d0Var).O1 = i16;
                    i16++;
                }
                int i17 = i16;
                if (d0Var instanceof nx3.u) {
                    String str2 = ((nx3.u) d0Var).G;
                    if (!TextUtils.isEmpty(str2)) {
                        ((HashSet) collection).add(str2);
                    }
                }
                if (d0Var instanceof nx3.t) {
                    String str3 = ((nx3.t) d0Var).F;
                    if (!TextUtils.isEmpty(str3)) {
                        ((HashSet) collection).add(str3);
                    }
                }
                try {
                    if (d0Var instanceof js3.u) {
                        Iterator it7 = ((ArrayList) ((js3.u) d0Var).c()).iterator();
                        while (it7.hasNext()) {
                            js3.q qVar = (js3.q) it7.next();
                            qVar.getClass();
                            SnsMethodCalculate.markStartTimeMs("getBtnCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                            nx3.d0 d0Var2 = qVar.f283989i;
                            SnsMethodCalculate.markEndTimeMs("getBtnCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHalfEggCardContainerInfo$CardInfo");
                            if (d0Var2 instanceof nx3.u) {
                                String str4 = ((nx3.u) d0Var2).G;
                                if (!TextUtils.isEmpty(str4)) {
                                    ((HashSet) collection).add(str4);
                                    com.tencent.mm.sdk.platformtools.m2.j(str, "preload halfEggCard H5Btn", null);
                                }
                            }
                        }
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e(str, "preload halfEggCard H5Btn exp=" + th6.toString(), null);
                }
                List list = f156951k3;
                if (!list.contains(d0Var)) {
                    list.add(d0Var);
                    mx3.o0.n(this.Q, this.f156952J, d0Var);
                }
                if (!this.f156956b3) {
                    nr3.x3.f(d0Var, arrayList);
                }
                i16 = i17;
            }
            com.tencent.mm.sdk.platformtools.m2.e(str, "giveIdxForApkBtnInfo, exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("preProcessAllComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            SnsMethodCalculate.markEndTimeMs("getAllShowPageInfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return arrayList2;
        }
        if (!this.f156956b3) {
            this.f156956b3 = true;
            if (!arrayList.isEmpty()) {
                boolean z16 = this.f156986o2;
                HashSet hashSet = nr3.x3.f313917a;
                SnsMethodCalculate.markStartTimeMs("checkPreloadWeAppEnvForNativeLandingPage", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
                ((rd5.t0) rd5.t0.f344539d).g(new nr3.v3(arrayList, z16));
                SnsMethodCalculate.markEndTimeMs("checkPreloadWeAppEnvForNativeLandingPage", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader");
            }
        }
        if (!bv3.b0.b(collection)) {
            String[] strArrD = hr3.a.d(collection, this.f156998s1, this.f156995r1, this.X, this.W);
            if (!bv3.b0.d(strArrD)) {
                AdLandingPagesProxy.getInstance().prefetchH5Url(TextUtils.isEmpty(this.Q) ? this.R : this.Q, strArrD);
            }
        }
        SnsMethodCalculate.markEndTimeMs("preProcessAllComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("getAllShowPageInfo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String o8(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.o8(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x010d, code lost:
    
        r9 = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.x7) r9;
        r0 = r4.getIntExtra("KStreamVideoPlayCount", 0);
        r5 = r4.getIntExtra("KStreamVideoPlayCompleteCount", 0);
        r8 = r4.getIntExtra("KStreamVideoTotalPlayTimeInMs", 0);
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs("increaseStreamVideoPlayStatistics", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        r9.I += r0;
        r9.f156081J += r5;
        r9.K += r8;
        com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs("increaseStreamVideoPlayStatistics", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
     */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r34, int r35, android.content.Intent r36) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.onAttachedToWindow();
        k7();
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onBackPressed", null);
        if (this.f157016y) {
            ((j00.p) ((pp2.s6) bv4.n0.c(pp2.s6.class))).getClass();
            if (((com.tencent.mm.plugin.finder.viewmodel.component.ni) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.ni.class)).onBackPressed()) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "onBackPressed, checkHideH5Dialog true", null);
                SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return;
            }
        }
        fs3.e eVar = this.f157015x2;
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isShowLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        View view = eVar.f233169b;
        boolean z16 = view != null && view.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isShowLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
        if (z16) {
            fs3.e eVar2 = this.f157015x2;
            eVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
            ((rd5.t0) rd5.t0.f344539d).B(new fs3.d(eVar2));
            SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ad.landingpage.AdLandingPageLoadingHelper");
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        if (this.f156999s2) {
            j7();
            SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        d8();
        if (pt3.a.c(this.f156952J) && !this.Z1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1667, 14);
            d7();
        }
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00d0  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException, UnsupportedEncodingException {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str = "SnsAdNativeLadingPagesUI onDestroy, isConnected=" + this.I1 + ", bHandleExit=" + this.f156992q1 + ", hash=" + hashCode();
        String str2 = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").C("SnsMMKVSnsUI", false);
        ss3.f fVar = this.f157005u2;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        boolean z16 = fVar.f358783m;
        int i16 = fVar.f358781k;
        SnsMethodCalculate.markStartTimeMs("reportOnDestroyIdkey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageStaticHelper", "reportOnDestroyIdkey, isRestart=" + z16 + ", source=" + i16, null);
        ss3.g.a(1673L, 22L);
        if (z16) {
            ss3.g.a(1673L, 25L);
        }
        if (i16 == 29) {
            ss3.g.a(1667L, 11L);
        }
        SnsMethodCalculate.markEndTimeMs("reportOnDestroyIdkey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        getWindow().clearFlags(128);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f156971h2;
        if (q3Var != null) {
            q3Var.removeCallbacks(this.Y2);
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
        if (yVar != null) {
            yVar.I();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = this.M2;
        if (a2Var != null) {
            a2Var.I();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
        if (e5Var != null) {
            e5Var.I();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
        if (d2Var != null) {
            d2Var.I();
        }
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = this.f156984n2;
        if (i0Var != null) {
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageEggCardHelper", "onDestroy", null);
                SnsMethodCalculate.markStartTimeMs("bindMemCache", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                bv3.z.f18361a = null;
                SnsMethodCalculate.markEndTimeMs("bindMemCache", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                i0Var.S.removeCallbacksAndMessages(null);
                SnsMethodCalculate.markStartTimeMs("stopListenEncoreEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                i0Var.R.dead();
                SnsMethodCalculate.markEndTimeMs("stopListenEncoreEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = i0Var.f153383g;
                if (b0Var != null) {
                    b0Var.f0(false);
                }
                GLTwistRoateCardsView gLTwistRoateCardsView = i0Var.f153379c;
                if (gLTwistRoateCardsView != null) {
                    SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
                    gLTwistRoateCardsView.H.quitSafely();
                    gLTwistRoateCardsView.G.removeCallbacksAndMessages(null);
                    SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
                }
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.r3 r3Var = i0Var.C;
                if (r3Var != null) {
                    r3Var.Q();
                }
                if (i0Var.f153400x) {
                    rr3.b0.l(null);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageEggCardHelper", "onDestroy, exp=" + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        }
        HashMap map = (HashMap) this.T1;
        for (SnsAdLandingPageFloatView snsAdLandingPageFloatView : map.values()) {
            snsAdLandingPageFloatView.getClass();
            SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            if (snsAdLandingPageFloatView.f160964f != null && !snsAdLandingPageFloatView.f160970o) {
                snsAdLandingPageFloatView.f160970o = true;
                snsAdLandingPageFloatView.f160966h.I();
            }
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            snsAdLandingPageFloatView.setVisibility(8);
        }
        if (this.I1) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "the SnsAdNativeLadingPagesUI is destroy, bHandleExit=" + this.f156992q1, null);
            if (!this.f156992q1) {
                i7();
                Z7();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "onDestroy, isConnected=false", null);
        }
        ws3.c cVarA = ws3.c.a();
        cVarA.getClass();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        v63.d dVar = cVarA.f416939f;
        if (dVar != null) {
            dVar.disable();
            cVarA.f416939f.f379358g = null;
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        ((HashMap) cVarA.f416937d).clear();
        cVarA.f416939f = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.helper.orientation.ScreenSwitchManager");
        map.clear();
        tx3.r rVar = (tx3.r) this.A1.getAdapter();
        if (rVar != null) {
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
            rVar.f368037i.clear();
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
        }
        try {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(this.f156963e3);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "unregisterReceiver, exp=" + e16.toString(), null);
        }
        this.W2.dead();
        SnsMethodCalculate.markStartTimeMs("publishDestroyEvent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            SnsAdNativePageLifecycleEvent snsAdNativePageLifecycleEvent = new SnsAdNativePageLifecycleEvent();
            snsAdNativePageLifecycleEvent.f52137g.f212659a = 5;
            snsAdNativePageLifecycleEvent.e();
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("publishDestroyEvent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        AdLandingPagesProxy.getInstance().clearCallback();
        if (this.f157016y && !this.B) {
            AdLandingPagesProxy.getInstance().setHalfScreenLandingPageShow(false);
        }
        Map map2 = it3.p.f272407a;
        SnsMethodCalculate.markStartTimeMs("destroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        try {
            it3.e eVar = (it3.e) it3.p.f272407a.remove(Integer.valueOf(hashCode()));
            if (eVar != null) {
                SnsMethodCalculate.markStartTimeMs("getBiz", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
                it3.h hVar = eVar.f272391b;
                SnsMethodCalculate.markEndTimeMs("getBiz", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushData");
                if (hVar != null) {
                    hVar.I();
                }
                lt3.a aVarA = eVar.a();
                if (aVarA != null) {
                    SnsMethodCalculate.markStartTimeMs("clear$plugin_sns_release", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                    ((LinkedHashMap) aVarA.f300431b).clear();
                    ((LinkedHashMap) aVarA.f300430a).clear();
                    ((LinkedHashMap) aVarA.f300432c).clear();
                    SnsMethodCalculate.markEndTimeMs("clear$plugin_sns_release", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                }
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdMB", "the biz is destroying", null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdMB", "the magic brush data is null, need not destroy", null);
            }
            it3.p.f272408b.remove(Integer.valueOf(hashCode()));
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdMB", "there is an exception in destroy: " + e17.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("destroy", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSnsAdBizManager");
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        SnsMethodCalculate.markStartTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.onKeyboardStateChanged();
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "onKeyboardStateChanged, state=" + keyboardState(), null);
        AdlandingDummyViewPager adlandingDummyViewPager = this.A1;
        if (adlandingDummyViewPager != null) {
            adlandingDummyViewPager.postDelayed(new dc(this), 500L);
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper;
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.onPause();
        String str = "onPause, hash=" + hashCode();
        String str2 = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        this.R1 = true;
        if (this.f157016y && !isFinishing() && !K7()) {
            this.Z2 = true;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "notifyFinderVideoPlayStateToChange, play=false", null);
            AdLandingPagesProxy.getInstance().notifyFinderVideoPlayStateToChange(false);
        }
        if (this.I1) {
            this.U += System.currentTimeMillis() - this.T;
        }
        if (w7()) {
            SnsMethodCalculate.markStartTimeMs("pauseFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            Iterator it = ((HashMap) this.T1).values().iterator();
            while (it.hasNext()) {
                ((SnsAdLandingPageFloatView) it.next()).g();
            }
            SnsMethodCalculate.markEndTimeMs("pauseFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        AdlandingDummyViewPager adlandingDummyViewPager = this.A1;
        ViewPager.OnPageChangeListener onPageChangeListener = this.T2;
        adlandingDummyViewPager.getClass();
        SnsMethodCalculate.markStartTimeMs("removePageChangeListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdlandingDummyViewPager");
        ((HashSet) adlandingDummyViewPager.f156005z1).remove(onPageChangeListener);
        SnsMethodCalculate.markEndTimeMs("removePageChangeListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdlandingDummyViewPager");
        if (!this.f156999s2) {
            u4.d.a(this).d(this.P2);
        }
        u4.d.a(this).d(this.Q2);
        if (!this.f156999s2) {
            this.V2.dead();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2 k2Var = this.f156966f3;
        if (k2Var != null) {
            k2Var.a();
        }
        if (!this.f156999s2 && (yVar = this.V1) != null && yVar.Y()) {
            this.V1.K();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
        if (e5Var != null) {
            e5Var.K();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
        if (d2Var != null) {
            d2Var.K();
        }
        if (this.f156999s2 && (adLandingGeneralVideoWrapper = this.f156996r2) != null && adLandingGeneralVideoWrapper.m()) {
            AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper2 = this.f156996r2;
            adLandingGeneralVideoWrapper2.getClass();
            SnsMethodCalculate.markStartTimeMs("disappearFullScreenFloatBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var = adLandingGeneralVideoWrapper2.f153273J;
            if (q0Var != null) {
                q0Var.K();
            }
            SnsMethodCalculate.markEndTimeMs("disappearFullScreenFloatBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        }
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = this.f156984n2;
        if (i0Var != null) {
            SnsMethodCalculate.markStartTimeMs("stopListenEncoreEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            i0Var.R.dead();
            SnsMethodCalculate.markEndTimeMs("stopListenEncoreEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper;
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar;
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str = "onResume, hash=" + hashCode();
        String str2 = this.f156961e;
        SnsAdLandingPageFloatView snsAdLandingPageFloatView = null;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        super.onResume();
        ss3.f fVar = this.f157005u2;
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        if (fVar.f358774d == 0) {
            fVar.f358774d = System.currentTimeMillis();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        if (this.f156980l2 && isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setEnableGesture(false);
        }
        e8();
        if (w7()) {
            SnsMethodCalculate.markStartTimeMs("getTopFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            int childCount = this.F1.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    SnsMethodCalculate.markEndTimeMs("getTopFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    break;
                }
                View childAt = this.F1.getChildAt(childCount);
                if (childAt instanceof SnsAdLandingPageFloatView) {
                    snsAdLandingPageFloatView = (SnsAdLandingPageFloatView) childAt;
                    SnsMethodCalculate.markEndTimeMs("getTopFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    break;
                }
            }
            snsAdLandingPageFloatView.getClass();
            SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            if (snsAdLandingPageFloatView.f160965g != null) {
                snsAdLandingPageFloatView.f160966h.H();
                snsAdLandingPageFloatView.post(new com.tencent.mm.plugin.sns.ui.widget.p0(snsAdLandingPageFloatView));
            }
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        this.R1 = false;
        AdlandingDummyViewPager adlandingDummyViewPager = this.A1;
        ViewPager.OnPageChangeListener onPageChangeListener = this.T2;
        adlandingDummyViewPager.getClass();
        SnsMethodCalculate.markStartTimeMs("addOnPageChangeListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdlandingDummyViewPager");
        ((HashSet) adlandingDummyViewPager.f156005z1).add(onPageChangeListener);
        SnsMethodCalculate.markEndTimeMs("addOnPageChangeListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.AdlandingDummyViewPager");
        if (!this.f156999s2) {
            u4.d.a(this).b(this.P2, new IntentFilter("com.tencent.mm.adlanding.video_progressbar_change"));
        }
        u4.d.a(this).b(this.Q2, new IntentFilter("com.tencent.mm.adlanding.set_uioption"));
        if (this.I1) {
            this.T = System.currentTimeMillis();
        }
        if (!this.f156999s2) {
            this.V2.alive();
        }
        if (this.f157004u1) {
            k8(false);
        }
        if (!this.f156999s2 && (yVar = this.V1) != null && yVar.Y()) {
            this.V1.H();
        }
        if (this.f156999s2 && (adLandingGeneralVideoWrapper = this.f156996r2) != null && adLandingGeneralVideoWrapper.m()) {
            AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper2 = this.f156996r2;
            adLandingGeneralVideoWrapper2.getClass();
            SnsMethodCalculate.markStartTimeMs("appearFullScreenFloatBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q0 q0Var = adLandingGeneralVideoWrapper2.f153273J;
            if (q0Var != null) {
                q0Var.H();
            }
            SnsMethodCalculate.markEndTimeMs("appearFullScreenFloatBar", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper");
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.e5 e5Var = this.f157019y2;
        if (e5Var != null) {
            e5Var.H();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.d2 d2Var = this.A2;
        if (d2Var != null) {
            d2Var.H();
        }
        com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0 i0Var = this.f156984n2;
        if (i0Var != null) {
            SnsMethodCalculate.markStartTimeMs("startListenEncoreEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            if (i0Var.f153386j || i0Var.f153380d) {
                i0Var.R.alive();
            }
            SnsMethodCalculate.markEndTimeMs("startListenEncoreEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        }
        if (this.Z2) {
            this.Z2 = false;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "notifyFinderVideoPlayStateToChange, play=true", null);
            AdLandingPagesProxy.getInstance().notifyFinderVideoPlayStateToChange(true);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.onStart();
        this.f156959d2 = true;
        if (this.I1) {
            SnsMethodCalculate.markStartTimeMs("validExposureOneMoreCheck", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.N0(this.f156955b2, this.f156957c2) && !this.f156965f2) {
                    if (this.f156968g2) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "execute mValidExposure onStart immediately", null);
                        c8();
                    } else if (this.f156971h2 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "execute mValidExposureRunnable onStart", null);
                        this.f156971h2.removeCallbacks(this.Y2);
                        this.f156971h2.postDelayed(this.Y2, 1000L);
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("validExposureOneMoreCheck", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j(this.f156961e, "onStop, hash=" + hashCode(), null);
        this.f156959d2 = false;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f156971h2;
        if (q3Var != null) {
            q3Var.removeCallbacks(this.Y2);
        }
        if (this.f157016y && !isFinishing() && K7()) {
            this.Z2 = true;
            AdLandingPagesProxy.getInstance().notifyFinderVideoPlayStateToChange(false);
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        SnsMethodCalculate.markStartTimeMs("onSwipeBack", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        mx3.g1 g1Var = this.f156979l1;
        g1Var.f307541d = 2;
        g1Var.f307544g++;
        super.onSwipeBack();
        try {
            hideVKB();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, "onSwipeBack hideVKB exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSwipeBack", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        super.onWindowFocusChanged(z16);
        String str = this.f156961e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "hasFocus = " + z16, null);
        if (z16) {
            try {
                k7();
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "hasFocus=" + z16 + ", exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.i8 p7() {
        SnsMethodCalculate.markStartTimeMs("getCurPageSphereImageComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        for (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var : q7().W()) {
            if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.i8) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.i8 i8Var = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.i8) a2Var;
                SnsMethodCalculate.markEndTimeMs("getCurPageSphereImageComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return i8Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCurPageSphereImageComp", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return null;
    }

    public void p8(nx3.d0 d0Var, String str, String str2, String str3, boolean z16, boolean z17, boolean z18) {
        o9.i iVar;
        SnsMethodCalculate.markStartTimeMs("tryRespondToBottomList", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (this.f156966f3 != null && !z18) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f156961e, "bottom sheet appear several times", null);
            this.f156966f3.a();
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f156969g3;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f156969g3 = null;
            }
            SnsMethodCalculate.markEndTimeMs("tryRespondToBottomList", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return;
        }
        fc fcVar = new fc(this, z18);
        if (!z18) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2VarA = sa.a(getContext(), d0Var, new LinearLayout(getContext()), !com.tencent.mm.sdk.platformtools.x8.K0(d0Var.f315135r) ? Color.parseColor(d0Var.f315135r) : -1);
            this.f156966f3 = new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2(getContext(), a2VarA, str, str2, str3, z16, z17);
            View viewV = a2VarA.v();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2 k2Var = this.f156966f3;
            gc gcVar = new gc(this, viewV);
            k2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setCloseDialogCallBack", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
            k2Var.f155579d = gcVar;
            SnsMethodCalculate.markEndTimeMs("setCloseDialogCallBack", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.k2 k2Var2 = this.f156966f3;
            k2Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("tryShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
            View view = k2Var2.f155578c;
            if (view == null || (iVar = k2Var2.f155577b) == null) {
                SnsMethodCalculate.markEndTimeMs("tryShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
            } else {
                iVar.getWindow().setFlags(8, 8);
                iVar.getWindow().addFlags(131200);
                if (k2Var2.f155579d != null) {
                    iVar.setOnDismissListener(new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h2(k2Var2));
                    iVar.setOnCancelListener(new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.i2(k2Var2));
                }
                iVar.setContentView(view);
                BottomSheetBehavior.y((View) view.getParent()).A(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.c(k2Var2.f155576a)[1]);
                iVar.show();
                SnsMethodCalculate.markEndTimeMs("tryShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet");
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            AdLandingPagesProxy.getInstance().doFavOfficialItemScene(str, fcVar);
            if (z18) {
                this.f156969g3 = tw4.e1.P(this, null, getString(R.string.jcd), true, false, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("tryRespondToBottomList", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public ContentFragment q7() {
        ContentFragment contentFragment;
        SnsMethodCalculate.markStartTimeMs("getCurrentPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (this.f156970h.size() > 0) {
            contentFragment = (ContentFragment) ((HashMap) this.f156954a3).get(Integer.valueOf(((mx3.g0) this.f156970h.get(this.A1.getCurrentItem())).f307534f));
        } else {
            contentFragment = null;
        }
        SnsMethodCalculate.markEndTimeMs("getCurrentPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return contentFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public nx3.n0 r7() {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.r7():nx3.n0");
    }

    public final sc s7() {
        int adVoteIndex;
        SnsMethodCalculate.markStartTimeMs("getOptionalShareContent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        ADXml aDXml = new ADXml(this.D);
        if (!aDXml.hasVoteInfo() || (adVoteIndex = AdLandingPagesProxy.getInstance().getAdVoteIndex(aDXml.adVoteInfo.f156383a, this.W, this.Y)) <= 0 || adVoteIndex > aDXml.adVoteInfo.f156385c.size()) {
            SnsMethodCalculate.markEndTimeMs("getOptionalShareContent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return null;
        }
        com.tencent.mm.plugin.sns.storage.t tVar = (com.tencent.mm.plugin.sns.storage.t) aDXml.adVoteInfo.f156385c.get(adVoteIndex - 1);
        sc scVar = new sc(this, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(tVar.f156393b)) {
            scVar.f160545a = this.M;
        } else {
            scVar.f160545a = tVar.f156393b;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(tVar.f156394c)) {
            scVar.f160546b = this.N;
        } else {
            scVar.f160546b = tVar.f156394c;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(tVar.f156395d)) {
            scVar.f160547c = this.L;
        } else {
            scVar.f160547c = tVar.f156395d;
        }
        SnsMethodCalculate.markEndTimeMs("getOptionalShareContent", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return scVar;
    }

    public final String t7(String str) {
        SnsMethodCalculate.markStartTimeMs("getPrivilegeShareThumbUrl", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        String str2 = (String) this.M1.get("." + this.E + ".adCanvasInfo.shareThumbUrl");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            SnsMethodCalculate.markEndTimeMs("getPrivilegeShareThumbUrl", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return str;
        }
        SnsMethodCalculate.markEndTimeMs("getPrivilegeShareThumbUrl", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return str2;
    }

    public String u7() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return "MicroMsg.SnsAdNativeLandingPagesUI";
    }

    public boolean v7() {
        String str = this.f156961e;
        SnsMethodCalculate.markStartTimeMs("hasNextPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            tx3.r rVar = (tx3.r) this.A1.getAdapter();
            int currentItem = this.A1.getCurrentItem();
            com.tencent.mm.sdk.platformtools.m2.j(str, "hasNextPage, curPage=" + currentItem + ", pageCount=" + rVar.getCount(), null);
            boolean z16 = currentItem < rVar.getCount() - 1;
            SnsMethodCalculate.markEndTimeMs("hasNextPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return z16;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "hasNextPage exp:" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("hasNextPage", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            return true;
        }
    }

    public final boolean w7() {
        SnsMethodCalculate.markStartTimeMs("hasShowFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        int childCount = this.F1.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (this.F1.getChildAt(i16) instanceof SnsAdLandingPageFloatView) {
                SnsMethodCalculate.markEndTimeMs("hasShowFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("hasShowFloatView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        return false;
    }

    public void x7(boolean z16, long j16) {
        SnsMethodCalculate.markStartTimeMs("hideFloatBarView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = this.V1;
        if (yVar != null) {
            yVar.T(z16, j16);
        }
        SnsMethodCalculate.markEndTimeMs("hideFloatBarView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    public final void y7() {
        SnsMethodCalculate.markStartTimeMs("hideMoreOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        try {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f156978k2;
            if (i1Var != null && i1Var.i()) {
                this.f156978k2.t();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f156961e, "hideMoreOptionMenu exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("hideMoreOptionMenu", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:360:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x09be  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0caa  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0614 A[EDGE_INSN: B:596:0x0614->B:412:0x0614 BREAK  A[LOOP:0: B:393:0x05a3->B:411:0x0611], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z7() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI.z7():void");
    }
}
