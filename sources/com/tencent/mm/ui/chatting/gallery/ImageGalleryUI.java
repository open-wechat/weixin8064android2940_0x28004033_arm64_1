package com.tencent.mm.ui.chatting.gallery;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.IdUtil;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.events.ChattingUIPhotoInfoEvent;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.autogen.events.ReleaseDealQBarStrEvent;
import com.tencent.mm.autogen.events.ScanTranslationEvent;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.C2CImgWaitingTimeStruct;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.ImageFastEntryDetectStruct;
import com.tencent.mm.autogen.mmdata.rpt.SpamMediaToEmojiOPStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppScreenshotForwardExposeClickStruct;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.screenshot.AppBrandScreenshotInfo;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.scanner.word.ImageWordScanDetailEngine;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.repairer.config.chatting.RepairerConfigImageGalleryUIViewPager;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxChatSwitch;
import com.tencent.mm.repairer.config.global.RepairerConfigViewOriginMediaSwitch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.MMViewPager;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.ui.chatting.gallery.view.FullScreenStatusMaskView;
import com.tencent.mm.ui.chatting.viewitems.pi;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.report.KV17560Reporter;
import com.tencent.mm.ui.tools.ShowImageUI;
import com.tencent.mm.ui.tools.ShowVideoUI;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import dl.bt;
import dl.ie;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import nt0.kc;

@rg0.a2
@tw4.a(3)
@p55.d(0)
/* loaded from: classes3.dex */
public class ImageGalleryUI extends BaseMvvmActivity implements View.OnClickListener, io3.g {

    /* renamed from: m4 */
    public static final /* synthetic */ int f188615m4 = 0;
    public TextView A1;
    public io3.h A2;
    public boolean A3;
    public TextView B1;
    public volatile int B2;
    public View B3;
    public View C1;
    public boolean C2;
    public final mw4.a C3;
    public RedesignVideoPlayerSeekBar D1;
    public boolean D2;
    public final z7 D3;
    public LinearLayout E1;
    public int E2;
    public String E3;
    public LinearLayout F1;
    public int F2;
    public AppBrandOpenMaterialCollection F3;
    public View G1;
    public Bundle G2;
    public ra1.z0 G3;
    public long H1;
    public long H2;
    public a8 H3;
    public long I1;
    public String I2;
    public WxaInfo I3;
    public View J1;
    public boolean J2;
    public String J3;
    public View K;
    public boolean K1;
    public ImageView K2;
    public final tw4.t4 K3;
    public Drawable L;
    public View L1;
    public ImageView L2;
    public final IListener L3;
    public Button M;
    public View M1;
    public ImageView M2;
    public int M3;
    public Button N;
    public boolean N1;
    public ValueAnimator N2;
    public boolean N3;
    public ImageView O1;
    public Long O2;
    public boolean O3;
    public TextView P;
    public TouchMediaPreviewLayout P1;
    public Long P2;
    public boolean P3;
    public View Q;
    public com.tencent.mm.pluginsdk.model.j2 Q1;
    public Long Q2;
    public float Q3;
    public Button R;
    public int R1;
    public boolean R2;
    public int R3;
    public View S;
    public int S1;
    public boolean S2;
    public final ViewPager.OnPageChangeListener S3;
    public View T;
    public w80.g2 T2;
    public View T3;
    public View U;
    public final zx4.h U2;
    public TextView U3;
    public TextView V;
    public SettingsTranslateLanguageRequest V2;
    public TextView V3;
    public FullScreenStatusMaskView W;
    public FrameLayout W2;
    public MMNeat7extView W3;
    public MMPAGView X2;
    public View X3;
    public View Y;
    public t2 Y2;
    public View Y3;
    public WeImageView Z;
    public final boolean Z2;
    public ImageView Z3;

    /* renamed from: a2 */
    public boolean f188617a2;

    /* renamed from: a3 */
    public final boolean f188618a3;

    /* renamed from: a4 */
    public ImageView f188619a4;

    /* renamed from: b2 */
    public int f188620b2;

    /* renamed from: b3 */
    public com.tencent.mm.pluginsdk.model.d2 f188621b3;

    /* renamed from: b4 */
    public View f188622b4;

    /* renamed from: c3 */
    public tw4.e8 f188624c3;

    /* renamed from: c4 */
    public View f188625c4;

    /* renamed from: d2 */
    public com.tencent.mm.ui.tools.n3 f188626d2;

    /* renamed from: d3 */
    public final Runnable f188627d3;

    /* renamed from: d4 */
    public boolean f188628d4;

    /* renamed from: e */
    public String f188629e;

    /* renamed from: e2 */
    public boolean f188630e2;

    /* renamed from: e3 */
    public final Runnable f188631e3;

    /* renamed from: e4 */
    public final com.tencent.mm.sdk.platformtools.e4 f188632e4;

    /* renamed from: f */
    public String f188633f;

    /* renamed from: f2 */
    public boolean f188634f2;

    /* renamed from: f3 */
    public final zx4.u f188635f3;

    /* renamed from: f4 */
    public final HashMap f188636f4;

    /* renamed from: g */
    public boolean f188637g;

    /* renamed from: g2 */
    public com.tencent.mm.ui.widget.dialog.i1 f188638g2;

    /* renamed from: g3 */
    public final zx4.v f188639g3;

    /* renamed from: g4 */
    public final s65.v1 f188640g4;

    /* renamed from: h */
    public n0 f188641h;

    /* renamed from: h2 */
    public long f188642h2;

    /* renamed from: h3 */
    public final sa f188643h3;

    /* renamed from: h4 */
    public boolean f188644h4;

    /* renamed from: i */
    public long f188645i;

    /* renamed from: i2 */
    public zx4.y0 f188646i2;

    /* renamed from: i3 */
    public final zx4.c f188647i3;

    /* renamed from: i4 */
    public boolean f188648i4;

    /* renamed from: j2 */
    public final zx4.y0 f188649j2;

    /* renamed from: j3 */
    public long f188650j3;

    /* renamed from: j4 */
    public final com.tencent.mm.sdk.platformtools.q3 f188651j4;

    /* renamed from: k2 */
    public String f188652k2;

    /* renamed from: k3 */
    public ym3.c f188653k3;

    /* renamed from: k4 */
    public final HashSet f188654k4;

    /* renamed from: l1 */
    public View f188655l1;

    /* renamed from: l2 */
    public boolean f188656l2;

    /* renamed from: l3 */
    public final ym3.d f188657l3;

    /* renamed from: l4 */
    public boolean f188658l4;

    /* renamed from: m */
    public com.tencent.mm.plugin.webview.ui.tools.media.n0 f188659m;

    /* renamed from: m2 */
    public zx4.m0 f188660m2;

    /* renamed from: m3 */
    public final ym3.e f188661m3;

    /* renamed from: n */
    public i1 f188662n;

    /* renamed from: n2 */
    public zx4.t f188663n2;

    /* renamed from: n3 */
    public final IListener f188664n3;

    /* renamed from: o */
    public MMViewPager f188665o;

    /* renamed from: o2 */
    public int f188666o2;

    /* renamed from: o3 */
    public x7 f188667o3;

    /* renamed from: p */
    public wx4.n f188668p;

    /* renamed from: p0 */
    public View f188669p0;

    /* renamed from: p1 */
    public View f188670p1;

    /* renamed from: p2 */
    public xm3.p f188671p2;

    /* renamed from: p3 */
    public final com.tencent.mm.network.s0 f188672p3;

    /* renamed from: q1 */
    public View f188674q1;

    /* renamed from: q2 */
    public final zx4.u0 f188675q2;

    /* renamed from: q3 */
    public int f188676q3;

    /* renamed from: r */
    public RelativeLayout f188677r;

    /* renamed from: r1 */
    public View f188678r1;

    /* renamed from: r2 */
    public boolean f188679r2;

    /* renamed from: r3 */
    public int f188680r3;

    /* renamed from: s */
    public RelativeLayout f188681s;

    /* renamed from: s1 */
    public View f188682s1;

    /* renamed from: s2 */
    public boolean f188683s2;

    /* renamed from: s3 */
    public View f188684s3;

    /* renamed from: t */
    public boolean f188685t;

    /* renamed from: t1 */
    public MultiCodeMaskView f188686t1;

    /* renamed from: t2 */
    public boolean f188687t2;

    /* renamed from: t3 */
    public CheckBox f188688t3;

    /* renamed from: u */
    public boolean f188689u;

    /* renamed from: u1 */
    public View f188690u1;

    /* renamed from: u2 */
    public boolean f188691u2;

    /* renamed from: u3 */
    public View f188692u3;

    /* renamed from: v */
    public boolean f188693v;

    /* renamed from: v1 */
    public Button f188694v1;

    /* renamed from: v2 */
    public boolean f188695v2;

    /* renamed from: v3 */
    public boolean f188696v3;

    /* renamed from: w1 */
    public View f188698w1;

    /* renamed from: w2 */
    public boolean f188699w2;

    /* renamed from: w3 */
    public long f188700w3;

    /* renamed from: x0 */
    public t f188702x0;

    /* renamed from: x1 */
    public View f188703x1;

    /* renamed from: x2 */
    public boolean f188704x2;

    /* renamed from: x3 */
    public float f188705x3;

    /* renamed from: y0 */
    public TextView f188707y0;

    /* renamed from: y1 */
    public View f188708y1;

    /* renamed from: y2 */
    public int f188709y2;

    /* renamed from: y3 */
    public int f188710y3;

    /* renamed from: z1 */
    public LinearLayout f188712z1;

    /* renamed from: z2 */
    public int f188713z2;

    /* renamed from: z3 */
    public int f188714z3;

    /* renamed from: q */
    public boolean f188673q = false;

    /* renamed from: w */
    public boolean f188697w = false;

    /* renamed from: x */
    public boolean f188701x = false;

    /* renamed from: y */
    public boolean f188706y = true;

    /* renamed from: z */
    public final o2 f188711z = new o2();
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public long E = 0;
    public String F = "";
    public Bitmap G = null;
    public boolean H = false;
    public int I = 0;

    /* renamed from: J */
    public View f188616J = null;
    public boolean X = false;
    public int T1 = 0;
    public int U1 = 0;
    public int V1 = 0;
    public int W1 = 0;
    public int X1 = 0;
    public int Y1 = 0;
    public int Z1 = 0;

    /* renamed from: c2 */
    public boolean f188623c2 = false;

    /* renamed from: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$68 */
    public class AnonymousClass68 extends IListener<ScanTranslationResultEvent> {
        public AnonymousClass68(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1699517927;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ScanTranslationResultEvent scanTranslationResultEvent = (ScanTranslationResultEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "scanTranslationResult %d, %s", Integer.valueOf(scanTranslationResultEvent.f52085g.f212513a), Boolean.valueOf(scanTranslationResultEvent.f52085g.f212515c));
            com.tencent.mm.sdk.platformtools.x3.h(new l6(this, scanTranslationResultEvent));
            return true;
        }
    }

    /* renamed from: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$8 */
    public class AnonymousClass8 extends IListener<ChangeTranslateLanguageEvent> {
        public AnonymousClass8(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -348375692;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ChangeTranslateLanguageEvent changeTranslateLanguageEvent = (ChangeTranslateLanguageEvent) iEvent;
            ImageGalleryUI imageGalleryUI = ImageGalleryUI.this;
            SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = imageGalleryUI.V2;
            String str = settingsTranslateLanguageRequest == null ? null : settingsTranslateLanguageRequest.f63859e;
            com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
            String strValueOf = i8VarW == null ? null : String.valueOf(i8VarW.getMsgId());
            String strO2 = imageGalleryUI.o2();
            String str2 = strValueOf + strO2;
            Boolean boolB = imageGalleryUI.f188641h.B(i8VarW);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "changeTransLangListener, eventSessionId: " + changeTranslateLanguageEvent.f51382g.f212272a + ", requestSessionId: " + str + ", currentMsgId: " + strValueOf + ", currentImgPath: " + strO2 + ", currentMsgTranslateStatus: " + boolB, null);
            if (str != null && TextUtils.equals(str, changeTranslateLanguageEvent.f51382g.f212272a) && TextUtils.equals(str, str2) && Boolean.TRUE.equals(boolB)) {
                imageGalleryUI.V2 = null;
                if (com.tencent.mm.sdk.platformtools.i9.ContextTranslate.k(imageGalleryUI.getContext(), null)) {
                    ImageGalleryUI.Q6(imageGalleryUI, false);
                }
            }
            return false;
        }
    }

    public ImageGalleryUI() {
        new ArrayList();
        this.f188630e2 = false;
        this.f188634f2 = false;
        this.f188646i2 = new zx4.y0();
        this.f188649j2 = new zx4.y0();
        this.f188652k2 = null;
        this.f188656l2 = false;
        this.f188663n2 = new zx4.t();
        this.f188666o2 = 0;
        this.f188675q2 = new zx4.u0();
        this.f188683s2 = false;
        this.f188687t2 = false;
        this.f188691u2 = false;
        this.f188695v2 = false;
        this.f188704x2 = false;
        this.f188709y2 = -1;
        this.E2 = 0;
        this.F2 = 0;
        this.I2 = null;
        this.O2 = 0L;
        this.P2 = 0L;
        this.Q2 = 0L;
        this.R2 = true;
        this.S2 = true;
        this.U2 = new zx4.h();
        this.V2 = null;
        this.W2 = null;
        this.X2 = null;
        this.Z2 = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(1);
        this.f188618a3 = ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).da(2);
        this.f188621b3 = null;
        this.f188627d3 = new d4(this);
        this.f188631e3 = new o4(this);
        this.f188635f3 = new b5(this);
        this.f188639g3 = new n5(this);
        this.f188643h3 = new y5(this);
        this.f188647i3 = new p6(this);
        this.f188650j3 = 0L;
        this.f188653k3 = null;
        ((bo3.i) ((zm3.e) bv4.n0.c(zm3.e.class))).getClass();
        this.f188657l3 = new qn3.o();
        this.f188661m3 = new a7(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f188664n3 = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.8
            public AnonymousClass8(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChangeTranslateLanguageEvent changeTranslateLanguageEvent = (ChangeTranslateLanguageEvent) iEvent;
                ImageGalleryUI imageGalleryUI = ImageGalleryUI.this;
                SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = imageGalleryUI.V2;
                String str = settingsTranslateLanguageRequest == null ? null : settingsTranslateLanguageRequest.f63859e;
                com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
                String strValueOf = i8VarW == null ? null : String.valueOf(i8VarW.getMsgId());
                String strO2 = imageGalleryUI.o2();
                String str2 = strValueOf + strO2;
                Boolean boolB = imageGalleryUI.f188641h.B(i8VarW);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "changeTransLangListener, eventSessionId: " + changeTranslateLanguageEvent.f51382g.f212272a + ", requestSessionId: " + str + ", currentMsgId: " + strValueOf + ", currentImgPath: " + strO2 + ", currentMsgTranslateStatus: " + boolB, null);
                if (str != null && TextUtils.equals(str, changeTranslateLanguageEvent.f51382g.f212272a) && TextUtils.equals(str, str2) && Boolean.TRUE.equals(boolB)) {
                    imageGalleryUI.V2 = null;
                    if (com.tencent.mm.sdk.platformtools.i9.ContextTranslate.k(imageGalleryUI.getContext(), null)) {
                        ImageGalleryUI.Q6(imageGalleryUI, false);
                    }
                }
                return false;
            }
        };
        this.f188672p3 = new t3(this);
        this.f188676q3 = -1;
        this.f188680r3 = -1;
        this.f188696v3 = true;
        this.f188705x3 = 1.0f;
        this.f188710y3 = 0;
        this.f188714z3 = 0;
        this.A3 = false;
        new z4(this);
        this.C3 = new a5(this);
        this.D3 = new z7(this, null);
        this.E3 = null;
        this.F3 = null;
        this.G3 = null;
        this.H3 = null;
        this.I3 = null;
        this.J3 = null;
        this.K3 = new v5(this);
        this.L3 = new AnonymousClass68(b0Var2);
        this.M3 = 0;
        this.N3 = false;
        this.O3 = true;
        this.P3 = false;
        this.Q3 = -1.0f;
        this.R3 = 0;
        this.S3 = new o6(this);
        this.T3 = null;
        this.f188622b4 = null;
        this.f188625c4 = null;
        this.f188628d4 = false;
        this.f188632e4 = new com.tencent.mm.sdk.platformtools.e4(new w6(this), false);
        this.f188636f4 = new HashMap();
        this.f188640g4 = new x6(this);
        this.f188644h4 = false;
        this.f188648i4 = false;
        this.f188651j4 = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f188654k4 = new HashSet();
        this.f188658l4 = false;
    }

    public static void M6(ImageGalleryUI imageGalleryUI, boolean z16) throws Resources.NotFoundException {
        String str;
        Map mapC;
        if (imageGalleryUI.f188660m2 != null) {
            zx4.y0 y0Var = imageGalleryUI.f188646i2;
            y0Var.f448155e = z16;
            y0Var.f448160j = imageGalleryUI.getIntent().getBundleExtra("_stat_obj");
            Bundle bundle = imageGalleryUI.f188646i2.f448160j;
            if (bundle == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "addStatInfo4AppBrand, statObj is null", null);
                bundle = new Bundle();
                imageGalleryUI.f188646i2.f448160j = bundle;
            }
            if (1 == imageGalleryUI.f188713z2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "addStatInfo4AppBrand, from app brand", null);
                bundle.putInt("LaunchCodeScene_ScanScene", 5);
            } else if (imageGalleryUI.d8()) {
                String strX7 = imageGalleryUI.x7();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "addStatInfo4AppBrand, from chat, username: " + strX7, null);
                bundle.putInt("LaunchCodeScene_ScanScene", 1);
                bundle.putString("LaunchCodeScene_Username", strX7);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "addStatInfo4AppBrand, others", null);
            }
            int i16 = 2;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(imageGalleryUI.f188633f) || com.tencent.mm.storage.d3.E4(imageGalleryUI.f188629e)) {
                bundle.putInt("pay_qrcode_session_type", 2);
                bundle.putString("pay_qrcode_session_name", com.tencent.mm.sdk.platformtools.x8.K0(imageGalleryUI.f188633f) ? imageGalleryUI.f188629e : imageGalleryUI.f188633f);
                com.tencent.mm.storage.i8 i8VarY = imageGalleryUI.f188641h.y(imageGalleryUI.M3);
                bundle.putString("pay_qrcode_sender_username", i8VarY != null ? imageGalleryUI.R7(i8VarY, com.tencent.mm.storage.d3.E4(i8VarY.V0())) : null);
            } else {
                bundle.putInt("pay_qrcode_session_type", 1);
                bundle.putString("pay_qrcode_session_name", imageGalleryUI.f188629e);
                bundle.putString("pay_qrcode_sender_username", imageGalleryUI.f188629e);
            }
            bundle.putString("stat_chat_talker_username", imageGalleryUI.x7());
            com.tencent.mm.storage.i8 i8VarY2 = imageGalleryUI.f188641h.y(imageGalleryUI.M3);
            bundle.putString("stat_send_msg_user", i8VarY2 != null ? imageGalleryUI.R7(i8VarY2, com.tencent.mm.storage.d3.E4(i8VarY2.V0())) : null);
            zx4.y0 y0Var2 = imageGalleryUI.f188646i2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "talker: %s, chatroom: %s", imageGalleryUI.f188629e, imageGalleryUI.f188633f);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(imageGalleryUI.f188633f) && com.tencent.mm.storage.d3.E4(imageGalleryUI.f188633f)) {
                str = imageGalleryUI.f188633f;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(imageGalleryUI.f188629e)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "unknow source", null);
                i16 = -1;
                str = "";
            } else {
                if (nt0.b2.E(imageGalleryUI.f188629e)) {
                    String str2 = imageGalleryUI.f188629e;
                    Bundle bundle2 = y0Var2.f448160j;
                    if (bundle2 != null) {
                        bundle2.putString("img_gallery_talker", str2);
                    }
                    i16 = 4;
                } else if (!com.tencent.mm.storage.d3.E4(imageGalleryUI.f188629e)) {
                    i16 = 1;
                }
                str = imageGalleryUI.f188629e;
            }
            y0Var2.f448159i = i16;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            y0Var2.f448158h = str;
            zx4.y0 y0Var3 = imageGalleryUI.f188646i2;
            n0 n0Var = imageGalleryUI.f188641h;
            if (n0Var != null && n0Var.w() != null) {
                n0 n0Var2 = imageGalleryUI.f188641h;
                com.tencent.mm.modelimage.e0 e0VarX = n0Var2.x(n0Var2.w(), true);
                if (e0VarX != null && !com.tencent.mm.sdk.platformtools.x8.K0(e0VarX.f66897v) && (mapC = com.tencent.mm.sdk.platformtools.da.c(e0VarX.f66897v, "msg", null)) != null) {
                    y0Var3.f448161k = (String) mapC.get(".msg.img.$aeskey");
                    y0Var3.f448162l = (String) mapC.get(".msg.img.$cdnmidimgurl");
                }
            }
            zx4.m0 m0Var = imageGalleryUI.f188660m2;
            View viewC7 = imageGalleryUI.C7(imageGalleryUI.f188641h, imageGalleryUI.f188665o);
            zx4.y0 codeResult = imageGalleryUI.f188646i2;
            u5 u5Var = new u5(imageGalleryUI, z16);
            m0Var.getClass();
            kotlin.jvm.internal.o.g(codeResult, "codeResult");
            if (m0Var.f448097b) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageScanCodeManager", "handleCode  qBarDataList:" + codeResult.f448151a.size(), null);
                com.tencent.mm.plugin.scanner.b0.b(m0Var.f448096a, viewC7, codeResult.f448151a, 0, u5Var);
            }
        }
    }

    public static void N6(ImageGalleryUI imageGalleryUI) {
        if (imageGalleryUI.W2 == null) {
            imageGalleryUI.W2 = (FrameLayout) imageGalleryUI.findViewById(R.id.t7k);
        }
        if (imageGalleryUI.X2 == null) {
            imageGalleryUI.X2 = (MMPAGView) imageGalleryUI.findViewById(R.id.t7i);
            imageGalleryUI.X2.o(qy1.d.g().c(new RepairerConfigRfxChatSwitch()) == 1);
        }
        try {
            MMPAGView mMPAGView = imageGalleryUI.X2;
            if (mMPAGView != null) {
                mMPAGView.i(imageGalleryUI.f188640g4);
                imageGalleryUI.X2.n();
            }
        } catch (Throwable unused) {
        }
        MMViewPager mMViewPager = imageGalleryUI.f188665o;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(true);
            imageGalleryUI.f188706y = true;
        }
        FrameLayout frameLayout = imageGalleryUI.W2;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public static void O6(ImageGalleryUI imageGalleryUI) throws Resources.NotFoundException {
        int i16;
        t2 t2Var = imageGalleryUI.Y2;
        if (t2Var != null) {
            t2Var.f189355f = true;
            SparseArray sparseArray = t2Var.f189351b;
            int size = sparseArray.size();
            for (int i17 = 0; i17 < size; i17++) {
                sparseArray.keyAt(i17);
                ((h3) sparseArray.valueAt(i17)).h();
            }
            return;
        }
        int iC = nk.c(imageGalleryUI);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "%d handleVerticalUI image gallery ui isNavigationBarTint %b navBarHeight %d", Integer.valueOf(imageGalleryUI.hashCode()), Boolean.valueOf(imageGalleryUI.f188685t), Integer.valueOf(iC));
        View view = imageGalleryUI.T3;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, 0, 0);
            imageGalleryUI.T3.setLayoutParams(layoutParams);
        }
        int iF = is4.a.f(imageGalleryUI, R.dimen.dv);
        int iF2 = is4.a.f(imageGalleryUI, R.dimen.cn);
        int iF3 = is4.a.f(imageGalleryUI, R.dimen.cn);
        int iF4 = is4.a.f(imageGalleryUI, R.dimen.c9);
        boolean zI = w9.I();
        int iF5 = is4.a.f(imageGalleryUI, zI ? R.dimen.cs : R.dimen.cz);
        int i18 = iF * 2;
        imageGalleryUI.f188677r.setPadding(0, i18, 0, i18 + iC);
        imageGalleryUI.f188622b4.setPadding(iF2, iF, iF2, iF);
        imageGalleryUI.C = iF4;
        imageGalleryUI.D = iF2;
        imageGalleryUI.M7();
        if (imageGalleryUI.G1 == null) {
            return;
        }
        imageGalleryUI.M7();
        int id6 = imageGalleryUI.G1.getId();
        if (zI) {
            imageGalleryUI.L7();
            RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = imageGalleryUI.D1;
            if (redesignVideoPlayerSeekBar instanceof RedesignVideoPlayerSeekBarWithAnimation) {
                ((RedesignVideoPlayerSeekBarWithAnimation) redesignVideoPlayerSeekBar).setVertical(true);
            }
            i16 = 12;
        } else {
            i16 = 15;
        }
        imageGalleryUI.L7();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageGalleryUI.D1.getLayoutParams();
        layoutParams2.removeRule(1);
        layoutParams2.removeRule(0);
        int i19 = R.dimen.ci;
        if (zI) {
            layoutParams2.removeRule(2);
            layoutParams2.setMargins(0, 0, 0, 0);
            imageGalleryUI.L7();
            imageGalleryUI.D1.setPadding(iF2, 0, iF2, 0);
            imageGalleryUI.L7();
            imageGalleryUI.D1.setClipToPadding(false);
            imageGalleryUI.L7();
            imageGalleryUI.D1.setClipChildren(false);
            imageGalleryUI.L7();
            imageGalleryUI.D1.setLayoutParams(layoutParams2);
            imageGalleryUI.L7();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) imageGalleryUI.J1.getLayoutParams();
            layoutParams3.height = is4.a.f(imageGalleryUI, R.dimen.ci);
            imageGalleryUI.L7();
            imageGalleryUI.J1.setLayoutParams(layoutParams3);
        } else {
            layoutParams2.setMargins(iF2, iF5, iF2, 0);
            imageGalleryUI.L7();
            imageGalleryUI.D1.setLayoutParams(layoutParams2);
        }
        imageGalleryUI.L7();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) imageGalleryUI.M1.getLayoutParams();
        if (!zI) {
            i19 = R.dimen.c6;
        }
        layoutParams4.height = is4.a.h(imageGalleryUI, i19);
        layoutParams4.bottomMargin = iC;
        imageGalleryUI.L7();
        imageGalleryUI.M1.setLayoutParams(layoutParams4);
        if (zI) {
            ViewGroup viewGroup = (ViewGroup) imageGalleryUI.V.getParent();
            if (!viewGroup.equals(imageGalleryUI.f188677r)) {
                viewGroup.removeView(imageGalleryUI.V);
                imageGalleryUI.f188677r.addView(imageGalleryUI.V);
            }
        } else {
            ((RelativeLayout.LayoutParams) imageGalleryUI.V.getLayoutParams()).setMargins(0, i18, iF2, 0);
        }
        imageGalleryUI.M7();
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) imageGalleryUI.G1.getLayoutParams();
        layoutParams5.removeRule(i16);
        layoutParams5.removeRule(2);
        if (zI) {
            layoutParams5.addRule(3, R.id.s_i);
        } else {
            layoutParams5.addRule(3, R.id.ozz);
        }
        is4.a.f(imageGalleryUI, R.dimen.dv);
        layoutParams5.setMargins(0, 0, 0, 0);
        imageGalleryUI.M7();
        imageGalleryUI.G1.setLayoutParams(layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) imageGalleryUI.K.getLayoutParams();
        layoutParams6.addRule(3, id6);
        layoutParams6.setMargins(iF2, 0, 0, 0);
        layoutParams6.removeRule(i16);
        imageGalleryUI.K.setLayoutParams(layoutParams6);
        if (zI) {
            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) imageGalleryUI.V.getLayoutParams();
            layoutParams7.removeRule(2);
            layoutParams7.removeRule(6);
            layoutParams7.removeRule(12);
            layoutParams7.removeRule(21);
            layoutParams7.addRule(3, id6);
            if (Math.round(imageGalleryUI.V.getTextSize()) == 0) {
                imageGalleryUI.getResources().getDimensionPixelSize(R.dimen.ca);
            }
            layoutParams7.setMargins(iF2, 0, 0, 0);
            imageGalleryUI.V.setLayoutParams(layoutParams7);
            imageGalleryUI.V.setPadding(0, 0, 0, 0);
        }
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) imageGalleryUI.R.getLayoutParams();
        layoutParams8.addRule(3, id6);
        layoutParams8.setMargins(iF4, iF5, 0, 0);
        layoutParams8.removeRule(i16);
        imageGalleryUI.R.setLayoutParams(layoutParams8);
        RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) imageGalleryUI.M.getLayoutParams();
        layoutParams9.addRule(3, id6);
        layoutParams9.setMargins(iF2, 0, 0, 0);
        layoutParams9.removeRule(i16);
        imageGalleryUI.M.setLayoutParams(layoutParams9);
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) imageGalleryUI.N.getLayoutParams();
        layoutParams10.addRule(3, id6);
        layoutParams10.setMargins(iF2, 0, 0, 0);
        layoutParams10.removeRule(i16);
        imageGalleryUI.N.setLayoutParams(layoutParams10);
        RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) imageGalleryUI.Q.getLayoutParams();
        layoutParams11.addRule(3, id6);
        layoutParams11.setMargins(iF2, 0, 0, 0);
        layoutParams11.removeRule(i16);
        imageGalleryUI.Q.setLayoutParams(layoutParams11);
        RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) imageGalleryUI.S.getLayoutParams();
        layoutParams12.addRule(3, id6);
        layoutParams12.setMargins(iF2, 0, 0, 0);
        layoutParams12.removeRule(i16);
        imageGalleryUI.S.setLayoutParams(layoutParams12);
        imageGalleryUI.O7();
        RelativeLayout.LayoutParams layoutParams13 = (RelativeLayout.LayoutParams) imageGalleryUI.f188625c4.getLayoutParams();
        layoutParams13.addRule(3, id6);
        layoutParams13.setMargins(0, 0, iF2, 0);
        layoutParams13.removeRule(i16);
        imageGalleryUI.O7();
        imageGalleryUI.f188625c4.setLayoutParams(layoutParams13);
        RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) imageGalleryUI.f188669p0.getLayoutParams();
        layoutParams14.addRule(3, id6);
        layoutParams14.setMargins(0, 0, iF4, 0);
        layoutParams14.removeRule(i16);
        imageGalleryUI.f188669p0.setLayoutParams(layoutParams14);
        imageGalleryUI.J7();
        RelativeLayout.LayoutParams layoutParams15 = (RelativeLayout.LayoutParams) imageGalleryUI.Y.getLayoutParams();
        layoutParams15.addRule(3, id6);
        layoutParams15.setMargins(0, 0, iF4, 0);
        layoutParams15.removeRule(i16);
        imageGalleryUI.J7();
        imageGalleryUI.Y.setLayoutParams(layoutParams15);
        imageGalleryUI.F7();
        RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) imageGalleryUI.f188702x0.f189340a.getLayoutParams();
        layoutParams16.addRule(3, id6);
        layoutParams16.setMargins(0, 0, iF4, 0);
        layoutParams16.removeRule(i16);
        imageGalleryUI.F7();
        imageGalleryUI.f188702x0.f189340a.setLayoutParams(layoutParams16);
        RelativeLayout.LayoutParams layoutParams17 = (RelativeLayout.LayoutParams) imageGalleryUI.f188707y0.getLayoutParams();
        layoutParams17.setMargins(i18, 0, 0, iF * 3);
        imageGalleryUI.f188707y0.setLayoutParams(layoutParams17);
        imageGalleryUI.G7();
        RelativeLayout.LayoutParams layoutParams18 = (RelativeLayout.LayoutParams) imageGalleryUI.f188682s1.getLayoutParams();
        layoutParams18.addRule(3, id6);
        layoutParams18.setMargins(0, 0, iF4, 0);
        layoutParams18.removeRule(i16);
        imageGalleryUI.G7();
        imageGalleryUI.f188682s1.setLayoutParams(layoutParams18);
        int dimensionPixelSize = imageGalleryUI.getResources().getDimensionPixelSize(R.dimen.c9);
        if (imageGalleryUI.f188678r1 == null) {
            imageGalleryUI.f188678r1 = imageGalleryUI.findViewById(R.id.t7h);
        }
        RelativeLayout.LayoutParams layoutParams19 = (RelativeLayout.LayoutParams) imageGalleryUI.f188678r1.getLayoutParams();
        layoutParams19.addRule(3, id6);
        layoutParams19.setMargins(iF3, 0, dimensionPixelSize, 0);
        layoutParams19.removeRule(i16);
        layoutParams19.addRule(20);
        imageGalleryUI.i9();
        if (imageGalleryUI.H) {
            imageGalleryUI.H = false;
        }
    }

    public static void P6(ImageGalleryUI imageGalleryUI, long j16, String str) {
        if (zx4.d.f448040c) {
            imageGalleryUI.f188663n2.i(4, 2);
            imageGalleryUI.f188663n2.g(4, new q6(imageGalleryUI));
        }
        boolean z16 = zx4.d.f448041d;
        zx4.u0 u0Var = imageGalleryUI.f188675q2;
        if (!z16) {
            u0Var.getClass();
            zx4.r0 r0Var = new zx4.r0(imageGalleryUI.f188647i3, j16);
            ((rd5.t0) rd5.t0.f344539d).b(new zx4.q0(j16, str, r0Var), "search_preview_compute_phash");
            return;
        }
        zx4.c cVar = imageGalleryUI.f188647i3;
        u0Var.getClass();
        zx4.t0 t0Var = new zx4.t0(cVar, j16, System.currentTimeMillis(), u0Var, str);
        ((rd5.t0) rd5.t0.f344539d).b(new zx4.q0(j16, str, t0Var), "search_preview_compute_phash");
    }

    public static void Q6(ImageGalleryUI imageGalleryUI, boolean z16) {
        String strO2 = imageGalleryUI.o2();
        int i16 = imageGalleryUI.F2;
        if ((i16 == 0 || i16 == 2) && !com.tencent.mm.sdk.platformtools.x8.K0(strO2)) {
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55480d = imageGalleryUI.F2 == 2 ? 1L : 0L;
            galleryTranslateReportStruct.f55481e = 3L;
            galleryTranslateReportStruct.f55482f = z16 ? 10L : 4L;
            com.tencent.mm.modelimage.e0 e0VarV = w1.v(imageGalleryUI.f188641h.w());
            if (e0VarV != null) {
                galleryTranslateReportStruct.q(e0VarV.f());
                galleryTranslateReportStruct.p(e0VarV.d());
            }
            galleryTranslateReportStruct.k();
            imageGalleryUI.B2 = (int) (nt0.w1.s().hashCode() + System.currentTimeMillis());
            gl.s9 s9VarIa = ((com.tencent.mm.plugin.scanner.p0) ((com.tencent.mm.plugin.scanner.y) bv4.n0.c(com.tencent.mm.plugin.scanner.y.class))).Ia(strO2);
            String strC = com.tencent.mm.sdk.platformtools.k2.c(imageGalleryUI);
            if (s9VarIa != null && TextUtils.equals(s9VarIa.field_toLang, strC) && com.tencent.mm.vfs.w6.k(s9VarIa.field_resultFile)) {
                if (imageGalleryUI.f188641h.y(imageGalleryUI.M3) != null) {
                    n0 n0Var = imageGalleryUI.f188641h;
                    n0Var.S(n0Var.w(), true, imageGalleryUI.M3);
                    imageGalleryUI.Z6(imageGalleryUI.f188641h.w(), true);
                    return;
                }
                return;
            }
            if (rg0.j1.d().o() == 6 || rg0.j1.d().o() == 4) {
                imageGalleryUI.F2 = 1;
                n0 n0Var2 = imageGalleryUI.f188641h;
                if (n0Var2 != null) {
                    a25.q qVar = n0Var2.f189155w;
                    int iA7 = imageGalleryUI.A7();
                    b25.k0 k0Var = new b25.k0(true);
                    qVar.getClass();
                    a25.o oVarA = qVar.a(iA7);
                    if (oVarA != null) {
                        oVarA.d(iA7, k0Var);
                    }
                }
                imageGalleryUI.j9();
            } else {
                tw4.e1.r(imageGalleryUI, imageGalleryUI.getString(R.string.wu), "");
                imageGalleryUI.q7(false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "try to translate img %s, sessionId %d", strO2, Integer.valueOf(imageGalleryUI.B2));
            ScanTranslationEvent scanTranslationEvent = new ScanTranslationEvent();
            bt btVar = scanTranslationEvent.f52084g;
            btVar.f212438a = z16 ? 7 : 1;
            btVar.f212440c = strO2;
            btVar.f212439b = imageGalleryUI.B2;
            scanTranslationEvent.e();
        }
    }

    public static void R6(final ImageGalleryUI imageGalleryUI) {
        final com.tencent.mm.storage.i8 i8VarY = imageGalleryUI.f188641h.y(imageGalleryUI.f188665o.getCurrentItem());
        u40.s sVar = (u40.s) ((v40.v) bv4.n0.c(v40.v.class));
        sVar.getClass();
        if (i8VarY != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("view_sys_album_pic", "view_clk", sVar.ma(i8VarY), 32337);
        }
        PInt pInt = new PInt();
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        final oh5.l lVarMa = ((u40.u) wVar).ma(i8VarY, 2, pInt);
        if (qy1.d.g().c(new RepairerConfigViewOriginMediaSwitch()) == 1 && pInt.value == 1) {
            pInt.value = -2;
        }
        if (pInt.value == -2) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.d(imageGalleryUI, "android.permission.READ_EXTERNAL_STORAGE", true)) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Jb(i8VarY, false, 2);
                tw4.e1.B(imageGalleryUI, imageGalleryUI.getString(R.string.o2l), imageGalleryUI.getString(R.string.hht), imageGalleryUI.getString(R.string.g6z), imageGalleryUI.getString(R.string.fic), false, new i7(imageGalleryUI), null);
                return;
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$v
            @Override // java.lang.Runnable
            public final void run() {
                ImageGalleryUI imageGalleryUI2 = this.f188748d;
                if (imageGalleryUI2.N1 || imageGalleryUI2.isFinishing() || imageGalleryUI2.isDestroyed()) {
                    return;
                }
                oh5.l lVar = lVarMa;
                boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0((String) lVar.f319907d);
                com.tencent.mm.storage.i8 i8Var = i8VarY;
                if (zK0) {
                    v40.w wVar2 = (v40.w) bv4.n0.c(v40.w.class);
                    v40.a[] aVarArr2 = v40.a.f378199d;
                    ((u40.u) wVar2).Ba(i8Var, 2);
                    int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(imageGalleryUI2);
                    b4Var.f198353c = imageGalleryUI2.getText(R.string.o27);
                    b4Var.c();
                    imageGalleryUI2.h9();
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Jb(i8Var, false, 1);
                    return;
                }
                aw0.t2 t2VarG = aw0.b3.g(i8Var.I0());
                int duration = t2VarG == null ? imageGalleryUI2.f188641h.v().f188966p.getDuration() / 1000 : t2VarG.f9976m;
                Intent intent = new Intent(imageGalleryUI2, (Class<?>) ShowVideoUI.class);
                intent.putExtra("KEY_PATH", (String) lVar.f319907d);
                intent.putExtra("KEY_URI_ID", (Serializable) lVar.f319908e);
                intent.putExtra("KEY_THUMB_PATH", ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false));
                intent.putExtra("KEY_VIDEO_DURATION", duration);
                intent.putExtra("KEY_EXTERNAL_ORIGIN_VIDEO", true);
                intent.putExtra("KEY_FAVORITE", true);
                intent.putExtra("KEY_VIDEO_FILE_NAME", i8Var.I0());
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(imageGalleryUI2, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "lambda$previewExternalVideo$15", "(Lkotlin/Pair;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                imageGalleryUI2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(imageGalleryUI2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "lambda$previewExternalVideo$15", "(Lkotlin/Pair;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                imageGalleryUI2.overridePendingTransition(R.anim.e0, R.anim.e1);
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Jb(i8Var, true, 0);
            }
        });
    }

    public static void S6(ImageGalleryUI imageGalleryUI) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        n0 n0Var;
        com.tencent.mm.modelimage.e0 e0VarV;
        ym3.c cVar = imageGalleryUI.f188653k3;
        if ((cVar != null && ((qn3.l) cVar).c()) || (n0Var = imageGalleryUI.f188641h) == null || imageGalleryUI.F2 == 1) {
            return;
        }
        if (Boolean.TRUE.equals(n0Var.B(n0Var.w()))) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) imageGalleryUI, 0, true);
            i1Var.f198461i = new g5(imageGalleryUI);
            i1Var.f198469q = imageGalleryUI.K3;
            i1Var.u();
            return;
        }
        imageGalleryUI.f188701x = true;
        int i16 = imageGalleryUI.F2;
        if (i16 == 0 || i16 == 2) {
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55480d = imageGalleryUI.F2 == 2 ? 1L : 0L;
            galleryTranslateReportStruct.f55481e = 1L;
            galleryTranslateReportStruct.f55482f = 4L;
            n0 n0Var2 = imageGalleryUI.f188641h;
            if (n0Var2 != null && (e0VarV = w1.v(n0Var2.w())) != null) {
                galleryTranslateReportStruct.q(e0VarV.f());
                galleryTranslateReportStruct.p(e0VarV.d());
            }
            galleryTranslateReportStruct.k();
        }
        imageGalleryUI.o9(imageGalleryUI.o2());
        imageGalleryUI.R3 = 1;
        imageGalleryUI.d9(true);
    }

    public static View T6(ImageGalleryUI imageGalleryUI, n0 n0Var, MMViewPager mMViewPager) {
        imageGalleryUI.getClass();
        if (n0Var == null || mMViewPager == null || n0Var.w() == null) {
            return null;
        }
        if (n0Var.w().L2() || n0Var.w().r2()) {
            return n0Var.f(mMViewPager.getCurrentItem(), false);
        }
        return null;
    }

    public final int A7() {
        return this.f188665o.getCurrentItem();
    }

    public final void A8(String str) {
        n0 n0Var = this.f188641h;
        if (n0Var == null || n0Var.W(A7())) {
            return;
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).sa(this, this.f188641h.w(), 1, str);
    }

    public final View B7(n0 n0Var, MMViewPager mMViewPager) {
        if (n0Var == null || mMViewPager == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "%d get current view but adapter or gallery is null", Integer.valueOf(hashCode()));
            return null;
        }
        if (n0Var.w() == null) {
            return null;
        }
        if (n0Var.w().L2() || n0Var.w().r2()) {
            MultiTouchImageView multiTouchImageViewC = n0Var.c(mMViewPager.getCurrentItem(), true);
            return multiTouchImageViewC == null ? n0Var.f(mMViewPager.getCurrentItem(), true) : multiTouchImageViewC;
        }
        if (n0Var.w().isVideo() || n0Var.w().X2() || n0Var.w().P2()) {
            return n0Var.D(mMViewPager.getCurrentItem());
        }
        return null;
    }

    public final void B8() {
        t2 t2Var = this.Y2;
        if (t2Var != null) {
            t2Var.d(new di5.l() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$l
                @Override // di5.l
                public final Object invoke(Object obj) {
                    int i16 = ImageGalleryUI.f188615m4;
                    return this.f188738d.C8((String) obj);
                }
            });
            return;
        }
        View view = this.f188670p1;
        if (view != null && view.getVisibility() == 0) {
            C8("pic_video_read_origin");
        }
        Button button = this.f188694v1;
        if (button != null && button.getVisibility() == 0) {
            C8("pic_video_full_image");
        }
        Button button2 = this.M;
        if (button2 != null && button2.getVisibility() == 0) {
            C8("pic_video_full_image");
        }
        View view2 = this.f188625c4;
        if (view2 != null && view2.getVisibility() == 0) {
            C8("pic_video_three_dot");
        }
        View view3 = this.f188622b4;
        if (view3 != null && view3.getVisibility() == 0) {
            C8("pic_video_close");
        }
        t tVar = this.f188702x0;
        if (tVar != null && tVar.f189340a.getVisibility() == 0) {
            C8("pic_video_save");
        }
        View view4 = this.f188708y1;
        if (view4 != null && view4.getVisibility() == 0) {
            C8("pic_video_save");
        }
        View view5 = this.f188669p0;
        if (view5 != null && view5.getVisibility() == 0) {
            C8("pic_video_forward");
        }
        if (this.Y != null) {
            C8("pic_video_wall");
        }
        if (w9.I() && e8()) {
            C8("video_speed");
            C8("video_play_btn");
        }
    }

    public final View C7(n0 n0Var, MMViewPager mMViewPager) {
        l43.p pVar;
        z43.a aVar;
        z43.c cVarK2;
        View viewB7 = B7(n0Var, mMViewPager);
        if (viewB7 != null) {
            return viewB7;
        }
        if (n0Var != null && mMViewPager != null) {
            a25.o oVarA = n0Var.f189155w.a(mMViewPager.getCurrentItem());
            viewB7 = (oVarA == null || (pVar = oVarA.f844n) == null || (aVar = (z43.a) pVar.c(kotlin.jvm.internal.i0.a(z43.a.class))) == null || (cVarK2 = aVar.k2()) == null) ? null : cVarK2.getView();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "findOCRTargetView: " + viewB7, null);
        }
        if (viewB7 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "%d getCurrentViewForOCR null", Integer.valueOf(hashCode()));
        }
        return viewB7;
    }

    public final oh5.f0 C8(String str) {
        n0 n0Var = this.f188641h;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (n0Var == null || n0Var.W(A7())) {
            return f0Var;
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).ya(this, this.f188641h.w(), 1, str);
        return f0Var;
    }

    public int D7(long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.I2)) {
            return 0;
        }
        try {
            int iZ = aw0.b3.z(j16, this.I2, -1);
            if (iZ != -1) {
                return iZ;
            }
            this.I2 = null;
            return 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "get enter video op code error : " + e16.toString(), null);
            return 0;
        }
    }

    public final void D8() {
        t2 t2Var = this.Y2;
        if (t2Var != null) {
            t2Var.d(new di5.l() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$m
                @Override // di5.l
                public final Object invoke(Object obj) {
                    int i16 = ImageGalleryUI.f188615m4;
                    return this.f188739d.E8((String) obj);
                }
            });
            return;
        }
        if (this.f188694v1 != null) {
            E8("pic_video_full_image");
        }
        if (this.M != null) {
            E8("pic_video_full_image");
        }
        if (this.f188625c4 != null) {
            E8("pic_video_three_dot");
        }
        if (this.f188622b4 != null) {
            E8("pic_video_close");
        }
        if (this.f188702x0 != null) {
            E8("pic_video_save");
        }
        if (this.f188708y1 != null) {
            E8("pic_video_save");
        }
        if (this.f188669p0 != null) {
            E8("pic_video_forward");
        }
        if (this.Y != null) {
            E8("pic_video_wall");
        }
        E8("pic_video_read_origin");
        E8("pic_video_miniapp");
        if (w9.I() && e8()) {
            E8("video_speed");
            E8("video_play_btn");
        }
    }

    public final w80.x1 E7(String str) {
        if (!(!com.tencent.mm.sdk.platformtools.x8.K0(this.f188633f) || com.tencent.mm.storage.d3.E4(this.f188629e))) {
            String str2 = this.f188629e;
            w80.x1 x1Var = new w80.x1(str);
            x1Var.f389784b = 1;
            x1Var.f389785c = str2;
            x1Var.f389787e = str2;
            return x1Var;
        }
        String str3 = com.tencent.mm.sdk.platformtools.x8.K0(this.f188633f) ? this.f188629e : this.f188633f;
        String str4 = this.f188629e;
        w80.x1 x1Var2 = new w80.x1(str);
        x1Var2.f389784b = 2;
        x1Var2.f389785c = str3;
        x1Var2.f389787e = str4;
        return x1Var2;
    }

    public final oh5.f0 E8(String str) {
        n0 n0Var = this.f188641h;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (n0Var == null || n0Var.W(A7())) {
            return f0Var;
        }
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ba(this, this.f188641h.w(), 1, str);
        return f0Var;
    }

    public final ImageGalleryUI F7() {
        if (this.f188702x0 == null) {
            this.f188702x0 = new t(findViewById(R.id.d2y));
        }
        return this;
    }

    public final void F8() {
        int i16 = 1;
        boolean zV7 = V7(1);
        boolean zV72 = V7(2);
        if (zV7 && zV72) {
            i16 = 4;
        } else if (zV7) {
            i16 = 3;
        } else if (zV72) {
            i16 = 2;
        }
        ImageFastEntryDetectStruct imageFastEntryDetectStruct = this.U2.f448069a;
        if (imageFastEntryDetectStruct != null) {
            imageFastEntryDetectStruct.f55630h = i16;
        }
        if (imageFastEntryDetectStruct != null) {
            imageFastEntryDetectStruct.k();
        }
    }

    public final ImageGalleryUI G7() {
        if (this.f188682s1 == null) {
            this.f188682s1 = findViewById(R.id.r_9);
        }
        return this;
    }

    public void G8(long j16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.I2) || j16 == 0) {
            return;
        }
        if (this.J2) {
            this.I2 = aw0.b3.c(j16, 3);
        } else if (aw0.b3.z(j16, this.I2, -1) == -1) {
            this.I2 = null;
        }
    }

    public final ImageGalleryUI H7() {
        if (this.f188674q1 == null) {
            View viewFindViewById = findViewById(R.id.gi1);
            this.f188674q1 = viewFindViewById;
            Button button = (Button) viewFindViewById.findViewById(R.id.t7o);
            button.getPaint().setFakeBoldText(true);
            button.setTextSize(1, Math.min(1.125f, is4.a.q(this)) * 12.0f);
        }
        return this;
    }

    public void H8(int i16) {
        if (A7() == i16) {
            t2 t2Var = this.Y2;
            if (t2Var != null) {
                t2.a(t2Var, new ImageGalleryUI$$d0());
                return;
            }
            F7();
            t tVar = this.f188702x0;
            tVar.getClass();
            tVar.a(r.f189288d);
        }
    }

    public final ImageGalleryUI I7() {
        if (this.f188670p1 == null) {
            View viewFindViewById = findViewById(R.id.t7f);
            this.f188670p1 = viewFindViewById;
            if (viewFindViewById != null) {
                Button button = (Button) viewFindViewById.findViewById(R.id.t7g);
                this.f188670p1.setOutlineProvider(new z3(this));
                TextPaint paint = button.getPaint();
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                paint.setStrokeWidth(0.8f);
                button.setGravity(16);
            }
        }
        return this;
    }

    public final BizScreenshotMsgInfo I8() {
        n0 n0Var = this.f188641h;
        if (n0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveBizScreenshotMsgInfo, adapter is null", null);
            return null;
        }
        com.tencent.mm.storage.i8 i8VarW = n0Var.w();
        if (i8VarW != null) {
            return J8(i8VarW);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveBizScreenshotMsgInfo, msgInfo is null", null);
        return null;
    }

    public final ImageGalleryUI J7() {
        if (this.Y == null) {
            this.Y = findViewById(R.id.dgu);
        }
        return this;
    }

    public final BizScreenshotMsgInfo J8(com.tencent.mm.storage.i8 i8Var) {
        BizScreenshotMsgInfo bizScreenshotMsgInfoC = BizScreenshotMsgInfo.f67108m.c(i8Var.j());
        if (bizScreenshotMsgInfoC == null || !bizScreenshotMsgInfoC.a()) {
            return null;
        }
        return bizScreenshotMsgInfoC;
    }

    public final ImageGalleryUI K7() {
        if (this.f188690u1 == null) {
            View viewFindViewById = findViewById(R.id.h9b);
            this.f188690u1 = viewFindViewById;
            this.f188694v1 = (Button) viewFindViewById.findViewById(R.id.cnb);
            this.f188698w1 = this.f188690u1.findViewById(R.id.cnc);
            this.f188703x1 = this.f188690u1.findViewById(R.id.cnd);
            this.f188708y1 = this.f188690u1.findViewById(R.id.spp);
            this.B1 = (TextView) this.f188690u1.findViewById(R.id.spk);
            LinearLayout linearLayout = (LinearLayout) this.f188690u1.findViewById(R.id.spr);
            this.f188712z1 = linearLayout;
            this.A1 = (TextView) linearLayout.findViewById(R.id.sps);
            TextView textView = (TextView) this.f188708y1.findViewById(R.id.spq);
            TextView textView2 = (TextView) this.f188698w1.findViewById(R.id.spl);
            this.f188694v1.getPaint().setFakeBoldText(true);
            textView2.getPaint().setFakeBoldText(true);
            this.A1.getPaint().setFakeBoldText(true);
            this.B1.getPaint().setFakeBoldText(true);
            textView.getPaint().setFakeBoldText(true);
            float fMin = Math.min(1.125f, is4.a.q(this));
            float f16 = 12.0f * fMin;
            this.f188694v1.setTextSize(1, f16);
            textView2.setTextSize(1, f16);
            textView.setTextSize(1, f16);
            this.B1.setTextSize(1, fMin * 14.0f);
            this.A1.setTextSize(1, f16);
        }
        return this;
    }

    public final SourceImgInfo K8() {
        n0 n0Var = this.f188641h;
        if (n0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveImgSrcInfo, adapter is null", null);
            return null;
        }
        com.tencent.mm.storage.i8 i8VarW = n0Var.w();
        if (i8VarW != null) {
            return L8(i8VarW);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveImgSrcInfo, msgInfo is null", null);
        return null;
    }

    public ImageGalleryUI L7() {
        if (this.D1 == null) {
            if (w9.I()) {
                RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = (RedesignVideoPlayerSeekBar) t2.a(this.Y2, new ImageGalleryUI$$b0());
                this.D1 = redesignVideoPlayerSeekBar;
                if (redesignVideoPlayerSeekBar == null) {
                    this.D1 = (RedesignVideoPlayerSeekBar) findViewById(R.id.s_i);
                }
                RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation = (RedesignVideoPlayerSeekBarWithAnimation) this.D1;
                TextView textView = redesignVideoPlayerSeekBarWithAnimation.speedRatioTextView;
                if (textView != null) {
                    w9(textView, "video_speed_select");
                }
                ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
                redesignVideoPlayerSeekBarWithAnimation.F(redesignVideoPlayerSeekBarWithAnimation.getLightStyle());
                redesignVideoPlayerSeekBarWithAnimation.setExtendPlayBtnClick(true);
                redesignVideoPlayerSeekBarWithAnimation.setPlayerUIReporter(new u3(this));
            } else {
                this.D1 = (RedesignVideoPlayerSeekBar) findViewById(R.id.ozz);
            }
            this.M1 = findViewById(R.id.oeq);
            this.D1.setPlayBtnOnClickListener(this);
        }
        if (w9.I()) {
            if (this.J1 == null) {
                View viewFindViewById = findViewById(R.id.s_g);
                this.J1 = viewFindViewById;
                w9(viewFindViewById, "video_perator_panel");
                if (this.Y2 != null) {
                    View view = this.J1;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "getFooterRootVideo", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryUI;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "getFooterRootVideo", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryUI;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.J1.setOnTouchListener(new v3(this));
            }
            y8(this.J1);
            if (this.L1 == null) {
                View viewFindViewById2 = findViewById(R.id.oy4);
                this.L1 = viewFindViewById2;
                w9(viewFindViewById2, "video_play_pause_area");
                if (this.Y2 != null) {
                    View view2 = this.L1;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "getFooterRootVideo", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryUI;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "getFooterRootVideo", "()Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryUI;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.L1.setOnClickListener(new w3(this));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.L1, new x3(this));
                this.L1.setClickable(false);
            }
            y8(this.L1);
        }
        return this;
    }

    public final SourceImgInfo L8(com.tencent.mm.storage.i8 i8Var) {
        SourceImgInfo sourceImgInfo;
        String strJ = i8Var.j();
        boolean z16 = false;
        if (strJ == null || strJ.length() == 0) {
            sourceImgInfo = null;
        } else {
            un4.j jVar = new un4.j();
            jVar.fromXml(strJ);
            String strM = jVar.m();
            if (strM == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceImgInfo", "from, ImgSourceUrl is null", null);
                sourceImgInfo = null;
            } else {
                sourceImgInfo = new SourceImgInfo(strM, jVar.k());
            }
        }
        if (sourceImgInfo != null) {
            if (sourceImgInfo.f67118e != 0 && sourceImgInfo.f67117d != null) {
                z16 = true;
            }
            if (z16) {
                return sourceImgInfo;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveImgSrcInfo, not valid", null);
            return null;
        }
        String str = i8Var.G;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveImgSrcInfo, msgSrcStr is null", null);
            return null;
        }
        un4.b bVar = new un4.b();
        bVar.fromXml(str);
        if (bVar.r() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveImgSrcInfo, get null", null);
            return null;
        }
        un4.j jVarR = bVar.r();
        if (jVarR == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceImgInfo", "from, msgSourceImgInfo is null", null);
            return null;
        }
        String strM2 = jVarR.m();
        if (strM2 != null) {
            return new SourceImgInfo(strM2, jVarR.k());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceImgInfo", "from, ImgSourceUrl is null", null);
        return null;
    }

    public final ImageGalleryUI M7() {
        if (this.G1 == null) {
            this.G1 = findViewById(R.id.t9x);
        }
        return this;
    }

    public final WxaInfo M8() {
        n0 n0Var = this.f188641h;
        if (n0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveWxaInfo, adapter is null", null);
            return null;
        }
        com.tencent.mm.storage.i8 i8VarW = n0Var.w();
        if (i8VarW != null) {
            return N8(i8VarW);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveWxaInfo, msgInfo is null", null);
        return null;
    }

    public final int N7(com.tencent.mm.modelimage.e0 e0Var) {
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(e0Var.f66897v, "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "parse cdnInfo failed. [%s]", e0Var.f66897v);
            return -1;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.img.$hdlength"), 0);
        return iO == 0 ? com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.img.$tphdlength"), 0) : iO;
    }

    public final WxaInfo N8(com.tencent.mm.storage.i8 i8Var) {
        String strJ = i8Var.j();
        dv0.o2 o2Var = WxaInfo.f67119n;
        WxaInfo wxaInfoB = o2Var.b(strJ);
        if (wxaInfoB != null) {
            if (wxaInfoB.f67125i != 1) {
                ((com.tencent.mm.plugin.appbrand.screenshot.j) ((com.tencent.mm.plugin.appbrand.service.o4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.o4.class))).getClass();
                if (!((Boolean) ((oh5.n) com.tencent.mm.plugin.appbrand.screenshot.i.f83387a).getValue()).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveWxaInfo, AppBrandScreenshotForwardService has disabled", null);
                    return null;
                }
            }
            return wxaInfoB;
        }
        String str = i8Var.G;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveWxaInfo, msgSrcStr is null", null);
            return null;
        }
        un4.b bVar = new un4.b();
        bVar.fromXml(str);
        if (bVar.y() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveWxaInfo, get null", null);
            return null;
        }
        if (bVar.y().o() != 1) {
            ((com.tencent.mm.plugin.appbrand.screenshot.j) ((com.tencent.mm.plugin.appbrand.service.o4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.o4.class))).getClass();
            if (!((Boolean) ((oh5.n) com.tencent.mm.plugin.appbrand.screenshot.i.f83387a).getValue()).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "resolveWxaInfo, AppBrandScreenshotForwardService has disabled", null);
                return null;
            }
        }
        return o2Var.a(bVar.y());
    }

    public final ImageGalleryUI O7() {
        if (this.f188625c4 == null) {
            this.f188625c4 = findViewById(R.id.spo);
        }
        return this;
    }

    public final void O8() throws Exception {
        int height;
        int i16;
        int i17;
        int i18;
        int i19;
        int height2;
        View view;
        tw4.f0 f0Var;
        if (this.f188697w || this.f188641h == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "isRunningExitAnimation", null);
            return;
        }
        q7(true);
        Y6();
        if (this.f188689u) {
            finish();
            tw4.f.h(getContext());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "runExitAnimation", null);
        int width = this.f188665o.getWidth() / 2;
        int height3 = this.f188665o.getHeight() / 2;
        this.f188641h.f189143h.f188934f = false;
        if (i8() && (this.Y2 == null || A7() == g1.f188928o)) {
            i19 = this.Y1;
            height2 = this.Z1;
            i18 = this.X1;
            height = this.W1;
        } else if (this.f188683s2) {
            GalleryPhotoInfoEvent galleryPhotoInfoEvent = new GalleryPhotoInfoEvent();
            galleryPhotoInfoEvent.f51700g.f213028c = this.f188641h.y(this.f188665o.getCurrentItem()).getMsgId();
            galleryPhotoInfoEvent.e();
            ie ieVar = galleryPhotoInfoEvent.f51701h;
            int i26 = ieVar.f213149c;
            int i27 = ieVar.f213150d;
            int i28 = ieVar.f213147a;
            height = ieVar.f213148b;
            i19 = i26;
            height2 = i27;
            i18 = i28;
        } else {
            com.tencent.mm.storage.i8 i8VarY = this.f188641h.y(this.f188665o.getCurrentItem());
            if (i8VarY != null) {
                ChattingUIPhotoInfoEvent chattingUIPhotoInfoEvent = new ChattingUIPhotoInfoEvent();
                chattingUIPhotoInfoEvent.f51390g.f213120a = i8VarY;
                chattingUIPhotoInfoEvent.e();
                dl.j2 j2Var = chattingUIPhotoInfoEvent.f51391h;
                i16 = j2Var.f213225c;
                int i29 = j2Var.f213226d;
                int i36 = j2Var.f213223a;
                height = j2Var.f213224b;
                width = i36;
                i17 = i29;
            } else {
                height = height3;
                i16 = 0;
                i17 = 0;
            }
            if (width == 0 && height == 0) {
                width = this.f188665o.getWidth() / 2;
                height = this.f188665o.getHeight() / 2;
            } else if (i8VarY != null) {
                if (i8VarY.J0() == 0) {
                    this.U1 = is4.a.b(getContext(), 5);
                }
                if (i8VarY.J0() == 1) {
                    this.V1 = is4.a.b(getContext(), 5);
                }
            }
            i18 = width;
            i19 = i16;
            height2 = i17;
        }
        this.R1 = this.f188665o.getWidth();
        this.S1 = this.f188665o.getHeight();
        if (this.f188641h.w() != null) {
            if (this.f188641h.w().X2() || this.f188641h.w().isVideo() || this.f188641h.w().P2()) {
                this.S1 = (int) ((this.R1 / i19) * height2);
            }
            if ((this.f188641h.w().L2() || this.f188641h.w().r2()) && (f0Var = (tw4.f0) B7(this.f188641h, this.f188665o)) != null) {
                int imageWidth = (int) ((this.R1 / f0Var.getImageWidth()) * f0Var.getImageHeight());
                this.S1 = imageWidth;
                if (imageWidth > this.f188665o.getHeight()) {
                    if (this.S1 < this.f188665o.getHeight() * 1.5d) {
                        if (this.f188683s2) {
                            this.T1 = this.S1 - this.f188665o.getHeight();
                        } else {
                            height2 = (this.f188665o.getHeight() * height2) / this.S1;
                        }
                    }
                    this.S1 = this.f188665o.getHeight();
                }
                if (f0Var instanceof WxImageView) {
                    ((WxImageView) f0Var).setDrawFullSampleSizeBitmap(true);
                }
            }
        }
        com.tencent.mm.ui.tools.n3 n3Var = this.f188626d2;
        int i37 = this.U1;
        int i38 = this.V1;
        n3Var.f197290s = i37;
        n3Var.f197291t = i38;
        n3Var.f197292u = 0;
        n3Var.f197293v = 0;
        n3Var.f197289r = this.T1;
        int i39 = this.R1;
        int i46 = this.S1;
        n3Var.f197277f = i39;
        n3Var.f197278g = i46;
        n3Var.e(i18, height, i19, height2);
        MMViewPager mMViewPager = this.f188665o;
        View viewB7 = B7(this.f188641h, mMViewPager);
        if (viewB7 != null) {
            float f16 = this.f188705x3;
            if (f16 != 1.0d) {
                this.f188626d2.f197285n = 1.0f / f16;
                if (this.f188710y3 != 0 || this.f188714z3 != 0) {
                    int width2 = ((int) ((this.f188665o.getWidth() / 2) * (1.0f - this.f188705x3))) + this.f188710y3;
                    int height4 = (int) (((this.f188665o.getHeight() / 2) + this.f188714z3) - ((this.S1 / 2) * this.f188705x3));
                    com.tencent.mm.ui.tools.n3 n3Var2 = this.f188626d2;
                    n3Var2.f197286o = width2;
                    n3Var2.f197287p = height4;
                }
            }
            view = viewB7;
        } else {
            view = mMViewPager;
        }
        if (m8()) {
            a8();
        }
        this.f188626d2.d(view, this.O1, false, new e5(this), null);
    }

    public final int P7() {
        int i16 = this.f188709y2;
        if (i16 == 0) {
            return 2;
        }
        return i16 == 1 ? 4 : 1;
    }

    public void P8(boolean z16, int i16) {
        t2 t2Var;
        if (A7() != i16 || (t2Var = this.Y2) == null) {
            return;
        }
        t2.b(t2Var, new ImageGalleryUI$$s(), Boolean.valueOf(z16));
    }

    public final int Q7() {
        return this.f188701x ? 3 : 4;
    }

    public void Q8(boolean z16) {
        RelativeLayout relativeLayout = this.f188677r;
        if (relativeLayout == null) {
            return;
        }
        if (z16 && relativeLayout.getVisibility() == 0) {
            return;
        }
        if (z16 || this.f188677r.getVisibility() != 8) {
            this.f188677r.setVisibility(z16 ? 0 : 8);
            this.f188677r.startAnimation(AnimationUtils.loadAnimation(getContext(), z16 ? R.anim.k : R.anim.l));
        }
    }

    public final String R7(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        return i8Var.J0() == 1 ? nt0.w1.s() : z16 ? nt0.g9.s(i8Var.j()) : i8Var.V0();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R8() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.R8():void");
    }

    public final ImageGalleryUI S7() {
        if (this.f188686t1 == null) {
            MultiCodeMaskView multiCodeMaskView = (MultiCodeMaskView) findViewById(R.id.jun);
            this.f188686t1 = multiCodeMaskView;
            multiCodeMaskView.setOnMultiCodeMaskViewListener(new y3(this));
        }
        return this;
    }

    public final void S8(int i16) {
        if (e7(1, true)) {
            return;
        }
        K7();
        View view = this.f188690u1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K7();
        W8(this.f188694v1, 8);
        K7();
        View view2 = this.f188698w1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K7();
        View view3 = this.f188703x1;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloading", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K7();
        W8(this.f188708y1, 8);
        K7();
        this.f188712z1.setVisibility(8);
        K7();
        this.B1.setVisibility(8);
        int iMin = Math.min(100, Math.max(0, i16));
        K7();
        ((TextView) findViewById(R.id.spl)).setText(iMin + "%");
        t2.c(this.Y2, new ImageGalleryUI$$a(), Integer.valueOf(iMin), Boolean.FALSE);
    }

    public final void T7() {
        com.tencent.mm.storage.i8 i8VarW = this.f188641h.w();
        final String strX = w1.x(i8VarW, w1.v(i8VarW), false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "edit image path:%s msgId:%s", strX, Long.valueOf(i8VarW.getMsgId()));
        if (!n0.L(i8VarW)) {
            U7(strX);
        } else {
            tw4.e1.B(this, is4.a.r(this, R.string.me3), "", is4.a.r(this, R.string.me2), is4.a.r(this, R.string.sg), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$k
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i16) {
                    int i17 = ImageGalleryUI.f188615m4;
                    ImageGalleryUI imageGalleryUI = this.f188736d;
                    imageGalleryUI.getClass();
                    dialogInterface.dismiss();
                    imageGalleryUI.U7(strX);
                }
            }, bt2.b.f17768d);
        }
    }

    public final void T8() {
        com.tencent.mm.modelimage.e0 e0VarX;
        ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        if (e7(1, true)) {
            return;
        }
        K7();
        View view = this.f188690u1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionSavable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionSavable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K7();
        W8(this.f188694v1, 8);
        K7();
        View view2 = this.f188698w1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionSavable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionSavable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K7();
        View view3 = this.f188703x1;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionSavable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionSavable", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K7();
        W8(this.f188708y1, 8);
        K7();
        this.f188712z1.setVisibility(8);
        K7();
        this.B1.setVisibility(8);
        n0 n0Var = this.f188641h;
        com.tencent.mm.storage.i8 i8VarY = n0Var == null ? null : n0Var.y(this.M3);
        if (i8VarY == null || i8VarY.getMsgId() <= 0 || !n0.M(i8VarY) || (e0VarX = this.f188641h.x(i8VarY, true)) == null || !e0VarX.j() || e0VarX.f66894s <= 0) {
            return;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarI2 = com.tencent.mm.modelimage.c2.ya().i2(Long.valueOf(e0VarX.f66894s));
        if (e0VarI2.f66876a <= 0) {
            return;
        }
        String strKa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ka(e0VarI2.f66880e, "", "", true);
        if (e0VarI2.k() && com.tencent.mm.vfs.w6.k(strKa)) {
            return;
        }
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarY, v55.w.f378982g, e0VarI2.f66880e, "", "");
        oh5.l lVarNa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Na(i8VarY);
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        int iFa = ((u40.u) wVar).fa(i8VarY, 1);
        Object obj = lVarNa.f319907d;
        if ((iFa == 3 && (((Integer) obj).intValue() == 6 || ((Integer) obj).intValue() == 7)) || i8VarY.C2() || ((Integer) obj).intValue() == 4) {
            return;
        }
        if (!(e0VarI2.k() && com.tencent.mm.vfs.w6.k(strBa) && i8VarY.J0() != 1) && ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ma(i8VarY) <= 0 && e0VarI2.k()) {
            u40.s sVar = (u40.s) ((v40.v) bv4.n0.c(v40.v.class));
            sVar.getClass();
            if (i8VarY.getMsgId() > 0 && sVar.ga(i8VarY.getMsgId(), "chat_visual_origin_outdate")) {
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                HashMap mapH = ph5.c1.h(new oh5.l("pic_video_is_ori", 0));
                mapH.putAll(sVar.ma(i8VarY));
                ((kq1.a) vVar).yc("chat_visual_origin_outdate", "view_exp", mapH, 32337);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6(int r53) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.U6(int):void");
    }

    public final void U7(String str) {
        RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(str, "");
        recordConfigProviderB.F = this.f188713z2;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        ((HashMap) map).put("plugin_filter", Boolean.TRUE);
        ((HashMap) map).put("plugin_poi", true);
        ((HashMap) map).put("plugin_tip", true);
        ((HashMap) map).put("plugin_menu", true);
        recordConfigProviderB.f146463o = uICustomParam;
        ri3.e.f346385a.a(recordConfigProviderB);
        gi3.i.f247264a.f(getContext(), 4369, R.anim.e0, -1, recordConfigProviderB, 1, 2);
        c7(8);
    }

    public final void U8(int i16) {
        View viewFindViewById = findViewById(R.id.spn);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setMaskVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setMaskVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.spm);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setMaskVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setMaskVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public Map V6(com.tencent.mm.storage.i8 i8Var) {
        HashMap map = new HashMap();
        if (i8Var != null && this.f188641h != null) {
            map.put("msgid", Long.valueOf(i8Var.getMsgId()));
            map.put("chat_name", this.f188629e);
            if (n0.L(i8Var)) {
                map.put("source_page_type", Integer.valueOf(a25.a.f810e ? 1 : 2));
                map.put("has_live_button", 1);
                map.put("live_play_cnt", Integer.valueOf(a25.a.f808c));
            } else {
                com.tencent.mm.modelimage.e0 e0VarX = this.f188641h.x(i8Var, true);
                if (e0VarX == null) {
                    return map;
                }
                map.put("source_page_type", Integer.valueOf((e0VarX.j() && (e0VarX.f66894s > 0L ? 1 : (e0VarX.f66894s == 0L ? 0 : -1)) > 0) && !X6(i8Var, e0VarX) && !i8Var.C2() ? 1 : 2));
                map.put("has_live_button", 0);
            }
            map.put("message_source", Integer.valueOf(i8Var.J0() != 1 ? 1 : 2));
            a25.a.f808c = 0;
        }
        return map;
    }

    public final boolean V7(int i16) {
        int iD = this.f188663n2.d(i16, 2);
        return iD == 1 || iD == 3 || iD == 7;
    }

    public void V8(boolean z16) {
        try {
            L7();
            this.D1.setIsPlay(!z16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "set video state iv error : " + e16.toString(), null);
        }
    }

    public String W6(long j16) {
        if (j16 < 0) {
            return "";
        }
        BigDecimal bigDecimal = new BigDecimal(j16);
        float fFloatValue = bigDecimal.divide(new BigDecimal(1048576), 2, 0).floatValue();
        if (fFloatValue > 1.0f) {
            return ((int) fFloatValue) + "MB";
        }
        return ((int) bigDecimal.divide(new BigDecimal(1024), 2, 0).floatValue()) + "K";
    }

    public final boolean W7() {
        n0 n0Var = this.f188641h;
        com.tencent.mm.storage.i8 i8VarW = n0Var == null ? null : n0Var.w();
        if (i8VarW == null) {
            return false;
        }
        BizScreenshotMsgInfo bizScreenshotMsgInfoJ8 = J8(i8VarW);
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(bizScreenshotMsgInfoJ8 != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkShowReadSourceScreenshot, bizScreenshotMsgInfo exists: %b", objArr);
        return bizScreenshotMsgInfoJ8 != null && bizScreenshotMsgInfoJ8.a();
    }

    public final void W8(View view, int i16) {
        if (view != null) {
            IdUtil.INSTANCE.getName(view.getId());
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setVisiblity", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setVisiblity", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (view.getVisibility() == 0 && view.getId() == R.id.t7q) {
                int i17 = this.f188676q3;
                int i18 = this.M3;
                if (i17 != i18) {
                    this.f188676q3 = i18;
                    ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(1, 1, tb0.o0.f362981d);
                    C8("pic_video_read_origin");
                    return;
                }
                return;
            }
            if (view.getVisibility() == 0 && view.getId() == R.id.gi1) {
                int i19 = this.f188680r3;
                int i26 = this.M3;
                if (i19 != i26) {
                    this.f188680r3 = i26;
                    C8("pic_video_miniapp");
                }
            }
        }
    }

    public final boolean X6(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        oh5.l lVarNa;
        if (e0Var == null) {
            return false;
        }
        try {
            lVarNa = ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Na(i8Var);
            ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "error:" + e16, null);
        }
        if (((Integer) lVarNa.f319907d).intValue() == 7) {
            return false;
        }
        ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        if (((u40.u) wVar).fa(i8Var, 1) != 3 && this.f188641h.t(i8Var, e0Var) == 0 && e0Var.j()) {
            if (!i8Var.C2()) {
                return true;
            }
        }
        return false;
    }

    public final void X7(View view, boolean z16) throws Resources.NotFoundException {
        if (view == null) {
            return;
        }
        g8();
        if (z16) {
            if (view.getVisibility() == 0) {
                zx4.x0.f448147a.a(view, false);
                return;
            }
            return;
        }
        W8(view, 8);
        zx4.x0.f448148b.remove(Integer.valueOf(view.hashCode()));
        HashMap map = zx4.x0.f448150d;
        ValueAnimator valueAnimator = (ValueAnimator) map.get(Integer.valueOf(view.hashCode()));
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zx4.x0 x0Var = zx4.x0.f448147a;
        ValueAnimator valueAnimator2 = (ValueAnimator) map.get(Integer.valueOf(view.hashCode()));
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.removeAllListeners();
        }
    }

    public final boolean X8() {
        return (this.f188699w2 || this.f188713z2 == 1 || this.f188704x2 || this.f188630e2 || this.f188634f2 || n3.f189191a.f189243b) ? false : true;
    }

    public final boolean Y6() {
        t8();
        ym3.c cVar = this.f188653k3;
        if (cVar == null) {
            return false;
        }
        if (!((qn3.l) cVar).b(this.f188650j3)) {
            return false;
        }
        this.f188650j3 = 0L;
        return true;
    }

    public final void Y7() {
        K7();
        View view = this.f188690u1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "hideHdImageAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "hideHdImageAction", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void Z6(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        StringBuilder sb6 = new StringBuilder("changeTranslateStatus() called with: msg = [");
        sb6.append(i8Var == null ? "null" : Long.valueOf(i8Var.getMsgId()));
        sb6.append("], enableTrans = [");
        sb6.append(z16);
        sb6.append("]");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "hasTranslated:" + ((HashMap) this.f188641h.f189158z).containsKey(i8Var) + "", null);
        this.f188658l4 = z16;
        if (!z16) {
            R8();
            t2.b(this.Y2, new ImageGalleryUI$$e0(), Boolean.FALSE);
            View view = this.f188669p0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            J7();
            View view2 = this.Y;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            J7();
            this.Y.setEnabled(true);
            if (this.Z == null) {
                this.Z = (WeImageView) findViewById(R.id.bhi);
            }
            this.Z.setAlpha(1.0f);
            b7();
            if (((HashMap) this.f188641h.f189158z).containsKey(i8Var)) {
                this.C2 = true;
                this.f188663n2.i(5, 1);
                this.f188663n2.g(5, new t7(this));
            } else {
                this.f188663n2.i(5, 5);
                this.f188663n2.g(5, new u7(this));
            }
            this.f188707y0.setVisibility(8);
            return;
        }
        Y7();
        t2.b(this.Y2, new ImageGalleryUI$$e0(), Boolean.TRUE);
        View view3 = this.f188669p0;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        J7();
        View view4 = this.Y;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        J7();
        this.Y.setEnabled(false);
        if (this.Z == null) {
            this.Z = (WeImageView) findViewById(R.id.bhi);
        }
        this.Z.setAlpha(0.15f);
        F7();
        View view5 = this.f188702x0.f189340a;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "changeTranslateStatus", "(Lcom/tencent/mm/storage/MsgInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f188663n2.i(5, 1);
        this.f188663n2.g(5, new s7(this));
        this.f188707y0.setVisibility(0);
    }

    public void Z7() {
        t2 t2Var;
        int i16;
        h3 h3Var;
        t2 t2Var2 = this.Y2;
        boolean z16 = true;
        if (t2Var2 != null) {
            h3 h3Var2 = (h3) t2Var2.f189351b.get(t2Var2.f189352c);
            if ((h3Var2 != null ? h3Var2.f188984f : false) && (i16 = (t2Var = this.Y2).f189352c) >= 0 && (h3Var = (h3) t2Var.f189351b.get(i16)) != null) {
                h3Var.d(true);
            }
            this.f188628d4 = false;
            y7();
            View view = this.f188622b4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "hideOpLayer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "hideOpLayer", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            D8();
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!isDestroyed() && !isFinishing()) {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "hideOpLayer return, isPageInvalid", null);
            return;
        }
        if (this.f188628d4) {
            this.f188628d4 = false;
            this.f188681s.getVisibility();
            Animation animationT7 = t7(150);
            animationT7.setFillAfter(false);
            animationT7.setAnimationListener(new l7(this));
            this.f188681s.clearAnimation();
            this.f188681s.startAnimation(animationT7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Z8(java.util.ArrayList r8) {
        /*
            r7 = this;
            int r0 = r7.f188713z2
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L7
            return r1
        L7:
            java.lang.String r0 = r7.f188629e
            boolean r0 = com.tencent.mm.storage.d3.O3(r0)
            if (r0 == 0) goto L10
            return r1
        L10:
            zx4.y0 r0 = r7.f188646i2
            if (r0 == 0) goto Lb0
            java.util.ArrayList r0 = r0.f448151a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.L0(r0)
            if (r0 == 0) goto L1e
            goto Lb0
        L1e:
            int r0 = r8.size()
            if (r0 > 0) goto L25
            return r1
        L25:
            int r0 = r8.size()
            if (r0 <= r2) goto L2c
            return r2
        L2c:
            java.lang.String r0 = r7.z7()
            if (r0 == 0) goto L60
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L39
            goto L60
        L39:
            yt.d r0 = yt.d.a(r0)
            yt.c r3 = yt.d.f439245e
            r3.getClass()
            r3 = 312(0x138, float:4.37E-43)
            int r0 = r0.f439252d
            if (r0 == r3) goto L57
            r3 = 313(0x139, float:4.39E-43)
            if (r0 == r3) goto L57
            r3 = 314(0x13a, float:4.4E-43)
            if (r0 == r3) goto L57
            r3 = 320(0x140, float:4.48E-43)
            if (r0 != r3) goto L55
            goto L57
        L55:
            r0 = r1
            goto L58
        L57:
            r0 = r2
        L58:
            boolean r3 = r7.f188687t2
            if (r3 == 0) goto L60
            if (r0 == 0) goto L60
            r0 = r2
            goto L61
        L60:
            r0 = r1
        L61:
            if (r0 == 0) goto L64
            return r1
        L64:
            java.lang.Object r8 = r8.get(r1)
            com.tencent.mm.plugin.scanner.ImageQBarDataBean r8 = (com.tencent.mm.plugin.scanner.ImageQBarDataBean) r8
            java.lang.String r8 = r8.f149281d
            boolean r0 = r7.f188699w2
            if (r0 != 0) goto L71
            return r2
        L71:
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.APPBRAND_BLOCK_QRCODE_PREFIX_STRING_SYNC
            java.lang.String r4 = ""
            java.lang.Object r0 = r0.m(r3, r4)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = "\\|"
            java.lang.String[] r0 = r0.split(r3)
            if (r0 == 0) goto Laf
            int r3 = r0.length
            if (r3 <= 0) goto Laf
            int r3 = r0.length
            r4 = r1
        L90:
            if (r4 >= r3) goto Laf
            r5 = r0[r4]
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r6 != 0) goto Lac
            boolean r6 = r8.startsWith(r5)
            if (r6 == 0) goto Lac
            java.lang.String r0 = "curDealQBarStr:%s, blockQrcodeStr:%s"
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r5}
            java.lang.String r2 = "MicroMsg.ImageGalleryUI"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r8)
            return r1
        Lac:
            int r4 = r4 + 1
            goto L90
        Laf:
            return r2
        Lb0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.Z8(java.util.ArrayList):boolean");
    }

    public final void a7(int i16) {
        BizScreenshotMsgInfo bizScreenshotMsgInfoI8 = I8();
        if (bizScreenshotMsgInfoI8 == null || com.tencent.mm.sdk.platformtools.x8.K0(bizScreenshotMsgInfoI8.f67110e)) {
            return;
        }
        ((xt.s) ((vj.v6) bv4.n0.c(vj.v6.class))).fa(bizScreenshotMsgInfoI8, this.f188637g ? 2 : 1, i16);
    }

    public void a8() throws Exception {
        ImageView imageView;
        k9();
        c8();
        W8(this.f188669p0, 8);
        if (w9.I()) {
            this.V.setTextColor(is4.a.d(this, R.color.adi));
            n0 n0Var = this.f188641h;
            ga gaVarV = n0Var != null ? n0Var.v() : null;
            if (!p8() && e8() && gaVarV != null && (imageView = gaVarV.f188965o) != null) {
                imageView.setVisibility(8);
            }
        } else {
            this.V.setTextColor(is4.a.d(this, R.color.BW_100_Alpha_0_6_5));
        }
        J7();
        this.Y.clearAnimation();
        J7();
        W8(this.Y, 8);
        F7();
        W8(this.f188702x0.f189340a, 8);
        O7();
        W8(this.f188625c4, 8);
        H7();
        W8(this.f188674q1, 8);
        I7();
        W8(this.f188670p1, 8);
        r8();
        Q8(false);
        Y7();
        this.f188681s.setVisibility(8);
        D8();
    }

    public final void a9(View view, boolean z16) throws Resources.NotFoundException {
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showButton", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showButton", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!z16) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showButton", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showButton", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showButton", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showButton", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        zx4.x0.f448147a.a(view, true);
    }

    public final void b7() {
        if (i8() || h8()) {
            G7();
            W8(this.f188682s1, 8);
        }
        if (h8()) {
            W8(this.f188669p0, 8);
            J7();
            W8(this.Y, 8);
            F7();
            W8(this.f188702x0.f189340a, 8);
            I7();
            W8(this.f188670p1, 8);
            H7();
            W8(this.f188674q1, 8);
        }
    }

    public final void b8(int i16, boolean z16) throws Resources.NotFoundException {
        if (i8() || h8()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "hideQuickButton showType: %d, withAnimation: %b", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (i16 != 6) {
            I7();
            X7(this.f188670p1, z16);
        }
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "hideQuickButton, hide, updateLaunchAppBrandBubbleView", null);
        } else {
            this.I = 0;
            this.f188616J = null;
        }
    }

    public void b9(boolean z16, int i16) {
        t2 t2Var;
        if (A7() != i16 || (t2Var = this.Y2) == null) {
            return;
        }
        if (z16) {
            t2.b(t2Var, new ImageGalleryUI$$o(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.n71));
        } else {
            t2.a(t2Var, new ImageGalleryUI$$p());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    @Override // io3.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c5(java.lang.Object r10, java.lang.Object r11) throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            r9 = this;
            java.lang.String r10 = (java.lang.String) r10
            io3.j r11 = (io3.j) r11
            java.lang.String r0 = r9.o2()
            boolean r10 = r10.equals(r0)
            r1 = 0
            java.lang.String r6 = "MicroMsg.ImageGalleryUI"
            if (r10 != 0) goto L18
            java.lang.String r10 = "scanTranslate onEnd, not the same image"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r10, r1)
            goto Lec
        L18:
            java.lang.Class<xm3.j> r10 = xm3.j.class
            bv4.m r10 = bv4.n0.c(r10)
            xm3.j r10 = (xm3.j) r10
            java.util.List r2 = r11.f271767a
            bo3.p r10 = (bo3.p) r10
            r10.getClass()
            r10 = 1
            r3 = 0
            if (r2 != 0) goto L2d
        L2b:
            r2 = r3
            goto L38
        L2d:
            boolean r4 = hn3.a.f263432b
            if (r4 == 0) goto L2b
            boolean r2 = com.tencent.mm.plugin.scanner.j1.g(r2)
            if (r2 == 0) goto L2b
            r2 = r10
        L38:
            if (r2 == 0) goto L3e
            r9.D2 = r10
            r9.E2 = r3
        L3e:
            boolean r2 = com.tencent.mm.plugin.scanner.j1.f()
            r4 = 2
            java.lang.String r5 = "MicroMsg.ScannerHelper"
            if (r2 != 0) goto L4d
            java.lang.String r2 = "Word Detect Closed"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r1)
            goto Lb3
        L4d:
            java.lang.Class<eo4.e> r1 = eo4.e.class
            wg0.a r2 = rg0.j1.s(r1)
            eo4.e r2 = (eo4.e) r2
            com.tencent.mm.plugin.zero.a r2 = (com.tencent.mm.plugin.zero.a) r2
            ho.j r2 = r2.b()
            java.lang.String r7 = "EnableSessionPicTranslation"
            int r2 = r2.b(r7, r3)
            wg0.a r1 = rg0.j1.s(r1)
            eo4.e r1 = (eo4.e) r1
            com.tencent.mm.plugin.zero.a r1 = (com.tencent.mm.plugin.zero.a) r1
            ho.j r1 = r1.b()
            java.lang.String r7 = "PicTranslationSupportUserLanguage"
            java.lang.String r1 = r1.d(r7)
            r7 = 3
            java.lang.Object[] r7 = new java.lang.Object[r7]
            if (r2 != r10) goto L7a
            r8 = r10
            goto L7b
        L7a:
            r8 = r3
        L7b:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r7[r3] = r8
            r7[r10] = r1
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.k2.d()
            r7[r4] = r8
            java.lang.String r8 = "enable %s, support lang %s, current lang %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r7)
            if (r2 != r10) goto Lad
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 != 0) goto Lad
            java.lang.String r2 = ";"
            java.lang.String[] r1 = r1.split(r2)
            if (r1 == 0) goto Lad
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.k2.d()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto Lad
            goto Lb1
        Lad:
            boolean r1 = tq4.lf.f366631l
            if (r1 == 0) goto Lb3
        Lb1:
            r1 = r10
            goto Lb4
        Lb3:
            r1 = r3
        Lb4:
            if (r1 == 0) goto Le1
            java.util.List r1 = r11.f271767a
            int r10 = com.tencent.mm.plugin.scanner.j1.b(r1)
            boolean r11 = com.tencent.mm.plugin.scanner.j1.h(r10)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            boolean r3 = r9.D2
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r11)
            boolean r5 = com.tencent.mm.plugin.scanner.j1.d()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            java.lang.String r1 = "scanTranslate onEnd, img %s, ratioList %s, ratio %d, showOcrMenu: %b, showTranslateMenu: %s, isPendingWordDetect: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r0)
            r3 = r10
            goto Le7
        Le1:
            zx4.t r11 = r9.f188663n2
            r11.i(r10, r4)
            r11 = r3
        Le7:
            boolean r10 = r9.D2
            r9.u9(r3, r11, r10)
        Lec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.c5(java.lang.Object, java.lang.Object):void");
    }

    public final void c7(int i16) {
        String strZ7 = z7();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strZ7)) {
            return;
        }
        wy4.f.i0(i16, this.f188637g, strZ7);
    }

    public void c8() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "hide video tool bar", null);
        L7();
        W8(this.D1, 8);
        L7();
        W8(this.M1, 8);
        W8(this.K, 8);
        W8(this.R, 8);
        W8(this.T3, 8);
        W8(this.M, 8);
        s9();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c9(boolean r18, com.tencent.mm.ui.chatting.gallery.y7 r19) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.c9(boolean, com.tencent.mm.ui.chatting.gallery.y7):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d7(int r18, boolean r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.d7(int, boolean):void");
    }

    public final boolean d8() {
        return this.f188687t2 || this.f188683s2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:287:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x05bb  */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r0v40, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v28, types: [com.tencent.mm.ui.widget.dialog.i1] */
    /* JADX WARN: Type inference failed for: r1v40, types: [com.tencent.mm.ui.widget.dialog.i1] */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [int] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d9(boolean r23) throws android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.d9(boolean):void");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws PackageManager.NameNotFoundException, IOException {
        if (keyEvent.getKeyCode() != 82 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEvent(keyEvent);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f188638g2;
        if (i1Var != null) {
            i1Var.t();
            this.f188638g2 = null;
        } else {
            int i16 = this.F2;
            if (i16 == 0 || i16 == 2) {
                d9(false);
            } else {
                d9(false);
            }
        }
        return true;
    }

    public final boolean e7(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkShowReadSourceNew, scene = %s", Integer.valueOf(i16));
        if (i16 != 1) {
            if (i16 != 2) {
                return false;
            }
            n0 n0Var = this.f188641h;
            com.tencent.mm.storage.i8 i8VarW = n0Var == null ? null : n0Var.w();
            if (i8VarW == null) {
                return false;
            }
            return f7(i8VarW);
        }
        boolean z17 = !h8() && this.f188663n2.f(6);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkShowReadSourceTextButton isValid: %s", Boolean.valueOf(z17));
        if (z17 && this.f188663n2.a(6)) {
            I7();
            W8(this.f188670p1, 0);
            return true;
        }
        if (!z16 || W7()) {
            return false;
        }
        I7();
        if (this.f188670p1 == null) {
            return false;
        }
        I7();
        if (this.f188670p1.getVisibility() != 0) {
            return false;
        }
        I7();
        W8(this.f188670p1, 8);
        return false;
    }

    public final boolean e8() {
        return this.f188662n == i1.video;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e9(boolean z16) {
        boolean z17;
        int i16;
        int visibility;
        TouchMediaPreviewLayout touchMediaPreviewLayout;
        t2 t2Var;
        int i17;
        h3 h3Var;
        t2 t2Var2 = this.Y2;
        if (t2Var2 != null) {
            h3 h3Var2 = (h3) t2Var2.f189351b.get(t2Var2.f189352c);
            if (!(h3Var2 != null ? h3Var2.f188984f : false) && (i17 = (t2Var = this.Y2).f189352c) >= 0 && (h3Var = (h3) t2Var.f189351b.get(i17)) != null) {
                h3Var.j(true);
            }
            this.f188628d4 = true;
            y7();
            View view = this.f188622b4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            B8();
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if ((isDestroyed() || isFinishing()) == true) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "showOpLayer return, isPageInvalid", null);
            return;
        }
        if (w7() && z16 && (touchMediaPreviewLayout = this.P1) != null && touchMediaPreviewLayout.getAddTouchView()) {
            this.P1.f();
        }
        if (this.f188689u) {
            return;
        }
        n0 n0Var = this.f188641h;
        com.tencent.mm.storage.i8 i8VarW = n0Var != null ? n0Var.w() : null;
        if (i8VarW == null) {
            return;
        }
        if (nt0.s9.y(i8VarW)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "ignore show opLayer", null);
            return;
        }
        if (this.f188628d4) {
            z17 = true;
        } else {
            this.f188681s.getVisibility();
            this.f188681s.clearAnimation();
            RelativeLayout relativeLayout = this.f188681s;
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(150L);
            alphaAnimation.setFillAfter(true);
            relativeLayout.startAnimation(alphaAnimation);
            z17 = false;
        }
        this.A = 0;
        this.f188628d4 = true;
        this.f188681s.setVisibility(0);
        this.R2 = true;
        this.S2 = true;
        O7();
        View view2 = this.f188625c4;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!h8()) {
            W8(this.f188669p0, this.X ? 8 : 0);
            W8(this.f188669p0, g8() ? 4 : this.f188669p0.getVisibility());
            J7();
            W8(this.Y, (!this.f188679r2 || this.X) ? 8 : 0);
            J7();
            View view3 = this.Y;
            if (g8()) {
                visibility = 0;
            } else {
                J7();
                visibility = this.Y.getVisibility();
            }
            W8(view3, visibility);
            int i18 = this.A;
            boolean z18 = this.X;
            this.A = i18 + (!z18 ? 1 : 0) + ((!this.f188679r2 || z18) ? 0 : 1);
        }
        i1 i1Var = this.f188662n;
        int i19 = i1Var != i1.image ? 0 : 1;
        if (i1Var == i1.video) {
            i19 = 1;
        }
        if ((i8VarW.M2() ? true : nt0.s9.A(i8VarW)) || nt0.s9.x(i8VarW) || nt0.s9.B(i8VarW) || nt0.s9.e(i8VarW)) {
            i19 = 0;
        }
        if (h8()) {
            i19 = 0;
        }
        F7();
        View view4 = this.f188702x0.f189340a;
        if (!z16) {
            W8(view4, i19 != 0 ? 0 : 8);
        } else if (i19 != 0) {
            a9(view4, view4.getVisibility() != 0);
        } else {
            X7(view4, true);
        }
        this.A += i19;
        R8();
        if (!z16) {
            d7(0, true);
        } else if (!f8()) {
            b8(0, z17);
        }
        WxaInfo wxaInfoN8 = N8(i8VarW);
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(wxaInfoN8 != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "showLaunchAppBrandButtonIfNeed, wxaInfo exists: %b", objArr);
        if (wxaInfoN8 == null || !this.S2) {
            H7();
            W8(this.f188674q1, 8);
        } else {
            H7();
            W8(this.f188674q1, 0);
            H7();
            this.f188674q1.setContentDescription(getString(R.string.a4m, wxaInfoN8.f67121e));
            this.I3 = wxaInfoN8;
            c9(true, y7.Stable);
        }
        i9();
        SourceImgInfo sourceImgInfoL8 = L8(i8VarW);
        Object[] objArr2 = new Object[1];
        objArr2[0] = Boolean.valueOf(sourceImgInfoL8 != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "showLaunchImgSrcInfoButtonIfNeed, imgSrcInfo exists: %b", objArr2);
        if (sourceImgInfoL8 == null || !((i16 = sourceImgInfoL8.f67118e) == 0 || i16 == 1)) {
            G7();
            W8(this.f188682s1, 8);
        } else {
            G7();
            View view5 = this.f188682s1;
            if ((view5 != null ? view5.getVisibility() : 8) != 0) {
                ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).ga(2, sourceImgInfoL8.f67117d);
            }
            G7();
            W8(this.f188682s1, 0);
            G7();
            this.f188682s1.setContentDescription(getString(R.string.d3u));
        }
        e7(2, false);
        if (e8()) {
            h9();
            y7();
            View view6 = this.f188622b4;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view6, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            U8(0);
        } else {
            if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_click_image_close_gallery_enable, 0) == 1) != false) {
                c8();
                y7();
                View view7 = this.f188622b4;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view7, arrayList4.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showOpLayer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                U8(4);
            }
        }
        Q8(true);
        B8();
    }

    public final boolean f7(com.tencent.mm.storage.i8 i8Var) {
        BizScreenshotMsgInfo bizScreenshotMsgInfoJ8 = J8(i8Var);
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(bizScreenshotMsgInfoJ8 != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkShowReadSourceScreenshot, bizScreenshotMsgInfo exists: %b", objArr);
        if (bizScreenshotMsgInfoJ8 != null && bizScreenshotMsgInfoJ8.a() && ((xt.s) ((vj.v6) bv4.n0.c(vj.v6.class))).aa()) {
            I7();
            W8(this.f188670p1, 0);
            return true;
        }
        SourceImgInfo sourceImgInfoA = SourceImgInfo.a(i8Var);
        Object[] objArr2 = new Object[1];
        objArr2[0] = Boolean.valueOf(sourceImgInfoA != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "checkShowReadSourceScreenshot, sourceImgInfo exists: %b", objArr2);
        if (sourceImgInfoA == null || sourceImgInfoA.f67118e != 11) {
            I7();
            W8(this.f188670p1, 8);
            return false;
        }
        I7();
        W8(this.f188670p1, 0);
        return true;
    }

    public final boolean f8() {
        i1 i1Var = this.f188662n;
        return i1Var == i1.image || i1Var == i1.appimage || i1Var == i1.liveImage;
    }

    public void f9(String str) {
        this.X = true;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.W.setMessage(str);
            FullScreenStatusMaskView fullScreenStatusMaskView = this.W;
            fullScreenStatusMaskView.f189449g.setVisibility(8);
            fullScreenStatusMaskView.f189450h.setVisibility(0);
        }
        this.W.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.f188654k4.clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "finish isVASValid():%s", Boolean.valueOf(isVASValid()));
        wx4.n nVar = this.f188668p;
        if (nVar == null) {
            super.finish();
            return;
        }
        nVar.w1();
        if (this.f188668p.v2()) {
            this.f188668p.i2(new Runnable() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$w
                @Override // java.lang.Runnable
                public final void run() {
                    super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
                }
            });
        } else {
            super.finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void finishAfterTransition() {
        if (getIntent().getBooleanExtra("img_gallery_enter_use_share_element_anim", false)) {
            super.finishAfterTransition();
        } else {
            finish();
        }
    }

    public final void g7(int i16) {
        boolean zE4;
        String strZ7 = z7();
        yt.d dVarA = yt.d.a(strZ7 == null ? "" : strZ7);
        com.tencent.mm.storage.i8 i8VarW = this.f188641h.w();
        Intent intent = new Intent();
        if (i8VarW != null) {
            zE4 = com.tencent.mm.storage.d3.E4(i8VarW.V0());
            intent.putExtra("msgUsername", R7(i8VarW, zE4));
        } else {
            zE4 = false;
        }
        int intExtra = getIntent().getIntExtra("KOpenArticleSceneFromScene", zE4 ? e81.f.CTRL_INDEX : e81.j.CTRL_INDEX);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i17 = dVarA.f439252d;
        String strA = rn0.f0.a(strZ7, i17, intExtra, iCurrentTimeMillis);
        intent.putExtra("geta8key_scene", 101);
        intent.putExtra("geta8key_username", x7());
        com.tencent.mm.modelimage.y0.b(this, strA, intent, new y6(this, i17, intExtra, intent));
        wy4.f.i0(i16, this.f188637g, strZ7);
    }

    public final boolean g8() {
        n0 n0Var = this.f188641h;
        if (n0Var == null) {
            return this.f188658l4;
        }
        if (n0Var.B(n0Var.w()) != null) {
            n0 n0Var2 = this.f188641h;
            if (n0Var2.B(n0Var2.w()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean g9(boolean z16, boolean z17) {
        com.tencent.mm.modelimage.e0 e0VarV;
        if (!d8()) {
            return false;
        }
        if (!(this.F2 != 1 && (this.C2 || g8()) && this.f188663n2.a(z16 ? 5 : 1) && !h8())) {
            return false;
        }
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55480d = this.F2 == 2 ? 1L : 0L;
        galleryTranslateReportStruct.f55481e = 8L;
        galleryTranslateReportStruct.f55482f = 10L;
        n0 n0Var = this.f188641h;
        if (n0Var != null && (e0VarV = w1.v(n0Var.w())) != null) {
            galleryTranslateReportStruct.q(e0VarV.f());
            galleryTranslateReportStruct.p(e0VarV.d());
        }
        galleryTranslateReportStruct.k();
        this.U2.d(3);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bk6;
    }

    public final void h7(String str, boolean z16) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "dealWithWordDetectImage imagePath: %s, fromLongClick: %s", str, Boolean.valueOf(z16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "dealWithWordDetectImage imagePath not valid or not exist", null);
            return;
        }
        if (!com.tencent.mm.plugin.scanner.j1.f()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "dealWithWordDetectImage wordDetect not enable", null);
            return;
        }
        if (!com.tencent.mm.plugin.scanner.j1.d()) {
            m7(str);
            return;
        }
        Integer numE = this.f188663n2.e(1);
        if ((numE == null || numE.intValue() == 6 || numE.intValue() == 4) ? false : true) {
            return;
        }
        this.f188663n2.i(1, 6);
        if (z16) {
            m7(str);
        }
    }

    public final boolean h8() {
        int intExtra = getIntent().getIntExtra("msg_type", 0);
        this.f188620b2 = intExtra;
        return intExtra == 2;
    }

    public void h9() {
        com.tencent.mm.storage.i8 i8VarW;
        String[] stringArray;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "show video tool bar", null);
        if (w9.I() && e8() && !p8() && this.f188641h.v() != null) {
            ImageView imageView = this.f188641h.v().f188965o;
            ProgressBar progressBar = this.f188641h.v().f188975y;
            if (progressBar != null && progressBar.getVisibility() != 0 && imageView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(imageView, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((gb0.c) bv4.n0.c(gb0.c.class)).getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(imageView, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(imageView, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "showVideoToolbar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        Y7();
        L7();
        W8(this.D1, 0);
        L7();
        W8(this.M1, 0);
        W8(this.K, 8);
        com.tencent.mm.storage.i8 i8VarW2 = this.f188641h.w();
        if (p53.r1.a(i8VarW2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "checkNeedShowOriginVideoBtn: msg is expired", null);
        } else {
            aw0.t2 t2VarG = aw0.b3.g(i8VarW2.I0());
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
            this.M.setBackground(getDrawable(R.drawable.ah8));
            this.M.getPaint().setFakeBoldText(true);
            this.M.setTextColor(is4.a.d(this, R.color.ab0));
            if (t2VarG != null && this.N.getVisibility() != 0 && this.Q.getVisibility() != 0) {
                aw0.h3 h3VarD = aw0.h3.f9767h.d(t2VarG.g());
                boolean zL8 = l8(t2VarG, i8VarW2);
                if (h3VarD == null || com.tencent.mm.sdk.platformtools.x8.K0(h3VarD.f9773d) || h3VarD.f9773d.equals("null") || !zL8) {
                    aw0.t2 t2VarG2 = aw0.b3.g(t2VarG.S);
                    if (t2VarG2 != null && t2VarG2.f9972i == 143) {
                        this.M.setText(getString(R.string.hfs));
                        this.M.setEnabled(false);
                        if (this.L != null) {
                            this.M.setGravity(16);
                            this.M.setCompoundDrawables(this.L, null, null, null);
                        }
                        W8(this.M, 0);
                        if (this.S.getVisibility() == 0) {
                            this.S.clearAnimation();
                            View view = this.S;
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList3.add(8);
                            Collections.reverse(arrayList3);
                            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "checkNeedShowOriginVideoBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "checkNeedShowOriginVideoBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    } else {
                        W8(this.M, 8);
                    }
                } else {
                    long jA = kc.a() - i8VarW2.getCreateTime();
                    HashMap map = this.f188636f4;
                    if (jA > 432000000) {
                        String strU8 = (String) map.get(Long.valueOf(t2VarG.f9977n));
                        if (strU8 == null) {
                            strU8 = u8(h3VarD.f9776g);
                            map.put(Long.valueOf(t2VarG.f9977n), strU8);
                        }
                        this.M.setGravity(17);
                        this.M.setCompoundDrawables(null, null, null, null);
                        this.M.setEnabled(true);
                        this.M.setText(getString(R.string.k8n));
                        SpannableString spannableString = new SpannableString(strU8);
                        spannableString.setSpan(new ForegroundColorSpan(getColor(R.color.adi)), 0, strU8.length(), 33);
                        this.M.append(" ");
                        this.M.append(spannableString);
                    } else {
                        String strU82 = (String) map.get(Long.valueOf(t2VarG.f9977n));
                        if (strU82 == null) {
                            strU82 = u8(h3VarD.f9776g);
                            map.put(Long.valueOf(t2VarG.f9977n), strU82);
                        }
                        this.M.setGravity(17);
                        this.M.setCompoundDrawables(null, null, null, null);
                        this.M.setEnabled(true);
                        this.M.setText(getString(R.string.k8n));
                        SpannableString spannableString2 = new SpannableString(strU82);
                        spannableString2.setSpan(new ForegroundColorSpan(getColor(R.color.adi)), 0, strU82.length(), 33);
                        this.M.append(" ");
                        this.M.append(spannableString2);
                    }
                    W8(this.M, 0);
                }
            }
        }
        if (this.S.getVisibility() != 0) {
            s9();
        }
        final Bundle bundleExtra = getIntent().getBundleExtra("jumpChat");
        if (bundleExtra != null && (stringArray = bundleExtra.getStringArray("u")) != null && stringArray.length != 0) {
            nt0.p7 p7Var = (nt0.p7) bv4.n0.c(nt0.p7.class);
            W8(this.M, 8);
            this.N.setVisibility(8);
            this.R.setVisibility(0);
            Button button = this.R;
            final ho1.f0 f0Var = (ho1.f0) p7Var;
            button.setText(f0Var.ga(this, bundleExtra, button.getTextSize()));
            this.R.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i16 = ImageGalleryUI.f188615m4;
                    ImageGalleryUI imageGalleryUI = this.f188715d;
                    imageGalleryUI.getClass();
                    ArrayList arrayList4 = new ArrayList();
                    nt0.p7 p7Var2 = f0Var;
                    arrayList4.add(p7Var2);
                    Bundle bundle = bundleExtra;
                    arrayList4.add(bundle);
                    arrayList4.add(view2);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", imageGalleryUI, array);
                    ((ho1.f0) p7Var2).aa(imageGalleryUI, bundle);
                    ie0.a.h(imageGalleryUI, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        if (this.f188689u) {
            Z7();
        }
        n0 n0Var = this.f188641h;
        if (n0Var == null || (i8VarW = n0Var.w()) == null || !i8VarW.P2()) {
            return;
        }
        W8(this.T3, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0086  */
    /* JADX WARN: Type inference failed for: r1v18, types: [u40.s] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i7() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.i7():void");
    }

    public final boolean i8() {
        return this.f188620b2 == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i9() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.i9():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0557  */
    /* JADX WARN: Type inference failed for: r0v149 */
    /* JADX WARN: Type inference failed for: r0v150, types: [android.view.ViewGroup, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v163 */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.initView():void");
    }

    public final void j7() {
        HashSet hashSet = com.tencent.mm.sdk.platformtools.b.f181979a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f188651j4;
        Runnable runnable = this.f188631e3;
        q3Var.removeCallbacks(runnable);
        if (f8()) {
            e9(false);
            q3Var.postDelayed(runnable, 5000L);
        }
    }

    public final boolean j8() {
        int i16 = this.D3.f189564a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "get#ScanState, state: " + i16, null);
        if (2 != i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "isNeedHideAppBrandEntrance, not scanned", null);
            return true;
        }
        if (!V7(2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "isNeedHideAppBrandEntrance, code not found", null);
            return false;
        }
        com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
        if (m4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "isNeedHideAppBrandEntrance, openMaterialService is null", null);
            return true;
        }
        boolean zAa = ((ra1.p) m4Var).aa(this.f188646i2.f448151a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "isNeedHideAppBrandEntrance, canShowOnImageScene: " + zAa, null);
        return !zAa;
    }

    public final void j9() {
        this.K2.setVisibility(0);
        this.L2.setVisibility(0);
        this.M2.setVisibility(0);
        Z7();
        this.N2.setRepeatMode(1);
        this.N2.setRepeatCount(-1);
        this.N2.start();
    }

    public final void k7(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        int i16;
        if (i8Var == null || !i8Var.isVideo()) {
            this.f188641h.o(this.f188665o.getCurrentItem());
        } else {
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String strI0 = i8Var.I0();
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(strI0);
            if (z16 || t2VarG == null || (i16 = t2VarG.f9972i) == 199 || i16 == 199) {
                this.f188641h.o(this.f188665o.getCurrentItem());
            } else {
                this.I2 = aw0.b3.c(i8Var.getMsgId(), 1);
                this.f188641h.V(this.f188665o.getCurrentItem(), true);
            }
        }
        if (i8Var != null && i8Var.P2()) {
            com.tencent.mm.plugin.webview.ui.tools.media.a.f175681a.a(1, Q7(), P7());
            rn0.g1 g1VarR = m0.r(i8Var);
            if (g1VarR != null) {
                com.tencent.mm.plugin.webview.ui.tools.media.y0.f175772k.d(1, 101, g1VarR.f399816f, g1VarR.f399814d, 0, this.f188711z.f189211m);
            }
        }
        if (nt0.s9.L(i8Var)) {
            SpamMediaToEmojiOPStruct spamMediaToEmojiOPStruct = new SpamMediaToEmojiOPStruct();
            spamMediaToEmojiOPStruct.f57932d = i8Var.P0();
            spamMediaToEmojiOPStruct.f57933e = i8Var.getType();
            spamMediaToEmojiOPStruct.f57934f = nt0.s9.l(i8Var);
            spamMediaToEmojiOPStruct.f57935g = 5L;
            spamMediaToEmojiOPStruct.k();
        }
    }

    public final boolean k8(com.tencent.mm.storage.i8 i8Var) {
        t64.k kVarA = k.f189055a.a(i8Var.getMsgId());
        return kVarA != null && kVarA.i();
    }

    public void k9() {
        this.f188632e4.d();
    }

    public final void l7(int i16, View view, String str, Bitmap bitmap, boolean z16, zx4.u uVar) {
        n0 n0Var = this.f188641h;
        if ((n0Var == null || !nt0.s9.e(n0Var.y(this.M3))) && this.f188660m2 != null) {
            this.Q2 = Long.valueOf(System.currentTimeMillis());
            this.O2 = Long.valueOf(System.currentTimeMillis());
            if (i16 != 1) {
                this.f188660m2.g(view, this.E, this.F, str, bitmap, true, i16, z16, uVar);
            } else {
                if (((Boolean) ((oh5.n) this.f188660m2.f448104i).getValue()).booleanValue() || !this.f188656l2) {
                    return;
                }
                this.f188660m2.g(view, this.E, this.F, str, bitmap, true, i16, z16, uVar);
            }
        }
    }

    public final boolean l8(aw0.t2 t2Var, com.tencent.mm.storage.i8 i8Var) {
        aw0.t2 t2VarG;
        int i16;
        if (t2Var == null || i8Var == null) {
            return false;
        }
        String str = t2Var.S;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (t2VarG = aw0.b3.g(str)) == null) {
            return true;
        }
        t64.k kVarA = k.f189055a.a(i8Var.getMsgId());
        if ((kVarA != null && !kVarA.f361784f) || (i16 = t2VarG.f9972i) == 143) {
            return false;
        }
        if (i16 != 199) {
            return true;
        }
        int iIntValue = ((Integer) ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).ga(i8Var).f319907d).intValue();
        if (iIntValue != 0) {
            switch (iIntValue) {
                case 2:
                case 3:
                case 5:
                case 6:
                case 7:
                    break;
                case 4:
                    if (com.tencent.mm.vfs.w6.k(((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, false))) {
                        return false;
                    }
                default:
                    return true;
            }
        }
        return false;
    }

    public final void l9(boolean z16) {
        this.K2.setVisibility(8);
        this.L2.setVisibility(8);
        this.M2.setVisibility(8);
        if (!z16) {
            e9(false);
        }
        this.N2.setRepeatMode(1);
        this.N2.setRepeatCount(0);
        this.N2.end();
    }

    public final void m7(String str) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        if (this.A2 == null) {
            ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
            this.A2 = new ImageWordScanDetailEngine(this, false);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f188663n2.i(1, 2);
            return;
        }
        Point point = null;
        if (!(str == null || str.length() == 0) && com.tencent.mm.vfs.w6.k(str)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.d(str, options);
            point = new Point(options.outWidth, options.outHeight);
        }
        if (point != null) {
            if (((v80.u2) ((w80.p2) bv4.n0.c(w80.p2.class))).aa(point.x, point.y)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "doScanWordDetectImage image overRatioLimit: %s", point);
                ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).getClass();
                boolean z16 = hn3.a.f263432b;
                this.D2 = z16;
                this.E2 = 1;
                u9(0, false, z16);
                return;
            }
        }
        ((ImageWordScanDetailEngine) this.A2).b(str, this);
    }

    public boolean m8() {
        Boolean bool = (Boolean) t2.a(this.Y2, new ImageGalleryUI$$b());
        return bool != null ? bool.booleanValue() : this.f188628d4;
    }

    public void m9(r rVar, int i16) {
        if (A7() == i16) {
            t2 t2Var = this.Y2;
            if (t2Var != null) {
                t2.b(t2Var, new ImageGalleryUI$$t(), rVar);
            } else if (D7(this.f188641h.w().getMsgId()) == 2 || D7(this.f188641h.w().getMsgId()) == 1) {
                F7();
                this.f188702x0.a(rVar);
            }
        }
    }

    public void n7(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        this.I2 = aw0.b3.c(i8Var.getMsgId(), 2);
        this.f188641h.V(this.f188665o.getCurrentItem(), z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n9(boolean r14) throws android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.n9(boolean):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return !h8();
    }

    public final String o2() {
        n0 n0Var = this.f188641h;
        String strX = null;
        if (n0Var != null) {
            com.tencent.mm.storage.i8 i8VarY = n0Var.y(this.M3);
            if (n0.M(i8VarY) || n0.L(i8VarY)) {
                com.tencent.mm.modelimage.e0 e0VarX = this.f188641h.x(i8VarY, true);
                if (e0VarX != null) {
                    strX = w1.x(i8VarY, e0VarX, false);
                }
            } else if (n0.H(i8VarY)) {
                strX = n0.s(i8VarY);
            }
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return strX == null ? "" : strX;
    }

    public void o7() {
        e9(false);
        c8();
        if (!e7(1, true)) {
            K7();
            View view = this.f188690u1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloadDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloadDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            K7();
            W8(this.f188694v1, 8);
            K7();
            View view2 = this.f188698w1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloadDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloadDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            K7();
            View view3 = this.f188703x1;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloadDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "setHdImageActionDownloadDone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            K7();
            W8(this.f188708y1, 8);
            K7();
            this.f188712z1.setVisibility(8);
            K7();
            this.B1.setVisibility(8);
            Animation animationT7 = t7(1000);
            animationT7.setAnimationListener(new s6(this));
            K7();
            this.f188703x1.startAnimation(animationT7);
            t2.c(this.Y2, new ImageGalleryUI$$a(), 100, Boolean.TRUE);
        }
        n0 n0Var = this.f188641h;
        com.tencent.mm.storage.i8 i8VarY = n0Var == null ? null : n0Var.y(this.M3);
        if (!n0.M(i8VarY)) {
            q9();
            return;
        }
        r9();
        u40.s sVar = (u40.s) ((v40.v) bv4.n0.c(v40.v.class));
        sVar.getClass();
        if (i8VarY == null) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("chat_msg_witch_to_original", sVar.ma(i8VarY), 32337);
    }

    public boolean o8(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        boolean z16 = defaultDisplay.getWidth() < defaultDisplay.getHeight();
        hashCode();
        return z16;
    }

    public void o9(String str) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        l7(2, C7(this.f188641h, this.f188665o), com.tencent.mm.vfs.w6.i(str, false), this.G, false, this.f188635f3);
        h7(str, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.plugin.webview.ui.tools.media.n0 n0Var = this.f188659m;
        if (n0Var != null) {
            n0Var.a(this, i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws Exception {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onBackPressed", null);
        if (Y6()) {
            return;
        }
        S7();
        if (this.f188686t1.getVisibility() == 0) {
            S7();
            this.f188686t1.d(this.O2.longValue(), this.f188646i2.f448155e);
            return;
        }
        this.X = false;
        this.W.setVisibility(8);
        if (this.f188683s2) {
            p7(1);
            return;
        }
        try {
            p3 p3Var = n3.f189191a;
            p3Var.f189244c.clear();
            p3Var.b();
            p3Var.f189243b = false;
            O8();
            Z7();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", e16.getMessage(), null);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v125, types: [u40.s] */
    /* JADX WARN: Type inference failed for: r1v32, types: [u40.s] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Exception {
        Object obj;
        Display display;
        boolean z16;
        boolean z17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f188641h == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.dgu) {
            this.f188641h.w();
            A8("pic_video_wall");
            p7(0);
        }
        int id6 = view.getId();
        com.tencent.mm.ui.report.c0 c0Var = com.tencent.mm.ui.report.c0.Click3DotBtn;
        if (id6 == R.id.ozx) {
            KV17560Reporter.c(this).b(c0Var);
            final com.tencent.mm.storage.i8 i8VarW = this.f188641h.w();
            com.tencent.mm.ui.chatting.manager.z.a(i8VarW, getContext(), new Runnable() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$q
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = ImageGalleryUI.f188615m4;
                    ImageGalleryUI imageGalleryUI = this.f188742d;
                    imageGalleryUI.k7(i8VarW, imageGalleryUI.v9().booleanValue());
                    imageGalleryUI.c7(6);
                    imageGalleryUI.A8("pic_video_forward");
                    imageGalleryUI.a7(6);
                }
            });
        } else {
            int i16 = 2;
            if (view.getId() == R.id.spo) {
                KV17560Reporter.c(this).b(c0Var);
                if (g8()) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 0, true);
                    i1Var.f198461i = new g5(this);
                    i1Var.f198469q = this.K3;
                    i1Var.u();
                    ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                this.f188701x = false;
                this.R3 = 2;
                d9(false);
                if (V7(2) && Z8(this.f188646i2.f448151a)) {
                    if (this.f188646i2.f448151a.size() == 1) {
                        ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) this.f188646i2.f448151a.get(0);
                        zx4.y0 y0Var = this.f188646i2;
                        y0Var.f448153c = imageQBarDataBean;
                        y0Var.f448152b = null;
                        ((ScanCodeSheetItemLogic) this.T2).j(imageQBarDataBean.f149282e, E7(imageQBarDataBean.f149281d), 1000L);
                    } else {
                        ArrayList arrayList2 = (ArrayList) com.tencent.mm.plugin.scanner.b0.a(this, C7(this.f188641h, this.f188665o), this.f188646i2.f448151a, 0).f319907d;
                        if (arrayList2.size() == 1) {
                            ImageQBarDataBean imageQBarDataBean2 = (ImageQBarDataBean) arrayList2.get(0);
                            zx4.y0 y0Var2 = this.f188646i2;
                            y0Var2.f448152b = imageQBarDataBean2;
                            y0Var2.f448153c = imageQBarDataBean2;
                            ((ScanCodeSheetItemLogic) this.T2).j(imageQBarDataBean2.f149282e, E7(imageQBarDataBean2.f149281d), 1000L);
                        } else {
                            zx4.y0 y0Var3 = this.f188646i2;
                            y0Var3.f448152b = null;
                            y0Var3.f448153c = null;
                        }
                    }
                }
                A8("pic_video_three_dot");
            } else {
                int id7 = view.getId();
                com.tencent.mm.ui.report.c0 c0Var2 = com.tencent.mm.ui.report.c0.ClickSaveBtn;
                if (id7 == R.id.d2y) {
                    KV17560Reporter.c(this).b(c0Var2);
                    if (this.f188641h.w().isVideo()) {
                        com.tencent.mm.storage.i8 i8VarW2 = this.f188641h.w();
                        if (v9().booleanValue() && k8(i8VarW2)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "is downloading origin video,will mark auto save origin video[%s]", i8VarW2.I0());
                            m9(r.f189289e, this.f188665o.getCurrentItem());
                            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this);
                            b4Var.f198353c = getText(R.string.o25);
                            b4Var.c();
                            n0 n0Var = this.f188641h;
                            Long lValueOf = Long.valueOf(i8VarW2.getMsgId());
                            n0Var.getClass();
                            k kVar = k.f189055a;
                            k.f189057c.put(Long.valueOf(lValueOf.longValue()), Boolean.TRUE);
                        } else {
                            this.T.performClick();
                        }
                    } else {
                        i7();
                        if (this.f188641h.w() != null && this.f188641h.w().L2()) {
                            ?? r36 = this.f188683s2 ? 3 : this.f188641h.w().getMsgId() != this.H2 ? 2 : this.f188687t2;
                            A8("pic_video_save");
                            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ta(this.f188641h.w(), 2, r36, 1);
                        }
                    }
                } else if (view.getId() == R.id.cnb) {
                    com.tencent.mm.storage.i8 i8VarW3 = this.f188641h.w();
                    A8("pic_video_full_image");
                    ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
                    if (((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ma(i8VarW3) <= 0) {
                        int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                        com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(this);
                        b4Var2.f198353c = getText(R.string.nav);
                        b4Var2.c();
                        R8();
                        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    this.F2 = 2;
                    this.B2 = 0;
                    this.f188641h.X(this.f188665o.getCurrentItem(), false);
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Hb(this.f188641h.w());
                } else if (view.getId() == R.id.cnc) {
                    n0 n0Var2 = this.f188641h;
                    com.tencent.mm.storage.i8 i8VarY = n0Var2.y(A7());
                    if (i8VarY != null && n0.M(i8VarY)) {
                        w1 w1Var = n0Var2.f189147o;
                        w1Var.getClass();
                        com.tencent.mm.modelimage.e0 e0VarV = w1.v(i8VarY);
                        if (e0VarV != null) {
                            n0 n0Var3 = w1Var.f188867d;
                            if (n0Var3 != null) {
                                n0Var3.U(i8VarY, null, 1, fl.b.cancel);
                            }
                            if (ha.a().f189009d.contains(p53.k1.a(i8VarY))) {
                                ha haVarA = ha.a();
                                haVarA.f189009d.remove(p53.k1.a(i8VarY));
                                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                                com.tencent.mm.modelimage.c2.ga().g(e0VarV.f66876a, p53.k1.a(i8VarY), 1, haVarA);
                                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                                com.tencent.mm.modelimage.c2.ga().e(e0VarV.f66876a, p53.k1.a(i8VarY), 1);
                            } else {
                                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                                com.tencent.mm.modelimage.c2.ga().g(e0VarV.f66876a, p53.k1.a(i8VarY), 1, w1Var);
                                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                                com.tencent.mm.modelimage.c2.ga().e(e0VarV.f66876a, p53.k1.a(i8VarY), 1);
                            }
                        }
                    }
                    t2.c(this.Y2, new ImageGalleryUI$$a(), null, Boolean.FALSE);
                    int iA7 = A7();
                    p9(iA7, this.f188641h.y(iA7), false);
                } else if (view.getId() == R.id.spp) {
                    KV17560Reporter.c(this).b(c0Var2);
                    i7();
                    if (this.f188641h.w() != null && (this.f188641h.w().isVideo() || this.f188641h.w().L2())) {
                        boolean z18 = this.f188687t2;
                        if (this.f188683s2) {
                            i16 = 3;
                        } else if (this.f188641h.w().getMsgId() == this.H2) {
                            i16 = z18 ? 1 : 0;
                        }
                        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ta(this.f188641h.w(), 1, i16, 1);
                        A8("pic_video_save");
                    }
                } else if (view.getId() == R.id.spr) {
                    v8();
                } else if (view.getId() == R.id.actionbar_up_indicator || view.getId() == R.id.oy5) {
                    onBackPressed();
                } else if (view.getId() == R.id.jdi) {
                    boolean zIsChecked = this.f188688t3.isChecked();
                    if (!zIsChecked && n3.f189191a.f() >= 9) {
                        co.a.makeText(this, getResources().getString(R.string.fjk, 9), 1).show();
                        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    } else {
                        this.f188688t3.setChecked(!zIsChecked);
                        if (this.f188688t3.isChecked()) {
                            n3.f189191a.a(this.f188641h.w());
                        } else {
                            n3.f189191a.e(this.f188641h.w());
                        }
                    }
                } else if (view.getId() == R.id.kwj) {
                    boolean zP8 = p8();
                    if (this.f188641h != null) {
                        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).lb(this, this.f188641h.w(), 2, "video_play_btn", zP8 ? 2 : 1);
                    }
                    n0 n0Var4 = this.f188641h;
                    int currentItem = this.f188665o.getCurrentItem();
                    n0Var4.f189148p.z(n0Var4.y(currentItem), currentItem);
                } else if (view.getId() == R.id.p1o) {
                    com.tencent.mm.storage.i8 i8VarW4 = this.f188641h.w();
                    if (i8VarW4 != null) {
                        aw0.t2 t2VarG = aw0.b3.g(i8VarW4.I0());
                        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
                        if (((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).ya(i8VarW4) <= 0) {
                            int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                            com.tencent.mm.ui.widget.dialog.b4 b4Var3 = new com.tencent.mm.ui.widget.dialog.b4(this);
                            b4Var3.f198353c = getText(R.string.o26);
                            b4Var3.c();
                        } else if (l8(t2VarG, i8VarW4)) {
                            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
                            String strI0 = i8VarW4.I0();
                            ((gb0.i1) v0Var).getClass();
                            int i26 = aw0.b3.g(strI0).f9972i;
                            if (i26 == 112) {
                                z16 = true;
                            } else {
                                z16 = ((i26 == 121 || i26 == 122 || i26 == 120 || i26 == 123) && this.f188641h.w().getMsgId() == i8VarW4.getMsgId()) ? ((w9) this.f188641h.f189148p).f189498u : false;
                            }
                            if (z16 && v9().booleanValue()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "save origin video,will cancel save thumb video(just clear flag,not stop online task)", null);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "cancelSaveThumbVideo msgInfo:%s", Long.valueOf(i8VarW4.getMsgId()));
                                this.f188641h.f189148p.m(i8VarW4);
                                m9(r.f189289e, this.f188665o.getCurrentItem());
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            n0 n0Var5 = this.f188641h;
                            int iA72 = A7();
                            m0 m0Var = n0Var5.f189148p;
                            if (m0Var != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "viewOriginVideo, pos = " + iA72, null);
                                com.tencent.mm.storage.i8 i8VarY2 = m0Var.f188867d.y(iA72);
                                if (i8VarY2 == null || i8VarY2.getMsgId() == 0) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video", "msg is null", null);
                                } else if (n0.O(i8VarY2)) {
                                    aw0.t2 t2VarS = m0.s(i8VarY2);
                                    if (t2VarS == null) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "no video info for download origin video", null);
                                    } else {
                                        aw0.h3 h3VarD = aw0.h3.f9767h.d(t2VarS.g());
                                        if (h3VarD == null || com.tencent.mm.sdk.platformtools.x8.K0(h3VarD.f9773d)) {
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "no origin video cdn url", null);
                                        } else {
                                            g gVar = new g(i8VarY2, t2VarS, new c74.c(System.currentTimeMillis()), h3VarD);
                                            f fVar = new f(i8VarY2, t2VarS.d(), true);
                                            t64.k kVar2 = new t64.k(gVar);
                                            kVar2.b(fVar);
                                            kVar2.f361790l = m0Var;
                                            if (kVar2.o()) {
                                                k kVar3 = k.f189055a;
                                                k.f189056b.put(Long.valueOf(i8VarY2.getMsgId()), kVar2);
                                                kVar2.f361800v = j.f189042d;
                                                m0Var.f189111f = new wy4.p(i8VarY2, t2VarS.d(), false, 4);
                                                if (z17) {
                                                    o oVar = o.f189202a;
                                                    long msgId = i8VarY2.getMsgId();
                                                    HashMap map = o.f189205d;
                                                    if (oVar.a(msgId)) {
                                                        map.remove(Long.valueOf(msgId));
                                                    }
                                                    k.f189057c.put(Long.valueOf(i8VarY2.getMsgId()), Boolean.TRUE);
                                                }
                                                wy4.p pVar = m0Var.f189111f;
                                                pVar.getClass();
                                                pVar.f418201f = System.currentTimeMillis();
                                            }
                                        }
                                    }
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video", "not video can't download origin", null);
                                }
                            }
                            ft2.p0.m().c(new m7(this, aw0.b3.l(i8VarW4.I0())));
                        }
                    }
                    A8("pic_video_full_image");
                    ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Hb(this.f188641h.w());
                } else if (view.getId() == R.id.p1r || view.getId() == R.id.u51) {
                    n0 n0Var6 = this.f188641h;
                    int iA73 = A7();
                    m0 m0Var2 = n0Var6.f189148p;
                    if (m0Var2 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "viewOriginVideo, pos = " + iA73, null);
                        com.tencent.mm.storage.i8 i8VarY3 = m0Var2.f188867d.y(iA73);
                        if (i8VarY3 == null || i8VarY3.getMsgId() == 0) {
                            obj = null;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video", "msg is null", null);
                        } else {
                            if (n0.O(i8VarY3)) {
                                aw0.t2 t2VarS2 = m0.s(i8VarY3);
                                if (t2VarS2 == null) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "no video info for download origin video", null);
                                } else {
                                    t64.k kVarC = k.f189055a.c(i8VarY3.getMsgId());
                                    if (kVarC != null) {
                                        kVarC.p();
                                        wy4.p pVar2 = m0Var2.f189111f;
                                        if (pVar2 != null) {
                                            pVar2.f418202g.f58682l = fi5.d.c((System.currentTimeMillis() - pVar2.f418201f) / 1000.0f);
                                            m0Var2.f189111f.a();
                                        }
                                        wy4.p pVar3 = new wy4.p(i8VarY3, t2VarS2.d(), false, 5);
                                        m0Var2.f189111f = pVar3;
                                        pVar3.a();
                                        obj = null;
                                        m0Var2.f189111f = null;
                                    }
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video", "not video can't download origin", null);
                            }
                            obj = null;
                        }
                        t2.c(this.Y2, new ImageGalleryUI$$y(), obj, Boolean.FALSE);
                        W8(this.N, 8);
                        W8(this.Q, 8);
                        H8(A7());
                        display = getContentView().getDisplay();
                        if (display != null && display.getRotation() != 0 && display.getRotation() != 2) {
                            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
                        }
                        e9(false);
                    } else {
                        obj = null;
                        t2.c(this.Y2, new ImageGalleryUI$$y(), obj, Boolean.FALSE);
                        W8(this.N, 8);
                        W8(this.Q, 8);
                        H8(A7());
                        display = getContentView().getDisplay();
                        if (display != null) {
                            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
                        }
                        e9(false);
                    }
                } else if (view.getId() == R.id.t7f) {
                    if (W7()) {
                        x8(4);
                    } else {
                        KV17560Reporter.c(this).b(com.tencent.mm.ui.report.c0.ClickReadOrigBtn);
                        g7(4);
                        A8("pic_video_read_origin");
                    }
                } else if (view.getId() == R.id.gi1) {
                    q8(1265);
                    KV17560Reporter.c(this).b(com.tencent.mm.ui.report.c0.ClickWXABtn);
                    WxaInfo wxaInfoM8 = M8();
                    if (wxaInfoM8 == null || wxaInfoM8.f67125i != 1) {
                        z8(com.tencent.mm.plugin.appbrand.service.a0.f83452e, com.tencent.mm.plugin.appbrand.service.z.f83652f, null);
                    } else {
                        String strX7 = x7();
                        int iA = vt0.d.a(strX7);
                        int iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(strX7);
                        com.tencent.mm.plugin.appbrand.service.g4 g4Var = (com.tencent.mm.plugin.appbrand.service.g4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.g4.class);
                        String strB = wxaInfoM8.b();
                        int iH = rg0.j1.b().h();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String str = wxaInfoM8.f67120d;
                        String str2 = wxaInfoM8.f67123g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        ((com.tencent.mm.plugin.appbrand.report.h0) g4Var).aa(strB, iH, iA, strX7, iAa, "", jCurrentTimeMillis, 3, str, str2, wxaInfoM8.a());
                    }
                    A8("pic_video_miniapp");
                } else if (view.getId() == R.id.r_9) {
                    Context context = view.getContext();
                    try {
                        SourceImgInfo sourceImgInfoK8 = K8();
                        if (sourceImgInfoK8 != null) {
                            String str3 = sourceImgInfoK8.f67117d;
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                                ((uw2.h) ((vw2.g) bv4.n0.c(vw2.g.class))).ga(4, str3);
                                if (str3.startsWith("liteapp://")) {
                                    Uri uri = Uri.parse(str3);
                                    String host = uri.getHost();
                                    String queryParameter = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
                                    String queryParameter2 = uri.getQueryParameter("query");
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "url: " + str3 + ", host: " + uri.getHost() + ", path: " + queryParameter + ", query: " + queryParameter2, null);
                                    i40.d0 d0Var = new i40.d0();
                                    d0Var.f266620a = host;
                                    d0Var.f266621b = queryParameter;
                                    d0Var.f266622c = queryParameter2;
                                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new z6(this, d0Var));
                                } else if (!e2.f188878a.a(sourceImgInfoK8)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "dealImgSourceInfo, fallback to origin url", null);
                                    Intent intent = new Intent();
                                    intent.putExtra("rawUrl", str3);
                                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                                }
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "dealImgSourceInfo handle Exception, " + e16.getMessage(), null);
                    }
                } else if (view.getId() == R.id.spi) {
                    com.tencent.mm.storage.i8 i8VarW5 = this.f188641h.w();
                    if (i8VarW5 != null && (i8VarW5.isVideo() || i8VarW5.L2())) {
                        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Pa(this, i8VarW5, 1, 2, this.f188683s2 ? 3 : i8VarW5.getMsgId() != this.H2 ? 2 : this.f188687t2, V6(i8VarW5));
                        A8("pic_video_close");
                    }
                    KV17560Reporter.c(this).b(com.tencent.mm.ui.report.c0.ClickCrossBtnToClose);
                    onBackPressed();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ym3.c cVar = this.f188653k3;
        if (cVar != null) {
            ((qn3.l) cVar).d(configuration);
        }
        boolean z16 = oj.N(getTaskId()) || oj.P(this);
        hashCode();
        int i16 = configuration.orientation;
        if (i16 == 1 || z16) {
            hashCode();
            this.H = true;
            View decorView = getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnGlobalLayoutListener(new q7(this, decorView));
            return;
        }
        if (i16 == 2) {
            hashCode();
            this.H = true;
            View decorView2 = getWindow().getDecorView();
            decorView2.getViewTreeObserver().addOnGlobalLayoutListener(new r7(this, decorView2));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Exception {
        this.f188620b2 = getIntent().getIntExtra("msg_type", 0);
        this.f188623c2 = getIntent().getIntExtra("key_quote_msg_wait_send", 0) == 1;
        if (getIntent().getBooleanExtra("img_gallery_enter_use_share_element_anim", false)) {
            ((mw4.j) component(mw4.j.class)).f307414d.a(this.C3);
        }
        if (!isVASValid()) {
            requestWindowFeature(1);
        }
        oj.r0(this);
        if (h8()) {
            setTheme(R.style.ll);
        }
        this.f188700w3 = System.currentTimeMillis();
        this.f188696v3 = true;
        super.onCreate(bundle);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigImageGalleryUIViewPager()) == 1) {
            ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "onCreate: enable viewpager new", null);
            this.Y2 = new t2(this);
        }
        this.f188693v = getIntent().getBooleanExtra("img_enter_from_float_ball", false);
        if (h8()) {
            setMMTitle("");
            addIconOptionMenu(0, R.raw.icons_outlined_more, new a4(this));
            setBackBtn(new b4(this));
        } else {
            if (isVASValid()) {
                Window window = getWindow();
                if (eo.e0.d()) {
                    getWindow().setFlags(201327616, 201327616);
                } else if (eo.e0.c() || eo.e0.i() || eo.e0.e()) {
                    window.setFlags(134218752, 134218752);
                } else {
                    window.setFlags(134217728, 134217728);
                }
                setActionbarColor(0);
                View decorView = getWindow().getDecorView();
                decorView.getSystemUiVisibility();
                decorView.setSystemUiVisibility(1028);
                getSupportActionBar().o();
            } else {
                if (eo.h.c(19)) {
                    getWindow().setFlags(201327616, 201327616);
                    this.f188685t = true;
                } else {
                    getWindow().setFlags(1024, 1024);
                    this.f188685t = false;
                }
                setLightNavigationbarIcon();
            }
            getController().J();
        }
        initView();
        wx4.n nVar = new wx4.n(new wx4.s(this, this.f188641h, this.f188665o, this.O1, this.f188681s));
        this.f188668p = nVar;
        nVar.x2(51, this.H2, this.I1, this.f188629e);
        n0 n0Var = this.f188641h;
        if (n0Var != null) {
            this.U2.e(1, w1.v(n0Var.w()));
            if (this.f188683s2) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ma(this, this.f188641h.w(), 1, 0, 3);
            } else if (this.f188687t2) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ma(this, this.f188641h.w(), 1, 0, 1);
            }
        }
        this.G2 = bundle;
        this.L3.alive();
        this.f188664n3.alive();
        this.f188697w = false;
        w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        c4 c4Var = new c4(this);
        ((v80.q2) n2Var).getClass();
        this.T2 = new ScanCodeSheetItemLogic(context, c4Var, this);
        System.currentTimeMillis();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Dialog dialog;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "%d image gallery ui on destroy", Integer.valueOf(hashCode()));
        this.N1 = true;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f188638g2;
        if (i1Var != null && i1Var.i() && isVASValid() && (dialog = this.f188638g2.f198459g) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", " hide mBottomSheet!!", null);
            dialog.dismiss();
        }
        wy4.q.f418211a.b(this.f188637g ? 2 : 1);
        try {
            if (this.f188641h != null) {
                t9(this.M3);
                this.f188711z.d(this, this.M3, 0);
                n0 n0Var = this.f188641h;
                w1 w1Var = n0Var.f189147o;
                w1Var.f188867d = null;
                w1Var.f189464e.dead();
                HashMap map = w1Var.f189468i;
                if (map != null) {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        Bitmap bitmap = (Bitmap) ((WeakReference) map.get(it.next())).get();
                        if (bitmap != null && !bitmap.isRecycled()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryHolderImage", "recycle bitmap:%s", bitmap.toString());
                            bitmap.recycle();
                        }
                    }
                }
                n2 n2Var = w1Var.f189467h;
                n2Var.f189179m = null;
                n2Var.f189174e.clear();
                n2Var.f189177h.clear();
                n2Var.f189176g.clear();
                n2Var.f189175f.clear();
                n2Var.f189178i.clear();
                ((on0.f) n2Var.f189182p).e(new h2(n2Var));
                ((on0.f) n2Var.f189183q).e(new i2(n2Var));
                Bitmap bitmap2 = n2Var.f189188v;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "bitmap recycle %s", n2Var.f189188v.toString());
                    n2Var.f189188v.recycle();
                    n2Var.f189188v = null;
                }
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                com.tencent.mm.modelimage.c2.ga().d(w1Var);
                ha haVarA = ha.a();
                if (w1Var.equals(haVarA.f189010e)) {
                    haVarA.f189010e = null;
                }
                kotlinx.coroutines.y0.e(w1Var.f189471o.f189553a, null, 1, null);
                n0Var.f189148p.n();
                r3 r3Var = n0Var.f189149q;
                r3Var.s();
                r3Var.f188867d.f189142g.getContext().getWindow().clearFlags(128);
                r3Var.f189298g = true;
                r3Var.f188867d = null;
                r3Var.f189296e.clear();
                r3Var.f189296e = null;
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().y(r3Var);
                r3Var.f189297f.b(true);
                b25.e.f11385c.clear();
                C2CImgWaitingTimeStruct c2CImgWaitingTimeStruct = n0Var.f189157y;
                if (c2CImgWaitingTimeStruct != null) {
                    c2CImgWaitingTimeStruct.f52776m = c2CImgWaitingTimeStruct.i();
                    c2CImgWaitingTimeStruct.f52777n = fl.b.cancel;
                    c2CImgWaitingTimeStruct.k();
                }
                ((HashMap) n0Var.f189158z).clear();
                ((HashSet) n0.E).clear();
                SparseArray sparseArray = n0Var.f189155w.f850e;
                int size = sparseArray.size();
                for (int i16 = 0; i16 < size; i16++) {
                    sparseArray.keyAt(i16);
                    ((a25.o) sparseArray.valueAt(i16)).recycle();
                }
                n0.D.clear();
                n0Var.h();
                this.f188641h = null;
            }
            k9();
            l9(false);
            this.N2.removeAllUpdateListeners();
            this.L3.dead();
            this.f188664n3.dead();
            rg0.j1.n().d(this.f188672p3);
            ReleaseDealQBarStrEvent releaseDealQBarStrEvent = new ReleaseDealQBarStrEvent();
            releaseDealQBarStrEvent.f52020g.f213867a = this;
            releaseDealQBarStrEvent.e();
            RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = this.D1;
            if (redesignVideoPlayerSeekBar != null) {
                redesignVideoPlayerSeekBar.setPlayBtnOnClickListener(null);
            }
            this.D1 = null;
            F8();
            zx4.m0 m0Var = this.f188660m2;
            if (m0Var != null) {
                m0Var.f();
            }
            zx4.u0 u0Var = this.f188675q2;
            if (u0Var != null) {
                u0Var.b();
            }
            ym3.c cVar = this.f188653k3;
            if (cVar != null) {
                ((qn3.l) cVar).g();
            }
            MMPAGView mMPAGView = this.X2;
            if (mMPAGView != null) {
                mMPAGView.i(this.f188640g4);
                this.X2.h();
            }
            zx4.x0.c();
            S7();
            this.f188686t1.a();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ImageGalleryUI", e16, "", new Object[0]);
        }
        ce0.e eVar = ce0.e.INSTANCE;
        if (eVar.f23160g) {
            eVar.i();
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        com.tencent.mm.storage.i8 i8VarW;
        int i17;
        if (i16 == 82) {
            return true;
        }
        if (i16 == 4 && (i8VarW = this.f188641h.w()) != null && (i8VarW.isVideo() || i8VarW.L2())) {
            boolean z16 = this.f188687t2;
            if (this.f188683s2) {
                i17 = 3;
            } else {
                i17 = z16;
                if (i8VarW.getMsgId() != this.H2) {
                    i17 = 2;
                }
            }
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Pa(this, i8VarW, 1, 3, i17, V6(i8VarW));
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws Throwable {
        n0 n0Var;
        d74.d dVar;
        t64.u uVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "on pause", null);
        super.onPause();
        wx4.n nVar = this.f188668p;
        if (nVar != null) {
            nVar.F1();
        }
        if (this.A3) {
            this.A3 = false;
            w8(2);
        }
        if (!h8()) {
            getWindow().setFlags(2048, 2048);
        }
        if (!isFinishing() && (n0Var = this.f188641h) != null) {
            w9 w9Var = (w9) n0Var.f189148p;
            w9Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "pauseVideo", null);
            n0 n0Var2 = w9Var.f188867d;
            ga gaVarV = n0Var2 != null ? n0Var2.v() : null;
            if (gaVarV != null && (dVar = (d74.d) gaVarV.f188966p) != null) {
                if (!w9Var.f189495r) {
                    aw0.b3.y(w9Var.f189496s, dVar.getCurrentPosition(), dVar.getIsOnlineVideo());
                }
                if (dVar.isPlaying()) {
                    dVar.pause();
                    kotlinx.coroutines.l.d(w9Var.f189490m, null, null, new c9(w9Var, gaVarV, null), 3, null);
                }
                if (dVar.getIsOnlineVideo() && (uVar = w9Var.f189499v) != null) {
                    ((t64.k) uVar).p();
                }
            }
            n0Var.f189149q.s();
            SparseArray sparseArray = n0Var.f189155w.f850e;
            int size = sparseArray.size();
            for (int i16 = 0; i16 < size; i16++) {
                sparseArray.keyAt(i16);
                ((a25.o) sparseArray.valueAt(i16)).onPause();
            }
        }
        ji1.h0.b();
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().m0();
        k kVar = k.f189055a;
        k.f189058d = null;
        o oVar = o.f189202a;
        I7();
        if (this.f188670p1 != null) {
            I7();
            this.f188670p1.setOnClickListener(this);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        wx4.n nVar = this.f188668p;
        if (nVar != null) {
            nVar.E1();
        }
        n0 n0Var = this.f188641h;
        if (n0Var != null) {
            g1.f188928o = n0Var.f189151s ? 0 : 100000;
        }
        if (!h8()) {
            getWindow().clearFlags(2048);
        }
        if (!this.f188696v3 && this.f188641h != null) {
            int iA7 = A7();
            p9(iA7, this.f188641h.y(iA7), false);
            j7();
            if (this.f188641h.w() != null && this.f188641h.w().isVideo()) {
                k kVar = k.f189055a;
                k.f189058d = Long.valueOf(this.f188641h.w().getMsgId());
                o oVar = o.f189202a;
                this.f188641h.w().getClass();
            }
        }
        this.f188696v3 = false;
        n0 n0Var2 = this.f188641h;
        if (n0Var2 != null) {
            ((w9) n0Var2.f189148p).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onResume", null);
            SparseArray sparseArray = n0Var2.f189155w.f850e;
            int size = sparseArray.size();
            for (int i16 = 0; i16 < size; i16++) {
                sparseArray.keyAt(i16);
                ((a25.o) sparseArray.valueAt(i16)).onResume();
            }
        }
        rg0.j1.n().a(this.f188672p3);
        ji1.h0.a(true, true, true);
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().e0();
        this.V2 = null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        this.f188691u2 = getIntent().getBooleanExtra("img_gallery_back_from_grid", false);
        if (!this.f188689u && !h8() && !getIntent().getBooleanExtra("img_gallery_enter_use_share_element_anim", false)) {
            Bundle bundle = this.G2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[handleAnimation] isAnimated:" + this.f188695v2, null);
            if (!this.f188695v2) {
                this.f188695v2 = true;
                this.W1 = getIntent().getIntExtra("img_gallery_top", 0);
                this.X1 = getIntent().getIntExtra("img_gallery_left", 0);
                this.Y1 = getIntent().getIntExtra("img_gallery_width", 0);
                this.Z1 = getIntent().getIntExtra("img_gallery_height", 0);
                com.tencent.mm.storage.i8 i8VarY = this.f188641h.y(this.f188665o.getCurrentItem());
                if (this.W1 == 0 && this.X1 == 0 && this.Y1 == 0 && this.Z1 == 0 && i8VarY != null) {
                    ChattingUIPhotoInfoEvent chattingUIPhotoInfoEvent = new ChattingUIPhotoInfoEvent();
                    chattingUIPhotoInfoEvent.f51390g.f213120a = i8VarY;
                    chattingUIPhotoInfoEvent.e();
                    dl.j2 j2Var = chattingUIPhotoInfoEvent.f51391h;
                    this.Y1 = j2Var.f213225c;
                    this.Z1 = j2Var.f213226d;
                    this.X1 = j2Var.f213223a;
                    this.W1 = j2Var.f213224b;
                }
                this.f188626d2.e(this.X1, this.W1, this.Y1, this.Z1);
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(bundle == null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "[handleAnimation] savedInstanceState is null?%s", objArr);
                if (bundle == null) {
                    this.f188665o.getViewTreeObserver().addOnPreDrawListener(new x4(this, i8VarY));
                }
            }
        }
        super.onStart();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ce0.g.INSTANCE.h();
        ce0.e eVar = ce0.e.INSTANCE;
        if (eVar.f23160g) {
            eVar.i();
        }
        if (this.f188655l1 == null) {
            this.f188655l1 = findViewById(R.id.ma3);
        }
        W8(this.f188655l1, 8);
    }

    public final void p7(int i16) throws Exception {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "enterGrid source : " + i16, null);
        if (this.f188641h == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "try to enterGrid, but adapter is NULL", null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 13L, 1L, true);
        n0 n0Var = this.f188641h;
        int i17 = n0Var.f189143h.f188931c;
        if (n0Var.w() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "msgInfo is null", null);
            return;
        }
        int iA7 = (A7() - g1.f188928o) + this.f188641h.f189143h.f188933e;
        if (this.f188683s2) {
            O8();
            return;
        }
        Intent intent = new Intent();
        intent.setClass(getContext(), MediaHistoryGalleryUI.class);
        intent.addFlags(67108864);
        intent.putExtra("kintent_intent_source", i16);
        intent.putExtra("kintent_talker", x7());
        intent.putExtra("kintent_image_count", i17);
        intent.putExtra("kintent_image_index", iA7);
        intent.putExtra("key_biz_chat_id", this.f188645i);
        intent.putExtra("key_is_biz_chat", this.f188634f2);
        intent.putExtra("key_gallery_enter_scene", 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "enterGrid", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "enterGrid", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public boolean p8() {
        L7();
        return this.D1.f181004z;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00d4 A[Catch: all -> 0x0195, TryCatch #0 {, blocks: (B:82:0x0001, B:84:0x0024, B:86:0x0028, B:87:0x002f, B:92:0x003f, B:93:0x0047, B:94:0x0052, B:95:0x006b, B:97:0x0070, B:98:0x0073, B:102:0x007e, B:104:0x008a, B:106:0x0092, B:108:0x009c, B:109:0x00aa, B:111:0x00ae, B:121:0x00c6, B:123:0x00d4, B:125:0x00dd, B:127:0x00eb, B:128:0x00fc, B:118:0x00bb, B:129:0x0101, B:131:0x0112, B:134:0x011c, B:136:0x0120, B:138:0x0126, B:140:0x012e, B:142:0x0140, B:143:0x0159, B:147:0x0184, B:146:0x017c), top: B:153:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void p9(int r11, com.tencent.mm.storage.i8 r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.p9(int, com.tencent.mm.storage.i8, boolean):void");
    }

    public final void q7(boolean z16) {
        this.F2 = 0;
        l9(z16);
    }

    public final void q8(int i16) {
        WxaInfo wxaInfoM8 = M8();
        String strB = null;
        if (wxaInfoM8 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "launchAppBrandForScreenshotIfCan, wxaInfo is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "launchAppBrandForScreenshotIfCan, scene: %d, wxaInfo: %s", Integer.valueOf(i16), wxaInfoM8);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275967k = i16;
        w0Var.f275968l = wxaInfoM8.f67124h;
        w0Var.f275952b = wxaInfoM8.f67120d;
        w0Var.f275960f = wxaInfoM8.f67123g;
        n0 n0Var = this.f188641h;
        if (n0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "resolveWxaInfo, adapter is null", null);
        } else {
            strB = pz4.x0.b(n0Var.w());
        }
        String strX7 = x7();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strB) && pz4.x0.a(strX7, strB)) {
            w0Var.f275953b0 = new AppBrandLaunchModeParams("subpackage");
            w0Var.f275951a0 = strB;
            w0Var.f275977u = strX7;
        }
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(this, w0Var);
    }

    public final void q9() {
        K7();
        if (this.F1 == null) {
            this.F1 = (LinearLayout) this.f188690u1.findViewById(R.id.t_0);
        }
        LinearLayout linearLayout = this.F1;
        if (linearLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "updateFooterTitleTextForDefault, skipped, tvFooterTitleContainer is null.", null);
            return;
        }
        linearLayout.setVisibility(8);
        Y7();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "updateFooterTitleTextForDefault, hidden.", null);
    }

    public final void r7(com.tencent.mm.storage.i8 i8Var, int i16) {
        dp4.o oVar = (dp4.o) bv4.n0.c(dp4.o.class);
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        gb0.c1 c1Var = (gb0.c1) oVar;
        boolean zDa = c1Var.da(i8Var);
        boolean zFa = c1Var.fa(i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "check origin video: isC2COriginVideoPathEnabled=%b, isOriginVideoSaved=%b, isThumbExistButOriginNotDownloaded=%b", Boolean.TRUE, Boolean.valueOf(zDa), Boolean.valueOf(zFa));
        if (!zDa && !zFa) {
            n0.m(getContext(), i8Var, true, new h6(this));
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, true);
        i1Var.q(getString(R.string.o29), 17, 0);
        i1Var.f198461i = new b6(this, i8Var, i16);
        i1Var.f198469q = new e6(this, i8Var, i16);
        i1Var.A = new f6(this, i8Var, i16);
        i1Var.u();
    }

    public final void r8() throws Exception {
        WxaInfo wxaInfo = this.I3;
        if (wxaInfo != null) {
            z8(com.tencent.mm.plugin.appbrand.service.a0.f83452e, com.tencent.mm.plugin.appbrand.service.z.f83651e, wxaInfo);
        }
        if (this.J3 != null) {
            j11.k0 k0Var = (j11.k0) bv4.n0.c(j11.k0.class);
            String imgPath = this.J3;
            ((com.tencent.mm.plugin.appbrand.screenshot.r) k0Var).getClass();
            kotlin.jvm.internal.o.g(imgPath, "imgPath");
            com.tencent.mm.plugin.appbrand.screenshot.q qVarA = com.tencent.mm.plugin.appbrand.screenshot.q.f83405e.a();
            if (qVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnGuideShown, storage is null", null);
            } else {
                ht4.i0 db6 = qVarA.f83407d;
                kotlin.jvm.internal.o.g(db6, "db");
                com.tencent.mm.plugin.appbrand.utils.j4 j4Var = new com.tencent.mm.plugin.appbrand.utils.j4(db6, db6.b(Thread.currentThread().getId()), null);
                try {
                    new AppBrandScreenshotInfo().field_savedImgPath = imgPath;
                    lt4.d0 d0VarI = gl.e0.f249059q.i();
                    d0VarI.f300465d = gl.e0.f249062t.j(imgPath);
                    d0VarI.f300464c = "MicroMsg.SDK.BaseAppBrandScreenshotInfo";
                    AppBrandScreenshotInfo appBrandScreenshotInfo = (AppBrandScreenshotInfo) d0VarI.a().o(db6, AppBrandScreenshotInfo.class);
                    if (appBrandScreenshotInfo == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnGuideShown, query for " + imgPath + " fail", null);
                    } else if (appBrandScreenshotInfo.field_isGuideShown) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "updateOnGuideShown, not need", null);
                    } else {
                        appBrandScreenshotInfo.field_isGuideShown = true;
                        boolean zUpdate = qVarA.update(appBrandScreenshotInfo, new String[0]);
                        StringBuilder sb6 = new StringBuilder("updateOnGuideShown, update for ");
                        sb6.append(imgPath);
                        sb6.append(' ');
                        sb6.append(zUpdate ? oa.b.SUCCESS : "fail");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandScreenshotInfoStorage", sb6.toString(), null);
                    }
                    bi5.a.a(j4Var, null);
                } finally {
                }
            }
            z8(com.tencent.mm.plugin.appbrand.service.a0.f83453f, com.tencent.mm.plugin.appbrand.service.z.f83651e, this.I3);
        }
        this.I3 = null;
        this.J3 = null;
    }

    public final void r9() {
        K7();
        if (this.F1 == null) {
            this.F1 = (LinearLayout) this.f188690u1.findViewById(R.id.t_0);
        }
        LinearLayout linearLayout = this.F1;
        if (linearLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "updateFooterTitleTextForImage, skipped, tvFooterTitle is null.", null);
            return;
        }
        n0 n0Var = this.f188641h;
        com.tencent.mm.storage.i8 i8VarY = n0Var == null ? null : n0Var.y(this.M3);
        if (i8VarY == null || i8VarY.getMsgId() <= 0 || !n0.M(i8VarY)) {
            linearLayout.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "updateFooterTitleTextForImage, hidden, msgInfo is not a valid image, msgInfo: " + i8VarY, null);
            return;
        }
        ((qr.s0) bv4.n0.c(qr.s0.class)).getClass();
        int iIntValue = ((Integer) ((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Na(i8VarY).f319907d).intValue();
        if (iIntValue != -1 && iIntValue != 1) {
            if (iIntValue == 3 || iIntValue == 4) {
                linearLayout.setVisibility(8);
                return;
            }
            if (iIntValue == 6) {
                linearLayout.setVisibility(8);
                return;
            } else if (iIntValue != 7) {
                Y7();
                R8();
                linearLayout.setVisibility(8);
                return;
            }
        }
        linearLayout.setVisibility(8);
    }

    public final void s7(int i16, com.tencent.mm.storage.i8 i8Var, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f188641h.w());
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        gb0.c1 c1Var = (gb0.c1) ((dp4.o) bv4.n0.c(dp4.o.class));
        boolean zDa = c1Var.da(i8Var);
        boolean zFa = c1Var.fa(i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "check origin video: isC2COriginVideoPathEnabled=%b, isOriginVideoSaved=%b, isThumbExistButOriginNotDownloaded=%b", Boolean.TRUE, Boolean.valueOf(zDa), Boolean.valueOf(zFa));
        if (!zDa && !zFa) {
            n0.i(getContext(), arrayList);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, true);
        i1Var.q(getString(R.string.o29), 17, 0);
        i1Var.f198461i = new i6(this, i8Var, i16);
        i1Var.A = new j6(this, i8Var, i17);
        i1Var.f198469q = new k6(this, i8Var, i17, arrayList);
        i1Var.u();
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Sa(this, i8Var, i16, 1);
    }

    public final void s8(boolean z16) {
        n0 n0Var = this.f188641h;
        if (n0Var != null) {
            a25.q qVar = n0Var.f189155w;
            boolean z17 = !z16;
            qVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MediaGallery.MediaMultiLayerManager", "onFocusChanged hasFocus:" + z17, null);
            a25.i iVar = qVar.f848c;
            if (iVar != null) {
                iVar.b(z17);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01e1 A[ADDED_TO_REGION, REMOVE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s9() {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI.s9():void");
    }

    @Override // com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(mw4.j.class);
        hashSet.add(dw4.x.class);
        d05.a0.b(a25.c.class, l43.m.class);
        hashSet.add(a25.c.class);
        d05.a0.b(c25.a.class, a53.m.class);
        hashSet.add(c25.a.class);
        d05.a0.b(b25.h0.class, t43.a.class);
        hashSet.add(b25.h0.class);
        d05.a0.b(z15.b.class, q43.d.class);
        hashSet.add(z15.b.class);
        hashSet.add(a25.d.class);
        d05.a0.b(c25.b.class, z43.a.class);
        hashSet.add(c25.b.class);
        d05.a0.b(a25.d.class, k43.i.class);
        d05.a0.b(a25.d.class, a25.l.class);
        this.f188629e = getIntent().getStringExtra("img_gallery_talker");
        this.f188633f = getIntent().getStringExtra("img_gallery_chatroom_name");
    }

    public final Animation t7(int i16) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(i16);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new AccelerateInterpolator(10.0f));
        return alphaAnimation;
    }

    public final void t8() {
        this.f188706y = true;
        MMViewPager mMViewPager = this.f188665o;
        if (mMViewPager != null) {
            mMViewPager.setEnableGalleryScale(true);
            this.f188665o.setSingleMode(false);
        }
        n0 n0Var = this.f188641h;
        if (n0Var != null) {
            a25.q qVar = n0Var.f189155w;
            int iA7 = A7();
            a25.i iVar = qVar.f848c;
            if (iVar != null) {
                iVar.a(iA7);
            }
            a25.i iVar2 = qVar.f848c;
            if (iVar2 != null) {
                iVar2.c(false);
            }
            a25.o oVarA = qVar.a(iA7);
            if (oVarA != null) {
                oVarA.d(iA7, new b25.k0(false));
            }
        }
    }

    public final void t9(int i16) {
        com.tencent.mm.storage.i8 i8VarY = this.f188641h.y(i16);
        if (i8VarY == null || !i8VarY.P2() || this.f188704x2) {
            return;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e0(new s53.d0(i8VarY.V0(), "update", i8VarY, 0));
    }

    public final void u7(int i16, com.tencent.mm.storage.i8 i8Var) throws Exception {
        if (i8Var == null || !i8Var.P2()) {
            View view = this.T3;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "fillMpVideoInfoLayout", "(ILcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "fillMpVideoInfoLayout", "(ILcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (this.T3 == null) {
            this.T3 = ((ViewStub) findViewById(R.id.gi8)).inflate();
            this.X3 = findViewById(R.id.jse);
            this.Z3 = (ImageView) findViewById(R.id.jsd);
            this.f188619a4 = (ImageView) findViewById(R.id.jsm);
            this.U3 = (TextView) findViewById(R.id.jsl);
            this.W3 = (MMNeat7extView) findViewById(R.id.jsp);
            this.V3 = (TextView) findViewById(R.id.jsr);
            this.U3.getPaint().setFakeBoldText(true);
            this.V3.getPaint().setFakeBoldText(true);
            this.W3.getPaint().setFakeBoldText(true);
            this.Y3 = findViewById(R.id.jsq);
            this.T3.setOnClickListener(new t6(this));
        }
        boolean zF = nk.f(this);
        int iC = nk.c(this);
        if (this.f188685t && zF) {
            if (o8(this)) {
                View view2 = this.T3;
                if (view2 != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, 0, 0);
                    this.T3.setLayoutParams(layoutParams);
                }
            } else {
                View view3 = this.T3;
                if (view3 != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view3.getLayoutParams();
                    layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, iC, 0);
                    this.T3.setLayoutParams(layoutParams2);
                }
            }
        }
        rn0.g1 g1VarR = m0.r(i8Var);
        if (g1VarR == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "fillMpVideoInfoLayout mpShareVideoInfo is null", null);
            return;
        }
        this.W3.b(g1VarR.f399817g);
        rn0.q qVar = new rn0.q();
        qVar.f347491w = g1VarR.f399824q;
        String str = g1VarR.f399823p;
        qVar.f347487v = str;
        pi.d(this, str, this.Z3, this.U3);
        this.X3.setOnClickListener(new u6(this, g1VarR));
        this.Y3.setOnClickListener(new v6(this, g1VarR));
        com.tencent.mm.ui.tools.l6.a(this.X3);
        com.tencent.mm.ui.tools.l6.a(this.Y3);
        if (g1VarR.f399814d != null) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).d(g1VarR.f399814d, -1, 2, new Object[0]);
            View view4 = this.Y3;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "fillMpVideoInfoLayout", "(ILcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "fillMpVideoInfoLayout", "(ILcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = this.Y3;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "fillMpVideoInfoLayout", "(ILcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "fillMpVideoInfoLayout", "(ILcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f188619a4.getLayoutParams();
        int textSize = (int) (this.V3.getTextSize() * 1.45d);
        layoutParams3.height = textSize;
        layoutParams3.width = textSize;
        this.f188619a4.setLayoutParams(layoutParams3);
        if (this.f188704x2) {
            e9(false);
            h9();
        }
    }

    public String u8(long j16) {
        if (j16 < 0) {
            return "";
        }
        BigDecimal bigDecimal = new BigDecimal(j16);
        float fFloatValue = bigDecimal.divide(new BigDecimal(1073741824), 1, 0).floatValue();
        if (fFloatValue > 1.0f) {
            return ((int) fFloatValue) + "GB";
        }
        float fFloatValue2 = bigDecimal.divide(new BigDecimal(1048576), 0, 0).floatValue();
        if (fFloatValue2 > 1.0f) {
            return ((int) fFloatValue2) + "MB";
        }
        return ((int) bigDecimal.divide(new BigDecimal(1024), 0, 0).floatValue()) + "KB";
    }

    public final void u9(int i16, boolean z16, boolean z17) throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        if (z16) {
            boolean z18 = i16 >= com.tencent.mm.plugin.scanner.j1.f149415b;
            if (this.f188663n2.d(1, 2) == 5) {
                this.f188663n2.i(1, 3);
                d7(1, false);
                return;
            } else {
                this.f188663n2.i(1, z18 ? 1 : 3);
                this.f188663n2.g(1, new v7(this, z18));
                if (!z18) {
                    d7(1, false);
                }
            }
        } else {
            this.f188663n2.i(1, 2);
            d7(1, false);
        }
        if ((z17 || z16) && (i1Var = this.f188638g2) != null && i1Var.i()) {
            d9(false);
        }
    }

    public void v7() {
        super.finish();
    }

    public final void v8() {
        com.tencent.mm.storage.i8 i8VarY = this.f188641h.y(this.f188665o.getCurrentItem());
        u40.s sVar = (u40.s) ((v40.v) bv4.n0.c(v40.v.class));
        sVar.getClass();
        if (i8VarY != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("view_sys_album_pic", "view_clk", sVar.ma(i8VarY), 32337);
        }
        PInt pInt = new PInt();
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        oh5.l lVarMa = ((u40.u) wVar).ma(i8VarY, 1, pInt);
        if (qy1.d.g().c(new RepairerConfigViewOriginMediaSwitch()) == 1 && pInt.value == 1) {
            pInt.value = -2;
        }
        if (pInt.value == -2) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (!pp4.u.d(this, "android.permission.READ_EXTERNAL_STORAGE", true)) {
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Jb(i8VarY, false, 2);
                tw4.e1.B(this, getString(R.string.o2l), getString(R.string.hht), getString(R.string.g6z), getString(R.string.fic), false, new j7(this), null);
                return;
            }
        }
        String str = (String) lVarMa.f319907d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Ba(i8VarY, 1);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this);
            b4Var.f198353c = getText(R.string.nap);
            b4Var.c();
            r9();
            R8();
            ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Jb(i8VarY, false, 1);
            return;
        }
        com.tencent.mm.modelimage.e0 e0VarV = w1.v(i8VarY);
        Intent intent = new Intent(this, (Class<?>) ShowImageUI.class);
        intent.putExtra("key_image_path", str);
        intent.putExtra("key_image_uri_id", (Serializable) lVarMa.f319908e);
        intent.putExtra("key_placeholder_image_path", w1.z(i8VarY, e0VarV));
        intent.putExtra("key_message_id", i8VarY.getMsgId());
        intent.putExtra("key_message_talker", i8VarY.V0());
        intent.putExtra("key_favorite", true);
        intent.putExtra("show_menu", true);
        intent.putExtra("key_title", getText(R.string.nas));
        intent.putExtra("key_compress_type", 1);
        intent.putExtra("key_scene", 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "previewExternalImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI", "previewExternalImage", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        overridePendingTransition(R.anim.e0, R.anim.e1);
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Jb(i8VarY, true, 0);
    }

    public final Boolean v9() {
        return Boolean.valueOf(((gb0.c1) ((dp4.o) bv4.n0.c(dp4.o.class))).aa());
    }

    public final boolean w7() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_chat_video_scale, true);
    }

    public final void w8(int i16) {
        ChattingUIPhotoInfoEvent chattingUIPhotoInfoEvent = new ChattingUIPhotoInfoEvent();
        com.tencent.mm.storage.i8 i8VarW = this.f188641h.w();
        dl.i2 i2Var = chattingUIPhotoInfoEvent.f51390g;
        i2Var.f213120a = i8VarW;
        i2Var.f213121b = i16;
        chattingUIPhotoInfoEvent.e();
    }

    public final void w9(View view, String str) {
        int i16 = wy4.p.f418195q;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        int i17 = this.f188687t2 ? 1 : this.f188683s2 ? 3 : 0;
        wy4.p.f418195q = i17;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, "chat_username", this.f188629e);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, "chat_type", Integer.valueOf(this.f188637g ? 2 : 1));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, "report_scene", Integer.valueOf(i17));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 8, 31762);
        y8(view);
    }

    public final String x7() {
        String str = this.f188633f;
        return (str == null || str.isEmpty()) ? this.f188629e : this.f188633f;
    }

    public final void x8(int i16) {
        BizScreenshotMsgInfo bizScreenshotMsgInfoI8 = I8();
        if (bizScreenshotMsgInfoI8 == null && !com.tencent.mm.sdk.platformtools.x8.K0(bizScreenshotMsgInfoI8.f67110e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "readArticleOnScreenshot, bizScreenshotMsgInfo is null", null);
            return;
        }
        ((xt.s) ((vj.v6) bv4.n0.c(vj.v6.class))).fa(bizScreenshotMsgInfoI8, this.f188637g ? 2 : 1, i16);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", bizScreenshotMsgInfoI8.f67110e);
        oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final ImageGalleryUI y7() {
        if (this.f188622b4 == null) {
            this.f188622b4 = findViewById(R.id.spi);
        }
        return this;
    }

    public final void y8(View view) {
        Object objValueOf;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        long j16 = this.I1;
        if (j16 == 0) {
            com.tencent.mm.storage.i8 i8VarY = this.f188641h.y(this.M3);
            objValueOf = i8VarY != null ? String.valueOf(i8VarY.P0()) : null;
        } else {
            objValueOf = Long.valueOf(j16);
        }
        ((kq1.a) vVar).Wd(view, "msgid", objValueOf);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Wd(view, "playeridentifier", Long.valueOf(wy4.p.f418194p));
    }

    public final String z7() {
        n0 n0Var = this.f188641h;
        if (n0Var == null) {
            return null;
        }
        com.tencent.mm.storage.i8 i8VarY = n0Var.y(this.M3);
        if (i8VarY == null) {
            i8VarY = this.f188641h.w();
        }
        SourceImgInfo sourceImgInfoA = SourceImgInfo.a(i8VarY);
        return (sourceImgInfoA == null || sourceImgInfoA.f67118e != 11) ? com.tencent.mm.modelimage.y0.c(i8VarY) : sourceImgInfoA.f67117d;
    }

    public final void z8(com.tencent.mm.plugin.appbrand.service.a0 scene, com.tencent.mm.plugin.appbrand.service.z action, WxaInfo wxaInfo) {
        if (wxaInfo == null) {
            wxaInfo = M8();
        }
        if (wxaInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "reportAppBrandScreenshotForwardExposeClick, wxaInfo is null", null);
            return;
        }
        if (wxaInfo.f67125i == 1) {
            return;
        }
        ((com.tencent.mm.plugin.appbrand.screenshot.j) ((com.tencent.mm.plugin.appbrand.service.o4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.o4.class))).getClass();
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(action, "action");
        String appId = wxaInfo.f67120d;
        kotlin.jvm.internal.o.g(appId, "appId");
        WeAppScreenshotForwardExposeClickStruct weAppScreenshotForwardExposeClickStruct = new WeAppScreenshotForwardExposeClickStruct();
        weAppScreenshotForwardExposeClickStruct.f59961d = scene.f83456d;
        weAppScreenshotForwardExposeClickStruct.f59962e = action.f83654d;
        weAppScreenshotForwardExposeClickStruct.f59963f = weAppScreenshotForwardExposeClickStruct.b("AppId", com.tencent.mm.plugin.appbrand.utils.i1.a(appId), true);
        String str = wxaInfo.f67123g;
        weAppScreenshotForwardExposeClickStruct.f59964g = weAppScreenshotForwardExposeClickStruct.b("EnterPath", str != null ? com.tencent.mm.plugin.appbrand.utils.i1.a(str) : null, true);
        weAppScreenshotForwardExposeClickStruct.k();
    }
}
