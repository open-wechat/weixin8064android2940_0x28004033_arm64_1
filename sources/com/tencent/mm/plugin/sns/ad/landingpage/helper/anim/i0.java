package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdEggCardEncoreEvent;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPagePickCardTipView;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.AdLandingPageRandomPickCardView;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.g2;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.r3;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.s0;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.v3;
import com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatJumpCompHelper;
import com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView;
import com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView;
import com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.vfs.w6;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import mx3.t0;
import mx3.z0;
import org.chromium.net.NetError;
import org.json.JSONException;
import org.json.JSONObject;
import pw3.x0;
import rd5.u0;
import wq4.bw2;

/* loaded from: classes4.dex */
public class i0 {
    public static final rj.j V = new rj.l(8);
    public static final bv3.y W = new v();
    public int A;
    public r3 C;
    public v3 H;
    public c4 K;
    public AnimatorSet L;
    public ObjectAnimator M;
    public final IListener R;
    public final Handler S;
    public boolean T;
    public g2 U;

    /* renamed from: a */
    public final SnsAdNativeLandingPagesUI f153377a;

    /* renamed from: b */
    public TwistRoateCardsView f153378b;

    /* renamed from: c */
    public GLTwistRoateCardsView f153379c;

    /* renamed from: f */
    public View f153382f;

    /* renamed from: g */
    public com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 f153383g;

    /* renamed from: i */
    public ShakeCardAnimView f153385i;

    /* renamed from: l */
    public SnsAdSphereAnimView f153388l;

    /* renamed from: n */
    public Bitmap f153390n;

    /* renamed from: p */
    public View f153392p;

    /* renamed from: q */
    public View f153393q;

    /* renamed from: r */
    public View f153394r;

    /* renamed from: s */
    public View f153395s;

    /* renamed from: v */
    public uq3.w f153398v;

    /* renamed from: w */
    public boolean f153399w;

    /* renamed from: x */
    public boolean f153400x;

    /* renamed from: y */
    public boolean f153401y;

    /* renamed from: z */
    public qr3.d f153402z;

    /* renamed from: d */
    public boolean f153380d = false;

    /* renamed from: e */
    public boolean f153381e = false;

    /* renamed from: h */
    public volatile h0 f153384h = new h0();

    /* renamed from: j */
    public boolean f153386j = false;

    /* renamed from: k */
    public boolean f153387k = false;

    /* renamed from: m */
    public boolean f153389m = false;

    /* renamed from: o */
    public boolean f153391o = false;

    /* renamed from: t */
    public ImageView f153396t = null;

    /* renamed from: u */
    public boolean f153397u = false;
    public boolean B = false;
    public boolean D = false;
    public int E = -1;
    public boolean F = false;
    public boolean G = false;
    public boolean I = false;

    /* renamed from: J */
    public bw2 f153376J = null;
    public TwistRoateCardsView N = null;
    public FlyingFlipAnimView O = null;
    public boolean P = false;
    public volatile long Q = 0;

    public i0(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.R = new IListener<SnsAdEggCardEncoreEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$18
            {
                this.__eventId = -2051158360;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                JSONObject jSONObjectT;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$18");
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$18");
                m2.j("AdLandingPageEggCardHelper", "callback SnsAdEggCardEncoreEvent", null);
                i0 i0Var = this.f153353d;
                i0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("reportShakeActionResult", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                m2.j("AdLandingPageEggCardHelper", "reportShakeActionResult, result=1", null);
                try {
                    nx3.n0 n0VarR7 = i0Var.f153377a.r7();
                    String strJ = n0VarR7.j();
                    String strO = n0VarR7.o();
                    int iL = n0VarR7.l();
                    JSONObject jSONObject = new JSONObject();
                    String str = "";
                    if (strJ == null) {
                        strJ = "";
                    }
                    jSONObject.put("snsid", strJ);
                    if (strO == null) {
                        strO = "";
                    }
                    jSONObject.put("uxinfo", strO);
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, iL);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 1);
                    com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var2 = i0Var.f153383g;
                    if (b0Var2 != null) {
                        SnsMethodCalculate.markStartTimeMs("getCurrentShowCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        nx3.d0 d0Var = b0Var2.f153030x;
                        SnsMethodCalculate.markEndTimeMs("getCurrentShowCompInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        if (d0Var != null) {
                            String str2 = d0Var.A;
                            if (str2 != null) {
                                str = str2;
                            }
                            jSONObject2.put("twistCardId", str);
                        }
                        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var3 = i0Var.f153383g;
                        b0Var3.getClass();
                        SnsMethodCalculate.markStartTimeMs("getHBCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        AdLandingHBCardComponent adLandingHBCardComponent = b0Var3.C;
                        SnsMethodCalculate.markEndTimeMs("getHBCardComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                        if (adLandingHBCardComponent != null && (jSONObjectT = adLandingHBCardComponent.T()) != null) {
                            jSONObject2.put("hbCard", jSONObjectT);
                        }
                    }
                    jSONObject.put("extInfo", jSONObject2);
                    pw3.l0.a("canvas_shakead_encore_shake_result", jSONObject.toString());
                } catch (Exception e16) {
                    m2.e("AdLandingPageEggCardHelper", "reportShakeActionResult, exp=" + e16.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportShakeActionResult", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                i0Var.J();
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$18");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$18");
                return false;
            }
        };
        this.S = new s(this, Looper.getMainLooper());
        this.T = false;
        this.f153377a = snsAdNativeLandingPagesUI;
    }

    public static /* synthetic */ SnsAdNativeLandingPagesUI a(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = i0Var.f153377a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return snsAdNativeLandingPagesUI;
    }

    public static /* synthetic */ View b(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        View view = i0Var.f153394r;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return view;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 c(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = i0Var.f153383g;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return b0Var;
    }

    public static /* synthetic */ Handler d(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        Handler handler = i0Var.S;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return handler;
    }

    public static /* synthetic */ h0 e(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        h0 h0Var = i0Var.f153384h;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return h0Var;
    }

    public static /* synthetic */ View f(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        View view = i0Var.f153382f;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return view;
    }

    public static /* synthetic */ View g(i0 i0Var, View view) {
        SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        i0Var.f153382f = view;
        SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return view;
    }

    public static /* synthetic */ View h(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        View view = i0Var.f153393q;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return view;
    }

    public static /* synthetic */ boolean i(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean z16 = i0Var.B;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public static void j(i0 i0Var) {
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI;
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        i0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("notifyContentShow", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (!i0Var.F && (snsAdNativeLandingPagesUI = i0Var.f153377a) != null) {
            m2.j("AdLandingPageEggCardHelper", "notifyContentShow", null);
            String strI = snsAdNativeLandingPagesUI.r7().i();
            SnsMethodCalculate.markStartTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.SnsAdEggCanvasEventHelper");
            AdLandingPagesProxy.getInstance().publishEggCanvasEvent(1, strI);
            SnsMethodCalculate.markEndTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.SnsAdEggCanvasEventHelper");
            i0Var.F = true;
        }
        SnsMethodCalculate.markEndTimeMs("notifyContentShow", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public static void k(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        i0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("notifyPickCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = i0Var.f153377a;
        if (snsAdNativeLandingPagesUI != null) {
            m2.j("AdLandingPageEggCardHelper", "notifyPickCard", null);
            String strI = snsAdNativeLandingPagesUI.r7().i();
            SnsMethodCalculate.markStartTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.SnsAdEggCanvasEventHelper");
            AdLandingPagesProxy.getInstance().publishEggCanvasEvent(2, strI);
            SnsMethodCalculate.markEndTimeMs("publishEvent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.SnsAdEggCanvasEventHelper");
        }
        SnsMethodCalculate.markEndTimeMs("notifyPickCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public static /* synthetic */ boolean l(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean z16 = i0Var.P;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public static /* synthetic */ View m(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        View view = i0Var.f153395s;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return view;
    }

    public static void n(i0 i0Var, Animator.AnimatorListener animatorListener) {
        SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        i0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("shakeCardViewForTip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        View view = i0Var.f153382f;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("shakeCardViewForTip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, -1.0f);
            objectAnimatorOfFloat.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(i0Var.f153382f, "rotation", -1.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(i0Var.f153382f, "rotation", 1.0f, -1.0f);
            objectAnimatorOfFloat3.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(i0Var.f153382f, "rotation", -1.0f, 1.0f);
            objectAnimatorOfFloat4.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(i0Var.f153382f, "rotation", 1.0f, -1.0f);
            objectAnimatorOfFloat5.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(i0Var.f153382f, "rotation", -1.0f, 0.0f);
            objectAnimatorOfFloat6.setDuration(250L);
            objectAnimatorOfFloat6.addListener(animatorListener);
            i0Var.M = objectAnimatorOfFloat6;
            AnimatorSet animatorSet = new AnimatorSet();
            i0Var.L = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            animatorSet.start();
            SnsMethodCalculate.markEndTimeMs("shakeCardViewForTip", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public static /* synthetic */ int o(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        int i16 = i0Var.E;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return i16;
    }

    public static /* synthetic */ r3 p(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        r3 r3Var = i0Var.C;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return r3Var;
    }

    public static /* synthetic */ v3 q(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        v3 v3Var = i0Var.H;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return v3Var;
    }

    public static /* synthetic */ boolean r(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean z16 = i0Var.f153401y;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public static /* synthetic */ ShakeCardAnimView s(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        ShakeCardAnimView shakeCardAnimView = i0Var.f153385i;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return shakeCardAnimView;
    }

    public static g2 u(a2 a2Var) {
        SnsMethodCalculate.markStartTimeMs("findHalfEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (a2Var instanceof g2) {
            g2 g2Var = (g2) a2Var;
            SnsMethodCalculate.markEndTimeMs("findHalfEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return g2Var;
        }
        if (a2Var instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) {
            Iterator it = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L().iterator();
            while (it.hasNext()) {
                g2 g2VarU = u((a2) it.next());
                if (g2VarU != null) {
                    SnsMethodCalculate.markEndTimeMs("findHalfEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                    return g2VarU;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("findHalfEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return null;
    }

    public final void A(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("initRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.C == null) {
            Iterator it = contentFragment.W().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a2 a2Var = (a2) it.next();
                SnsMethodCalculate.markStartTimeMs("findRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
                r3 r3VarA = r3.f153202x.a(a2Var);
                SnsMethodCalculate.markEndTimeMs("findRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
                if (r3VarA != null) {
                    this.C = r3VarA;
                    R();
                    break;
                }
            }
        }
        r3 r3Var = this.C;
        if (r3Var != null) {
            int i16 = this.E;
            SnsMethodCalculate.markStartTimeMs("setClickIndex", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            r3Var.f153207w = i16;
            SnsMethodCalculate.markEndTimeMs("setClickIndex", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            r3 r3Var2 = this.C;
            h hVar = new h(this);
            r3Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
            AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = r3Var2.f153204t;
            if (adLandingPageRandomPickCardView != null) {
                adLandingPageRandomPickCardView.setOnItemClickListener(hVar);
            }
            SnsMethodCalculate.markEndTimeMs("setOnItemClickListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        }
        SnsMethodCalculate.markEndTimeMs("initRandomPickCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public void B(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("initRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.H == null && contentFragment != null) {
            Iterator it = contentFragment.W().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a2 a2Var = (a2) it.next();
                SnsMethodCalculate.markStartTimeMs("findRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
                v3 v3VarA = v3.f153239w.a(a2Var);
                SnsMethodCalculate.markEndTimeMs("findRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
                if (v3VarA != null) {
                    this.H = v3VarA;
                    break;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("initRandomPickCardTitleComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public final boolean C() {
        SnsMethodCalculate.markStartTimeMs("isAllRandomCardPicked", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        r3 r3Var = this.C;
        if (r3Var == null) {
            SnsMethodCalculate.markEndTimeMs("isAllRandomCardPicked", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        r3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("isAllPicked", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = r3Var.f153204t;
        boolean zI = adLandingPageRandomPickCardView != null ? adLandingPageRandomPickCardView.i() : false;
        SnsMethodCalculate.markEndTimeMs("isAllPicked", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        SnsMethodCalculate.markEndTimeMs("isAllRandomCardPicked", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return zI;
    }

    public final boolean D() {
        SnsMethodCalculate.markStartTimeMs("isExptShowPickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        int iL0 = pw3.l0.l0(iw1.d0.clicfg_ad_enable_random_pick_toast, 1);
        m2.j("AdLandingPageEggCardHelper", "isExptShowPickToast, value=" + iL0, null);
        boolean z16 = iL0 > 0;
        SnsMethodCalculate.markEndTimeMs("isExptShowPickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("isFromPreviewMode", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean z16 = this.A == 26;
        SnsMethodCalculate.markEndTimeMs("isFromPreviewMode", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public boolean F() {
        SnsMethodCalculate.markStartTimeMs("isFromShareMsg", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean z16 = this.A == 5;
        SnsMethodCalculate.markEndTimeMs("isFromShareMsg", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public boolean G(String str) {
        String strK;
        SnsMethodCalculate.markStartTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        m2.j("AdLandingPageEggCardHelper", "loadSpriteImage:" + str, null);
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        try {
            strK = t0.k(str);
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "loadLongSpriteImage, exp=" + th6.toString(), null);
        }
        if (!w6.k(strK)) {
            m2.e("AdLandingPageEggCardHelper", "loadLongSpriteImage, !fileExists", null);
            SnsMethodCalculate.markStartTimeMs("doDownloadSpriteImg", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            t0.b("adId", str, true, 0, 0, new p(this, str));
            SnsMethodCalculate.markEndTimeMs("doDownloadSpriteImg", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 19);
            SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(strK, null);
        if (bitmapF == null) {
            m2.e("AdLandingPageEggCardHelper", "loadLongSpriteImage, bitmap==null", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 19);
            SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        this.f153390n = bitmapF;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 18);
        m2.j("AdLandingPageEggCardHelper", "loadLongSpriteImage succ", null);
        SnsMethodCalculate.markEndTimeMs("loadLongSpriteImage", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return true;
    }

    public void H() {
        SnsMethodCalculate.markStartTimeMs("onBeforeExitActivityAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        m2.j("AdLandingPageEggCardHelper", "onBeforeExitActivityAnim", null);
        r3 r3Var = this.C;
        if (r3Var != null && r3Var.o() != null) {
            View viewO = this.C.o();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "onBeforeExitActivityAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "onBeforeExitActivityAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = this.f153383g;
        if (b0Var != null) {
            SnsMethodCalculate.markStartTimeMs("hideRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            AdLandingPagePickCardTipView adLandingPagePickCardTipView = b0Var.f153031y;
            if (adLandingPagePickCardTipView != null) {
                adLandingPagePickCardTipView.c();
                b0Var.f153031y.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("hideRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        }
        L(false, false);
        S(this.G);
        x();
        SnsMethodCalculate.markEndTimeMs("onBeforeExitActivityAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public boolean I(Animator.AnimatorListener animatorListener) {
        SnsMethodCalculate.markStartTimeMs("onExitAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if ((this.f153391o || this.I) && !this.f153401y) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f153377a;
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getRootView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            FrameLayout frameLayout = snsAdNativeLandingPagesUI.F1;
            SnsMethodCalculate.markEndTimeMs("getRootView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (frameLayout != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(400L);
                objectAnimatorOfFloat.start();
                objectAnimatorOfFloat.addListener(animatorListener);
                SnsMethodCalculate.markEndTimeMs("onExitAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onExitAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return false;
    }

    public void J() {
        SnsMethodCalculate.markStartTimeMs("repeatReqEggCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.f153383g != null) {
            m2.j("AdLandingPageEggCardHelper", "reReqEggCard", null);
            this.f153383g.f0(false);
            this.S.removeCallbacksAndMessages(null);
            SnsMethodCalculate.markStartTimeMs("endShakeCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            ObjectAnimator objectAnimator = this.M;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
            }
            AnimatorSet animatorSet = this.L;
            if (animatorSet != null) {
                animatorSet.end();
            }
            SnsMethodCalculate.markEndTimeMs("endShakeCardAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            this.f153384h = new h0();
            K();
            this.f153383g.b0();
            com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = this.f153383g;
            b0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("hideRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            AdLandingPagePickCardTipView adLandingPagePickCardTipView = b0Var.f153031y;
            if (adLandingPagePickCardTipView != null) {
                adLandingPagePickCardTipView.c();
                b0Var.f153031y.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("hideRandomPickCardTipView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            L(false, true);
            v3 v3Var = this.H;
            if (v3Var != null) {
                v3Var.P(false, true);
            }
            r3 r3Var = this.C;
            if (r3Var != null) {
                r3Var.T(false, true);
            }
            this.f153383g.h0(false, true, -1);
            x();
            View viewP = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.P(this.f153383g.X());
            if (viewP != null) {
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var2 = this.f153383g;
                b0Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("hideCurrentComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                a2 a2Var = b0Var2.f153029w;
                if (a2Var != null) {
                    a2Var.K();
                }
                SnsMethodCalculate.markEndTimeMs("hideCurrentComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                this.f153383g.a0();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewP, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.setStartDelay(100L);
                objectAnimatorOfFloat.addListener(new o(this));
                objectAnimatorOfFloat.start();
            } else {
                m2.s("AdLandingPageEggCardHelper", "reReqEggCard, findAnimCardView==null", null);
            }
        } else {
            m2.s("AdLandingPageEggCardHelper", "reReqEggCard, mEggCardComponent==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("repeatReqEggCard", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public void K() {
        SnsMethodCalculate.markStartTimeMs("reqEggCardId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        try {
            this.P = true;
            int iL = this.f153377a.r7().l();
            String strO = this.f153377a.r7().o();
            String str = strO == null ? "" : strO;
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f153377a;
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getRawSnsId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            String str2 = snsAdNativeLandingPagesUI.R;
            SnsMethodCalculate.markEndTimeMs("getRawSnsId", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            String str3 = str2 == null ? "" : str2;
            String strE = this.f153377a.r7().e();
            String str4 = strE == null ? "" : strE;
            String strI = this.f153377a.r7().i();
            String str5 = strI == null ? "" : strI;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, 1);
            String str6 = str5;
            String str7 = str4;
            String str8 = str3;
            this.Q = AdLandingPagesProxy.getInstance().getTwistAdCard(str, str8, iL, str7, str6, "", new n(this, str5, System.currentTimeMillis(), iL));
            m2.j("AdLandingPageEggCardHelper", "start reqEggCardId, source=" + iL + ", reqId=" + this.Q + ", rawSnsId=" + str8 + ", canvasId=" + str7 + ", pageId=" + str6 + ", uxInfo=" + str, null);
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "reqEggCardId, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reqEggCardId", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public void L(boolean z16, boolean z17) {
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI;
        SnsMethodCalculate.markStartTimeMs("setFloatJumpCompVisible", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        m2.j("AdLandingPageEggCardHelper", "setFloatJumpCompVisible, visible=" + z16 + ", withAnim=" + z17, null);
        try {
            snsAdNativeLandingPagesUI = this.f153377a;
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "setFloatJumpCompVisible exp=" + th6.toString(), null);
        }
        if (snsAdNativeLandingPagesUI == null) {
            m2.s("AdLandingPageEggCardHelper", "setFloatJumpCompVisible, mLandingPagesUI==null", null);
            SnsMethodCalculate.markEndTimeMs("setFloatJumpCompVisible", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getFloatJumpComHelper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        FloatJumpCompHelper floatJumpCompHelper = snsAdNativeLandingPagesUI.f156972h3;
        SnsMethodCalculate.markEndTimeMs("getFloatJumpComHelper", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (floatJumpCompHelper != null) {
            floatJumpCompHelper.e((int) z0.n(34.0d, 375));
            SnsMethodCalculate.markStartTimeMs("getComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            a2 a2Var = floatJumpCompHelper.f153430e;
            SnsMethodCalculate.markEndTimeMs("getComp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.floatpage.FloatCompHelperWithLifecycle");
            if (a2Var != null) {
                if (a2Var instanceof s0) {
                    if (z16) {
                        SnsMethodCalculate.markStartTimeMs("setEnableShow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                        ((s0) a2Var).F = true;
                        SnsMethodCalculate.markEndTimeMs("setEnableShow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                    } else {
                        SnsMethodCalculate.markStartTimeMs("setEnableShow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                        ((s0) a2Var).F = false;
                        SnsMethodCalculate.markEndTimeMs("setEnableShow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                    }
                }
                View viewO = a2Var.o();
                if (viewO == null) {
                    m2.s("AdLandingPageEggCardHelper", "setFloatJumpCompVisible, view==null", null);
                } else if (z16) {
                    if (viewO.getVisibility() == 0) {
                        SnsMethodCalculate.markEndTimeMs("setFloatJumpCompVisible", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "setFloatJumpCompVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "setFloatJumpCompVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (z17) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewO, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(400L);
                        objectAnimatorOfFloat.start();
                    }
                } else {
                    if (viewO.getVisibility() != 0) {
                        SnsMethodCalculate.markEndTimeMs("setFloatJumpCompVisible", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                        return;
                    }
                    if (z17) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewO, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat2.addListener(new t(this, viewO));
                        objectAnimatorOfFloat2.setDuration(400L);
                        objectAnimatorOfFloat2.start();
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewO, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "setFloatJumpCompVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewO.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "setFloatJumpCompVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            } else {
                m2.s("AdLandingPageEggCardHelper", "setFloatJumpCompVisible, comp==null", null);
            }
        } else {
            m2.s("AdLandingPageEggCardHelper", "setFloatJumpCompVisible, FloatJumpCompHelper==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("setFloatJumpCompVisible", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public void M() {
        SnsMethodCalculate.markStartTimeMs("showUnSupportRandomPickInPreviewMode", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        try {
            m2.j("AdLandingPageEggCardHelper", "showUnSupportRandomPickInPreviewMode", null);
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f153377a;
            int i16 = c4.f198366n;
            b4 b4Var = new b4(snsAdNativeLandingPagesUI);
            b4Var.f198353c = snsAdNativeLandingPagesUI.getString(R.string.m59);
            b4Var.c();
        } catch (Exception e16) {
            m2.e("AdLandingPageEggCardHelper", "showUnSupportRandomPickInPreviewMode, exp=" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("showUnSupportRandomPickInPreviewMode", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public final boolean N(ContentFragment contentFragment, boolean z16) {
        uq3.w wVar;
        uq3.p pVar;
        SnsMethodCalculate.markStartTimeMs("tryPlayFlyingFlipAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        h0 h0Var = this.f153384h;
        m2.j("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, cardId=" + h0Var.f153373a + ", isFromRepeatPick=" + z16 + ", isPreviewMode=" + E(), null);
        if (this.O == null) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, FlyingFlipView==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayFlyingFlipAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        z(contentFragment);
        A(contentFragment);
        B(contentFragment);
        if (this.f153383g != null) {
            if (!TextUtils.isEmpty(h0Var.f153373a) || z16 || E()) {
                m2.s("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, skip reqEggCardId, cardInfo=" + h0Var, null);
            } else {
                m2.j("AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation, reqEggCardId", null);
                K();
            }
            if (this.f153377a.isSupportNavigationSwipeBack()) {
                this.f153377a.getSwipeBackLayout().setEnableGesture(false);
                this.f153377a.getSwipeBackLayout().d(true);
            }
            if (this.f153401y) {
                View viewO = this.f153383g.o();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation", "(Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "tryPlayFlyingFlipAnimation", "(Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.O.setVisibility(0);
            v3 v3Var = this.H;
            if (v3Var != null) {
                v3Var.P(false, false);
                if (contentFragment != null) {
                    this.H.O(0);
                }
            }
            r3 r3Var = this.C;
            if (r3Var != null) {
                r3Var.T(false, false);
            }
            this.f153383g.h0(false, false, -1);
            this.O.setOnCardAnimListener(new e(this, z16));
            Pair pairZ = this.f153383g.Z();
            if (pairZ.first != null && pairZ.second != null && (wVar = this.f153398v) != null && (pVar = wVar.flyingFlipInfo) != null && !x8.K0(pVar.cardImageUrl)) {
                FlyingFlipAnimView flyingFlipAnimView = this.O;
                int iIntValue = ((Integer) pairZ.first).intValue();
                int iIntValue2 = ((Integer) pairZ.second).intValue();
                uq3.p pVar2 = this.f153398v.flyingFlipInfo;
                String imgUrl = pVar2.cardImageUrl;
                int i16 = pVar2.f375000a;
                flyingFlipAnimView.getClass();
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
                kotlin.jvm.internal.o.g(imgUrl, "imgUrl");
                try {
                    m2.j("FlyingFlipAnimView", "initData, w is " + iIntValue + ", h is " + iIntValue2 + ", defBgColor is " + i16 + ", imgUrl is " + imgUrl, null);
                    flyingFlipAnimView.f154103p = imgUrl;
                    flyingFlipAnimView.f154104q = i16;
                    if (iIntValue <= 0 || iIntValue2 <= 0) {
                        flyingFlipAnimView.f154094d = is4.a.b(flyingFlipAnimView.getContext(), TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP);
                        flyingFlipAnimView.f154095e = is4.a.b(flyingFlipAnimView.getContext(), 375);
                    } else {
                        flyingFlipAnimView.f154094d = (int) (iIntValue * 0.75f);
                        flyingFlipAnimView.f154095e = (int) (iIntValue2 * 0.75f);
                    }
                    flyingFlipAnimView.removeAllViews();
                    View viewB = flyingFlipAnimView.b();
                    if (viewB != null) {
                        flyingFlipAnimView.addView(viewB);
                    } else {
                        m2.e("FlyingFlipAnimView", "createAnimView failed", null);
                    }
                } catch (Throwable th6) {
                    pw3.p.c("FlyingFlipAnimView", th6);
                }
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
                FlyingFlipAnimView flyingFlipAnimView2 = this.O;
                flyingFlipAnimView2.getClass();
                SnsMethodCalculate.markStartTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
                try {
                    SnsMethodCalculate.markStartTimeMs("cancelAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
                    AnimatorSet animatorSet = flyingFlipAnimView2.f154105r;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    AnimatorSet animatorSet2 = flyingFlipAnimView2.f154106s;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    flyingFlipAnimView2.f154105r = null;
                    flyingFlipAnimView2.f154106s = null;
                    SnsMethodCalculate.markEndTimeMs("cancelAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
                    AnimatorSet animatorSetF = flyingFlipAnimView2.f();
                    AnimatorSet animatorSetG = flyingFlipAnimView2.g();
                    AnimatorSet animatorSetI = flyingFlipAnimView2.i();
                    AnimatorSet animatorSetA = flyingFlipAnimView2.a();
                    AnimatorSet animatorSetE = flyingFlipAnimView2.e();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(flyingFlipAnimView2, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(483L);
                    objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.53f, 0.0f, 0.26f, 1.0f));
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.playTogether(animatorSetF, animatorSetG, animatorSetI, animatorSetA, objectAnimatorOfFloat, animatorSetE);
                    animatorSet3.addListener(new aw3.g(flyingFlipAnimView2));
                    flyingFlipAnimView2.f154105r = animatorSet3;
                    animatorSet3.start();
                    x0.H0(new long[]{233, 40, 60, 40, 144, 40, 993, 40, 460, 40});
                } catch (Throwable th7) {
                    pw3.p.c("FlyingFlipAnimView", th7);
                }
                SnsMethodCalculate.markEndTimeMs("startAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.FlyingFlipAnimView");
                SnsMethodCalculate.markEndTimeMs("tryPlayFlyingFlipAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                return true;
            }
        } else {
            m2.e("AdLandingPageEggCardHelper", "mEggCardComponent==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("tryPlayFlyingFlipAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return false;
    }

    public final boolean O(ContentFragment contentFragment, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("tryPlayHugeDiskAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        h0 h0Var = this.f153384h;
        m2.j("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, cardId=" + h0Var.f153373a + ", isFromRepeatPick=" + z16 + ", isPreviewMode=" + E(), null);
        if (this.N == null) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, HugeDiskCardView==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayHugeDiskAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        z(contentFragment);
        A(contentFragment);
        if (this.f153383g == null) {
            m2.e("AdLandingPageEggCardHelper", "mEggCardComponent==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayHugeDiskAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        if (!TextUtils.isEmpty(h0Var.f153373a) || z16 || E()) {
            m2.s("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, skip reqEggCardId, cardInfo=" + h0Var, null);
        } else {
            m2.j("AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation, reqEggCardId", null);
            K();
        }
        if (this.f153377a.isSupportNavigationSwipeBack()) {
            this.f153377a.getSwipeBackLayout().setEnableGesture(false);
            this.f153377a.getSwipeBackLayout().d(true);
        }
        if (this.f153401y) {
            View viewO = this.f153383g.o();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation", "(Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "tryPlayHugeDiskAnimation", "(Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.N.setVisibility(0);
        r3 r3Var = this.C;
        if (r3Var != null) {
            r3Var.T(false, false);
        }
        this.N.setOnCardAnimListener(new g(this, z16));
        Pair pairZ = this.f153383g.Z();
        TwistRoateCardsView twistRoateCardsView = this.N;
        int iIntValue = ((Integer) pairZ.first).intValue();
        int iIntValue2 = ((Integer) pairZ.second).intValue();
        uq3.q qVar = this.f153398v.hugeDiskAnimInfo;
        twistRoateCardsView.b(iIntValue, iIntValue2, true, qVar.cardImageUrl, qVar.f375002a);
        this.N.c();
        SnsMethodCalculate.markEndTimeMs("tryPlayHugeDiskAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return true;
    }

    public final boolean P(ContentFragment contentFragment, boolean z16) {
        String str;
        String str2;
        int i16;
        i0 i0Var = this;
        SnsMethodCalculate.markStartTimeMs("tryPlayShakeAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        m2.j("AdLandingPageEggCardHelper", "tryPlayShakeAdAnimation, isFromEncoreShake=" + z16, null);
        if (i0Var.f153385i == null) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayShakeAdAnimation, ShakeAdCardView==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayShakeAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        z(contentFragment);
        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = i0Var.f153383g;
        if (b0Var == null) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayShakeAdAnimation, mEggCardComponent==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayShakeAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        b0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getDropCardAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        uq3.o oVar = b0Var.f153025s.dropCardAnimInfo;
        SnsMethodCalculate.markEndTimeMs("getDropCardAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (oVar == null && i0Var.f153398v.dropCardAnimInfo == null) {
            SnsMethodCalculate.markEndTimeMs("tryPlayShakeAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        uq3.w wVar = i0Var.f153398v;
        if (wVar.dropCardAnimInfo == null) {
            wVar.dropCardAnimInfo = oVar;
        }
        if (TextUtils.isEmpty(i0Var.f153384h.f153373a) && !z16) {
            K();
        }
        if (i0Var.f153377a.isSupportNavigationSwipeBack()) {
            i0Var.f153377a.getSwipeBackLayout().setEnableGesture(false);
            i0Var.f153377a.getSwipeBackLayout().d(true);
        }
        if (z16) {
            str = "tryPlayShakeAdAnimation";
            str2 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper";
            i0Var.f153385i.setVisibility(0);
            ShakeCardAnimView shakeCardAnimView = i0Var.f153385i;
            shakeCardAnimView.getClass();
            SnsMethodCalculate.markStartTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            m2.j("ShakeCardAnimView", "resetAnim", null);
            if (shakeCardAnimView.f154039i) {
                GLCardAnimView gLCardAnimView = shakeCardAnimView.f154038h;
                gLCardAnimView.getClass();
                SnsMethodCalculate.markStartTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                int i17 = 0;
                while (true) {
                    ArrayList arrayList = gLCardAnimView.f154030x;
                    if (i17 >= arrayList.size()) {
                        break;
                    }
                    qv3.c cVar = (qv3.c) arrayList.get(i17);
                    cVar.j(1.0f);
                    SnsMethodCalculate.markStartTimeMs("setRotation", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    cVar.C = -0.0f;
                    cVar.c();
                    SnsMethodCalculate.markEndTimeMs("setRotation", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    SnsMethodCalculate.markStartTimeMs("setRotationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    cVar.D = 0.0f;
                    cVar.c();
                    SnsMethodCalculate.markEndTimeMs("setRotationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    SnsMethodCalculate.markStartTimeMs("setTranslationX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    cVar.f340520w = 0.0f;
                    cVar.c();
                    SnsMethodCalculate.markEndTimeMs("setTranslationX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    SnsMethodCalculate.markStartTimeMs("setTranslationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    cVar.f340521x = 0.0f;
                    cVar.c();
                    SnsMethodCalculate.markEndTimeMs("setTranslationY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    SnsMethodCalculate.markStartTimeMs("setScaleX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    cVar.A = 1.0f;
                    cVar.c();
                    SnsMethodCalculate.markEndTimeMs("setScaleX", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    SnsMethodCalculate.markStartTimeMs("setScaleY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    cVar.B = 1.0f;
                    cVar.c();
                    SnsMethodCalculate.markEndTimeMs("setScaleY", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLView");
                    i17++;
                }
                SnsMethodCalculate.markEndTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
            } else {
                CardAnimView cardAnimView = shakeCardAnimView.f154037g;
                cardAnimView.getClass();
                SnsMethodCalculate.markStartTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                int i18 = 0;
                while (true) {
                    ArrayList arrayList2 = cardAnimView.f154021m;
                    if (i18 >= arrayList2.size()) {
                        break;
                    }
                    View view = (View) arrayList2.get(i18);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "resetAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/widget/shakead/CardAnimView", "resetAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setRotation(0.0f);
                    view.setRotationY(0.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    i18++;
                }
                SnsMethodCalculate.markEndTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
            }
            SnsMethodCalculate.markEndTimeMs("resetAnim", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            i0Var.f153385i.e();
        } else {
            i0Var.f153385i.setVisibility(0);
            ShakeCardAnimView shakeCardAnimView2 = i0Var.f153385i;
            uq3.o oVar2 = i0Var.f153398v.dropCardAnimInfo;
            shakeCardAnimView2.getClass();
            SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            if (oVar2 == null) {
                m2.e("ShakeCardAnimView", "initData, ShakeCardInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
                str = "tryPlayShakeAdAnimation";
                str2 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper";
            } else {
                m2.j("ShakeCardAnimView", "initData", null);
                shakeCardAnimView2.f154036f = oVar2;
                str = "tryPlayShakeAdAnimation";
                if (shakeCardAnimView2.f154039i) {
                    GLCardAnimView gLCardAnimView2 = shakeCardAnimView2.f154038h;
                    gLCardAnimView2.getClass();
                    SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                    ArrayList arrayList4 = oVar2.f374994a;
                    if (arrayList4 != null) {
                        str2 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper";
                        if (arrayList4.size() == 5) {
                            ArrayList arrayList5 = oVar2.f374994a;
                            SnsMethodCalculate.markStartTimeMs("reOrderCardItemData", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add((uq3.n) arrayList5.get(3));
                                arrayList6.add((uq3.n) arrayList5.get(1));
                                arrayList6.add((uq3.n) arrayList5.get(0));
                                arrayList6.add((uq3.n) arrayList5.get(2));
                                arrayList6.add((uq3.n) arrayList5.get(4));
                            } catch (Exception unused) {
                            }
                            SnsMethodCalculate.markEndTimeMs("reOrderCardItemData", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                            SnsMethodCalculate.markStartTimeMs("loadCardImg", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                            int iA = is4.a.a(gLCardAnimView2.f154024r, 4.0f);
                            int i19 = 0;
                            while (i19 < 5) {
                                qv3.c cVar2 = (qv3.c) gLCardAnimView2.f154030x.get(i19);
                                ArrayList arrayList7 = arrayList6;
                                uq3.n nVar = (uq3.n) arrayList6.get(i19);
                                if (!TextUtils.isEmpty(nVar.f374993b)) {
                                    try {
                                        cVar2.f(qv3.i.a(gLCardAnimView2.f154025s, gLCardAnimView2.f154026t, Color.parseColor(nVar.f374993b), iA));
                                    } catch (Throwable th6) {
                                        m2.e("GLCardAnimView", "loadCardImg err=" + th6.toString() + ", value=" + nVar.f374993b, null);
                                    }
                                }
                                if (TextUtils.isEmpty(nVar.f374992a)) {
                                    i16 = iA;
                                } else {
                                    String str3 = nVar.f374992a;
                                    float f16 = iA;
                                    SnsMethodCalculate.markStartTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                                    if (TextUtils.isEmpty(str3)) {
                                        SnsMethodCalculate.markEndTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                                        i16 = iA;
                                    } else {
                                        cVar2.hashCode();
                                        i16 = iA;
                                        t0.c(str3, false, 1, 0, new bv3.w(cVar2, str3, f16));
                                        SnsMethodCalculate.markEndTimeMs("loadImageByCdn", "com.tencent.mm.plugin.sns.ad.utils.AdImageLoader");
                                    }
                                }
                                i19++;
                                arrayList6 = arrayList7;
                                iA = i16;
                            }
                            SnsMethodCalculate.markEndTimeMs("loadCardImg", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                        }
                    } else {
                        str2 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper";
                    }
                    StringBuilder sb6 = new StringBuilder("initData, cardItem.size=");
                    ArrayList arrayList8 = oVar2.f374994a;
                    sb6.append(arrayList8 == null ? 0 : arrayList8.size());
                    m2.e("GLCardAnimView", sb6.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.GLCardAnimView");
                } else {
                    str2 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper";
                    CardAnimView cardAnimView2 = shakeCardAnimView2.f154037g;
                    cardAnimView2.getClass();
                    SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                    ArrayList arrayList9 = oVar2.f374994a;
                    if (arrayList9 == null || arrayList9.size() != 5) {
                        StringBuilder sb7 = new StringBuilder("initData, cardItem.size=");
                        ArrayList arrayList10 = oVar2.f374994a;
                        sb7.append(arrayList10 == null ? 0 : arrayList10.size());
                        m2.e("ShakeCardAnimView", sb7.toString(), null);
                        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                    } else {
                        ArrayList arrayList11 = oVar2.f374994a;
                        SnsMethodCalculate.markStartTimeMs("reOrderCardItemData", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                        ArrayList arrayList12 = new ArrayList();
                        try {
                            arrayList12.add((uq3.n) arrayList11.get(3));
                            arrayList12.add((uq3.n) arrayList11.get(1));
                            arrayList12.add((uq3.n) arrayList11.get(0));
                            arrayList12.add((uq3.n) arrayList11.get(2));
                            arrayList12.add((uq3.n) arrayList11.get(4));
                        } catch (Exception unused2) {
                        }
                        SnsMethodCalculate.markEndTimeMs("reOrderCardItemData", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                        SnsMethodCalculate.markStartTimeMs("loadCardImg", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                        for (int i26 = 0; i26 < 5; i26++) {
                            ImageView imageView = (ImageView) cardAnimView2.f154021m.get(i26);
                            uq3.n nVar2 = (uq3.n) arrayList12.get(i26);
                            if (!TextUtils.isEmpty(nVar2.f374993b)) {
                                try {
                                    imageView.setImageDrawable(new ColorDrawable(Color.parseColor(nVar2.f374993b)));
                                } catch (Exception e16) {
                                    m2.e("ShakeCardAnimView", "loadCardImg err=" + e16.toString() + ", value=" + nVar2.f374993b, null);
                                }
                            }
                            if (!TextUtils.isEmpty(nVar2.f374992a)) {
                                bv3.z.h(nVar2.f374992a, imageView);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("loadCardImg", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.CardAnimView");
                    }
                }
                uq3.o oVar3 = shakeCardAnimView2.f154036f;
                shakeCardAnimView2.c(oVar3.transitionAnimationUrl, oVar3.f374995b);
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
            }
            i0Var = this;
            i0Var.f153385i.f();
            u0 u0Var = rd5.t0.f344539d;
            d0 d0Var = new d0(i0Var);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(d0Var, 1300L, false);
        }
        i0Var.f153385i.setOnCardAnimListener(new e0(i0Var, z16));
        SnsMethodCalculate.markEndTimeMs(str, str2);
        return true;
    }

    public final boolean Q(ContentFragment contentFragment, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("tryPlayTwistAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        int color = 0;
        if (this.f153378b == null) {
            m2.e("AdLandingPageEggCardHelper", "tryPlayTwistAdAnimation, TwistAdCardView==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayTwistAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        z(contentFragment);
        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = this.f153383g;
        if (b0Var == null) {
            m2.e("AdLandingPageEggCardHelper", "mEggCardComponent==null", null);
            SnsMethodCalculate.markEndTimeMs("tryPlayTwistAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("getTwistCardAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        uq3.v vVar = b0Var.f153025s.twistCardAnimInfo;
        SnsMethodCalculate.markEndTimeMs("getTwistCardAnimInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        if (TextUtils.isEmpty(this.f153398v.twistCardAnimInfo.cardImageUrl) && vVar != null) {
            uq3.v vVar2 = this.f153398v.twistCardAnimInfo;
            vVar2.cardImageUrl = vVar.cardImageUrl;
            vVar2.f375040b = vVar.f375040b;
        }
        String str = this.f153384h.f153373a;
        if (!TextUtils.isEmpty(str) || z16) {
            m2.s("AdLandingPageEggCardHelper", "skip reqTwistCardId, twistCardId=" + str, null);
        } else {
            K();
        }
        if (this.f153377a.isSupportNavigationSwipeBack()) {
            this.f153377a.getSwipeBackLayout().setEnableGesture(false);
            this.f153377a.getSwipeBackLayout().d(true);
        }
        if (this.f153401y) {
            View viewO = this.f153383g.o();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewO, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "tryPlayTwistAdAnimation", "(Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewO, "com/tencent/mm/plugin/sns/ad/landingpage/helper/anim/AdLandingPageEggCardHelper", "tryPlayTwistAdAnimation", "(Lcom/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/widget/verticalviewpager/adapter/ContentFragment;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f153378b.setVisibility(0);
        this.f153378b.setOnCardAnimListener(new f0(this, z16));
        Pair pairZ = this.f153383g.Z();
        TwistRoateCardsView twistRoateCardsView = this.f153378b;
        int iIntValue = ((Integer) pairZ.first).intValue();
        int iIntValue2 = ((Integer) pairZ.second).intValue();
        uq3.v vVar3 = this.f153398v.twistCardAnimInfo;
        boolean z17 = vVar3.f375039a;
        String str2 = vVar3.cardImageUrl;
        String str3 = vVar3.f375040b;
        twistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        if (!TextUtils.isEmpty(str3)) {
            try {
                color = Color.parseColor(str3);
            } catch (Exception e16) {
                m2.e("TwistRoateCardsView", "parseColor exp=" + e16.toString(), null);
            }
        }
        twistRoateCardsView.b(iIntValue, iIntValue2, z17, str2, color);
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        this.f153378b.c();
        SnsMethodCalculate.markEndTimeMs("tryPlayTwistAdAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:473:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x06d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean R() {
        /*
            Method dump skipped, instructions count: 1760
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.i0.R():boolean");
    }

    public final void S(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateStatusBarIcon", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.f153391o || this.I) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f153377a;
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("isCanvasFullScreen", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            boolean z17 = snsAdNativeLandingPagesUI.O2;
            SnsMethodCalculate.markEndTimeMs("isCanvasFullScreen", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (z17) {
                m2.j("AdLandingPageEggCardHelper", "updateStatusBarIcon, isDark=" + z16, null);
                snsAdNativeLandingPagesUI.getController().O0(z16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateStatusBarIcon", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public boolean t() {
        SnsMethodCalculate.markStartTimeMs("checkStartShakeSimpleAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        boolean z16 = true;
        if (this.f153387k) {
            SnsMethodCalculate.markStartTimeMs("doSimpleShakeAdAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            y();
            ShakeCardAnimView shakeCardAnimView = this.f153385i;
            if (shakeCardAnimView == null) {
                SnsMethodCalculate.markEndTimeMs("doSimpleShakeAdAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
                z16 = false;
            } else {
                shakeCardAnimView.getViewTreeObserver().addOnPreDrawListener(new j(this));
                this.f153385i.setVisibility(0);
                ShakeCardAnimView shakeCardAnimView2 = this.f153385i;
                uq3.s sVar = this.f153398v.pagThemeAnimInfo;
                shakeCardAnimView2.getClass();
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
                if (sVar == null) {
                    m2.e("ShakeCardAnimView", "initData, pagThemeAnimInfo==null", null);
                    SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
                } else {
                    m2.j("ShakeCardAnimView", "initData, simple anim", null);
                    uq3.r rVar = sVar.pagInfo;
                    shakeCardAnimView2.c(rVar.pagUrl, rVar.f375013a);
                    SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCardAnimView");
                }
                this.f153385i.f();
                u0 u0Var = rd5.t0.f344539d;
                m mVar = new m(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(mVar, 1000L, false);
                SnsMethodCalculate.markEndTimeMs("doSimpleShakeAdAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            }
            SnsMethodCalculate.markEndTimeMs("checkStartShakeSimpleAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return z16;
        }
        if (!this.f153389m) {
            SnsMethodCalculate.markEndTimeMs("checkStartShakeSimpleAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("tryPlayLongPressAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.f153388l == null || this.f153390n == null) {
            SnsMethodCalculate.markEndTimeMs("tryPlayLongPressAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            z16 = false;
        } else {
            m2.j("AdLandingPageEggCardHelper", "tryPlayLongPressAnim", null);
            this.f153388l.getViewTreeObserver().addOnPreDrawListener(new w(this));
            uq3.t tVar = this.f153398v.randomSpriteAnimInfo;
            this.f153388l.setVisibility(0);
            this.f153388l.j(this.f153390n, tVar.f375029a, tVar.f375031c, tVar.f375030b);
            SnsAdSphereAnimView snsAdSphereAnimView = this.f153388l;
            snsAdSphereAnimView.getClass();
            SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
            m2.j("SnsAdSphereAnimView", "start", null);
            snsAdSphereAnimView.invalidate();
            SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
            u0 u0Var2 = rd5.t0.f344539d;
            z zVar = new z(this);
            long j16 = tVar.f375031c + 50;
            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(zVar, j16, false);
            u0 u0Var3 = rd5.t0.f344539d;
            b0 b0Var = new b0(this);
            long j17 = tVar.f375031c + NetError.ERR_INVALID_URL;
            rd5.t0 t0Var3 = (rd5.t0) u0Var3;
            t0Var3.getClass();
            t0Var3.z(b0Var, j17, false);
            SnsMethodCalculate.markEndTimeMs("tryPlayLongPressAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        }
        SnsMethodCalculate.markEndTimeMs("checkStartShakeSimpleAnimation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return z16;
    }

    public int v() {
        uq3.t tVar;
        SnsMethodCalculate.markStartTimeMs("getLongPressAnimDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        uq3.w wVar = this.f153398v;
        if (wVar == null || (tVar = wVar.randomSpriteAnimInfo) == null) {
            SnsMethodCalculate.markEndTimeMs("getLongPressAnimDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return 0;
        }
        int i16 = tVar.f375031c;
        SnsMethodCalculate.markEndTimeMs("getLongPressAnimDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return i16;
    }

    public final Pair w() {
        v3 v3Var;
        int currentUnPickedNum;
        Pair pair;
        Pair pair2;
        SnsMethodCalculate.markStartTimeMs("getPickedStatusAndTitle", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.f153383g == null || this.C == null || (v3Var = this.H) == null) {
            SnsMethodCalculate.markEndTimeMs("getPickedStatusAndTitle", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getClickSource", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        int i16 = v3Var.f153243v;
        SnsMethodCalculate.markEndTimeMs("getClickSource", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardTitleComp");
        boolean zC = C();
        r3 r3Var = this.C;
        r3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getUnPickedCardNum", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        AdLandingPageRandomPickCardView adLandingPageRandomPickCardView = r3Var.f153204t;
        int unPickedCardNum = adLandingPageRandomPickCardView != null ? adLandingPageRandomPickCardView.getUnPickedCardNum() : 0;
        SnsMethodCalculate.markEndTimeMs("getUnPickedCardNum", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingRandomPickCardComp");
        com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = this.f153383g;
        b0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getLastUnPickedNum", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        AdLandingPagePickCardTipView adLandingPagePickCardTipView = b0Var.f153031y;
        if (adLandingPagePickCardTipView != null) {
            currentUnPickedNum = adLandingPagePickCardTipView.getCurrentUnPickedNum();
            SnsMethodCalculate.markEndTimeMs("getLastUnPickedNum", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
        } else {
            SnsMethodCalculate.markEndTimeMs("getLastUnPickedNum", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
            currentUnPickedNum = 0;
        }
        if (i16 == 1) {
            pair = new Pair(2, this.C.O());
        } else if (zC) {
            if (this.E != -1 || currentUnPickedNum > 0) {
                pair = new Pair(3, "");
            } else {
                pair2 = new Pair(1, this.C.O());
                pair = pair2;
            }
        } else if (currentUnPickedNum == unPickedCardNum) {
            pair2 = new Pair(1, this.C.O());
            pair = pair2;
        } else {
            pair = new Pair(0, this.C.O());
        }
        m2.j("AdLandingPageEggCardHelper", "getPickedStatusAndTitle, isAllRandomCardPicked is " + zC + ", clickSource is " + i16 + ", result action type is " + pair.first + ", and title is " + ((String) pair.second) + "unPickedNum is " + unPickedCardNum + ", and lastUnPickedNum is " + currentUnPickedNum, null);
        SnsMethodCalculate.markEndTimeMs("getPickedStatusAndTitle", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        return pair;
    }

    public final void x() {
        SnsMethodCalculate.markStartTimeMs("hideContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        try {
            c4 c4Var = this.K;
            if (c4Var != null && c4Var.isShowing()) {
                m2.j("AdLandingPageEggCardHelper", "hideContinuePickToast", null);
                this.K.dismiss();
            }
        } catch (Exception e16) {
            m2.e("AdLandingPageEggCardHelper", "hideContinuePickToast, exp=" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("hideContinuePickToast", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public final void y() {
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("inflateShakeCardView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        try {
            if (this.f153385i == null && (viewStub = (ViewStub) this.f153377a.findViewById(R.id.mql)) != null) {
                this.f153385i = (ShakeCardAnimView) viewStub.inflate();
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "inflateShakeCardView, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("inflateShakeCardView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }

    public final void z(ContentFragment contentFragment) {
        SnsMethodCalculate.markStartTimeMs("initEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        if (this.f153383g == null) {
            Iterator it = contentFragment.W().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0VarQ = com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0.Q((a2) it.next());
                if (b0VarQ != null) {
                    this.f153383g = b0VarQ;
                    SnsMethodCalculate.markStartTimeMs("setAdLandingPageEggCardHelper", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                    b0VarQ.D = this;
                    AdLandingPagePickCardTipView adLandingPagePickCardTipView = b0VarQ.f153031y;
                    if (adLandingPagePickCardTipView != null) {
                        adLandingPagePickCardTipView.setAdLandingPageEggCardHelper(this);
                    }
                    SnsMethodCalculate.markEndTimeMs("setAdLandingPageEggCardHelper", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                    com.tencent.mm.plugin.sns.ad.landingpage.component.comp.b0 b0Var = this.f153383g;
                    c0 c0Var = new c0(this);
                    b0Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("setRandomPickTipClickListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                    b0Var.F = c0Var;
                    SnsMethodCalculate.markEndTimeMs("setRandomPickTipClickListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingEggCardComponent");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("initEggCardComponent", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
    }
}
