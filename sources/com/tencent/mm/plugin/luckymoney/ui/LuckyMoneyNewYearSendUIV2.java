package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.WxPayLuckMoneyNewYearDownloadPAGResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import com.tencent.mm.autogen.mmdata.rpt.HbSessionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.LuckyMoneyNewYearReportStruct;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceTransLayout;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.view.MMPAGView;
import dl.b30;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes10.dex */
public class LuckyMoneyNewYearSendUIV2 extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int E2 = 0;
    public View A;
    public int A2;
    public LinearLayout B;
    public int B1;
    public int B2;
    public TextView C;
    public String C1;
    public final kq.a C2;
    public TextView D;
    public String D1;
    public int D2;
    public LinearLayout E;
    public String E1;
    public ImageView F;
    public LuckyMoneyAutoScrollView G;
    public int G1;
    public TextView H;
    public Button I;

    /* renamed from: J */
    public RelativeLayout f137726J;
    public TextView K;
    public LinkedList K1;
    public TextView L;
    public Button M;
    public ChatFooterPanel M1;
    public LuckyMoneyVoiceTransLayout N;
    public b N1;
    public ViewGroup O1;
    public ImageView P;
    public View P1;
    public FrameLayout Q;
    public IEmojiInfo Q1;
    public h23.h R;
    public IEmojiInfo R1;
    public FrameLayout S;
    public HBReportNewStruct S1;
    public h23.e T;
    public HbSessionReportStruct T1;
    public RelativeLayout U;
    public int U1;
    public ImageView V;
    public int V1;
    public ImageView W;
    public int W1;
    public TextView X;
    public int X1;
    public LinearLayout Y;
    public int Y1;
    public CheckBox Z;
    public int Z1;

    /* renamed from: a2 */
    public int f137727a2;

    /* renamed from: b2 */
    public long f137728b2;

    /* renamed from: c2 */
    public boolean f137729c2;

    /* renamed from: d2 */
    public boolean f137730d2;

    /* renamed from: e2 */
    public String f137731e2;

    /* renamed from: f2 */
    public boolean f137732f2;

    /* renamed from: g2 */
    public wk.h f137733g2;

    /* renamed from: h */
    public View f137734h;

    /* renamed from: h2 */
    public int f137735h2;

    /* renamed from: i */
    public View f137736i;

    /* renamed from: i2 */
    public String f137737i2;

    /* renamed from: j2 */
    public String f137738j2;

    /* renamed from: k2 */
    public int f137739k2;

    /* renamed from: l1 */
    public MMPAGView f137740l1;

    /* renamed from: l2 */
    public String f137741l2;

    /* renamed from: m */
    public ImageView f137742m;

    /* renamed from: m2 */
    public String f137743m2;

    /* renamed from: n */
    public View f137744n;

    /* renamed from: n2 */
    public long f137745n2;

    /* renamed from: o */
    public TextView f137746o;

    /* renamed from: o2 */
    public boolean f137747o2;

    /* renamed from: p */
    public View f137748p;

    /* renamed from: p0 */
    public TextView f137749p0;

    /* renamed from: p1 */
    public MMPAGView f137750p1;

    /* renamed from: p2 */
    public long f137751p2;

    /* renamed from: q */
    public BaseEmojiView f137752q;

    /* renamed from: q1 */
    public s65.v1 f137753q1;

    /* renamed from: q2 */
    public List f137754q2;

    /* renamed from: r */
    public RoundCornerRelativeLayout f137755r;

    /* renamed from: r1 */
    public s65.v1 f137756r1;

    /* renamed from: r2 */
    public int f137757r2;

    /* renamed from: s */
    public View f137758s;

    /* renamed from: s1 */
    public View f137759s1;

    /* renamed from: s2 */
    public int f137760s2;

    /* renamed from: t */
    public ImageView f137761t;

    /* renamed from: t1 */
    public MMPAGView f137762t1;

    /* renamed from: t2 */
    public final IListener f137763t2;

    /* renamed from: u */
    public View f137764u;

    /* renamed from: u1 */
    public String f137765u1;

    /* renamed from: u2 */
    public final wk.e f137766u2;

    /* renamed from: v */
    public TextView f137767v;

    /* renamed from: v1 */
    public String f137768v1;

    /* renamed from: v2 */
    public final wk.f f137769v2;

    /* renamed from: w */
    public LinearLayout f137770w;

    /* renamed from: w1 */
    public String f137771w1;

    /* renamed from: w2 */
    public final hu0.m0 f137772w2;

    /* renamed from: x */
    public MMAnimateView f137773x;

    /* renamed from: x0 */
    public TextView f137774x0;

    /* renamed from: x1 */
    public String f137775x1;

    /* renamed from: x2 */
    public final com.tencent.mm.sdk.platformtools.e4 f137776x2;

    /* renamed from: y */
    public TextView f137777y;

    /* renamed from: y0 */
    public View f137778y0;

    /* renamed from: y1 */
    public int f137779y1;

    /* renamed from: y2 */
    public final i23.n f137780y2;

    /* renamed from: z */
    public LinearLayout f137781z;

    /* renamed from: z1 */
    public String f137782z1;

    /* renamed from: z2 */
    public final View.OnClickListener f137783z2;
    public Dialog A1 = null;
    public List F1 = null;
    public boolean H1 = true;
    public int I1 = 0;
    public int J1 = 0;
    public int L1 = -1;

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2$1 */
    public class AnonymousClass1 extends IListener<WxPayLuckMoneyNewYearDownloadPAGResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -261846412;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WxPayLuckMoneyNewYearDownloadPAGResultEvent wxPayLuckMoneyNewYearDownloadPAGResultEvent = (WxPayLuckMoneyNewYearDownloadPAGResultEvent) iEvent;
            Boolean boolValueOf = Boolean.valueOf(wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g.f212368a);
            b30 b30Var = wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "downloadPAGResultIListener downloadret\uff1a%s unfoldret:%s", boolValueOf, Boolean.valueOf(b30Var.f212369b));
            if (b30Var.f212368a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "downloadPAGResult succ", null);
                return true;
            }
            boolean z16 = b30Var.f212369b;
            LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = LuckyMoneyNewYearSendUIV2.this;
            if (!z16 || !com.tencent.mm.plugin.luckymoney.model.r4.a()) {
                int i16 = LuckyMoneyNewYearSendUIV2.E2;
                luckyMoneyNewYearSendUIV2.U6(0);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "zipPAGResult succ", null);
            luckyMoneyNewYearSendUIV2.f137771w1 = "start";
            luckyMoneyNewYearSendUIV2.U6(5);
            luckyMoneyNewYearSendUIV2.f137763t2.dead();
            return true;
        }
    }

    public LuckyMoneyNewYearSendUIV2() {
        new com.tencent.mm.sdk.platformtools.q3();
        this.U1 = 1;
        this.V1 = 0;
        this.W1 = 0;
        this.X1 = 0;
        this.Y1 = 0;
        this.Z1 = 0;
        this.f137727a2 = 0;
        this.f137728b2 = 0L;
        this.f137729c2 = false;
        this.f137730d2 = false;
        this.f137731e2 = "";
        this.f137732f2 = false;
        this.f137735h2 = 10;
        this.f137737i2 = "";
        this.f137738j2 = "";
        this.f137739k2 = 1;
        this.f137741l2 = "";
        this.f137743m2 = "";
        this.f137745n2 = 0L;
        this.f137747o2 = false;
        this.f137754q2 = null;
        this.f137757r2 = 0;
        this.f137760s2 = 0;
        this.f137763t2 = new IListener<WxPayLuckMoneyNewYearDownloadPAGResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -261846412;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WxPayLuckMoneyNewYearDownloadPAGResultEvent wxPayLuckMoneyNewYearDownloadPAGResultEvent = (WxPayLuckMoneyNewYearDownloadPAGResultEvent) iEvent;
                Boolean boolValueOf = Boolean.valueOf(wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g.f212368a);
                b30 b30Var = wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "downloadPAGResultIListener downloadret\uff1a%s unfoldret:%s", boolValueOf, Boolean.valueOf(b30Var.f212369b));
                if (b30Var.f212368a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "downloadPAGResult succ", null);
                    return true;
                }
                boolean z16 = b30Var.f212369b;
                LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = LuckyMoneyNewYearSendUIV2.this;
                if (!z16 || !com.tencent.mm.plugin.luckymoney.model.r4.a()) {
                    int i16 = LuckyMoneyNewYearSendUIV2.E2;
                    luckyMoneyNewYearSendUIV2.U6(0);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "zipPAGResult succ", null);
                luckyMoneyNewYearSendUIV2.f137771w1 = "start";
                luckyMoneyNewYearSendUIV2.U6(5);
                luckyMoneyNewYearSendUIV2.f137763t2.dead();
                return true;
            }
        };
        this.f137766u2 = new wh(this);
        this.f137769v2 = new yh(this);
        this.f137772w2 = new hu0.m0() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2$$a
            /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
            @Override // hu0.m0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void a(hu0.j1 r8) {
                /*
                    r7 = this;
                    int r0 = com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2.E2
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2 r0 = r7.f137784a
                    r0.getClass()
                    dm.l r1 = r8.f264996d
                    java.lang.String r1 = r1.field_fullpath
                    int r2 = r8.f264995c
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    hu0.i1 r3 = r8.f264993a
                    java.lang.Object[] r1 = new java.lang.Object[]{r1, r3, r2}
                    java.lang.String r2 = "MicroMsg.LuckyMoneyNewYearSendUIV2"
                    java.lang.String r4 = "CdnPLCJavaHelperListener:%s %s %s"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r1)
                    java.lang.String r1 = r0.f137731e2
                    dm.l r4 = r8.f264996d
                    java.lang.String r4 = r4.field_fullpath
                    boolean r1 = r1.equals(r4)
                    r4 = 0
                    if (r1 == 0) goto L8f
                    int r1 = r0.f137739k2
                    r5 = 1
                    if (r1 != r5) goto L31
                    goto L8f
                L31:
                    int r1 = r3.ordinal()
                    r5 = 3
                    r6 = 4
                    if (r1 == r5) goto L73
                    if (r1 == r6) goto L4b
                    r8 = 5
                    if (r1 == r8) goto L82
                    r8 = 12
                    if (r1 == r8) goto L73
                    r8 = 14
                    if (r1 == r8) goto L73
                    r8 = 16
                    if (r1 == r8) goto L73
                    goto L82
                L4b:
                    dm.g r8 = r8.f264998f
                    if (r8 == 0) goto L6b
                    r0.f137739k2 = r5
                    java.lang.String r1 = r8.field_aesKey
                    r0.f137741l2 = r1
                    java.lang.String r3 = r8.field_fileId
                    r0.f137743m2 = r3
                    long r4 = r8.field_fileLength
                    r0.f137745n2 = r4
                    java.lang.Long r8 = java.lang.Long.valueOf(r4)
                    java.lang.Object[] r8 = new java.lang.Object[]{r1, r3, r8}
                    java.lang.String r1 = "onUploadVoiceSuccess cdnAesKey:%s cdnVoiceUrl:%s cdnFileLength:%s"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r8)
                    goto L82
                L6b:
                    r0.f137739k2 = r6
                    java.lang.String r8 = "error:onUploadVoiceSuccess, but getSceneResult is null"
                    com.tencent.mm.sdk.platformtools.m2.e(r2, r8, r4)
                    goto L82
                L73:
                    java.lang.String r8 = r3.name()
                    java.lang.Object[] r8 = new java.lang.Object[]{r8}
                    java.lang.String r1 = "cdn upload failed, fallback to cgi %s"
                    com.tencent.mm.sdk.platformtools.m2.e(r2, r1, r8)
                    r0.f137739k2 = r6
                L82:
                    android.view.View r8 = r0.f137736i
                    if (r8 == 0) goto L94
                    com.tencent.mm.plugin.luckymoney.ui.zh r1 = new com.tencent.mm.plugin.luckymoney.ui.zh
                    r1.<init>(r0)
                    r8.post(r1)
                    goto L94
                L8f:
                    java.lang.String r8 = "no need this upload result"
                    com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r4)
                L94:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUIV2$$a.a(hu0.j1):void");
            }
        };
        this.f137776x2 = new com.tencent.mm.sdk.platformtools.e4(new ai(this), true);
        this.f137780y2 = new sg(this);
        this.f137783z2 = new ug(this);
        this.A2 = 0;
        this.B2 = 0;
        this.C2 = new mh(this);
        this.D2 = 0;
    }

    public static void M6(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2, boolean z16) {
        if (!com.tencent.mm.vfs.w6.k(luckyMoneyNewYearSendUIV2.f137731e2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "file not exits:" + luckyMoneyNewYearSendUIV2.f137731e2, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "startVoicePlay", null);
        luckyMoneyNewYearSendUIV2.f137732f2 = true;
        ImageView imageView = luckyMoneyNewYearSendUIV2.W;
        String str = com.tencent.mm.plugin.luckymoney.model.r4.f136857a;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.amt);
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
            if (animationDrawable != null) {
                animationDrawable.start();
            }
        }
        ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).getClass();
        dw0.e0 e0Var = new dw0.e0(luckyMoneyNewYearSendUIV2, 1.0f);
        luckyMoneyNewYearSendUIV2.f137733g2 = e0Var;
        e0Var.f216582e = luckyMoneyNewYearSendUIV2.f137766u2;
        e0Var.f216583f = luckyMoneyNewYearSendUIV2.f137769v2;
        e0Var.H(luckyMoneyNewYearSendUIV2.f137731e2, true, 0, true);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        luckyMoneyNewYearSendUIV2.f137751p2 = System.currentTimeMillis();
        if (z16) {
            luckyMoneyNewYearSendUIV2.Y6(14);
        }
        luckyMoneyNewYearSendUIV2.f137757r2 = -1;
        luckyMoneyNewYearSendUIV2.T.f(false);
        List list = luckyMoneyNewYearSendUIV2.f137754q2;
        if (list != null && list.size() > 0) {
            h23.e.f258459q.a(luckyMoneyNewYearSendUIV2.f137754q2, 0);
            h23.e eVar = luckyMoneyNewYearSendUIV2.T;
            String str2 = luckyMoneyNewYearSendUIV2.f137737i2;
            eVar.getClass();
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            eVar.f258474l = str2;
            h23.e eVar2 = luckyMoneyNewYearSendUIV2.T;
            String str3 = luckyMoneyNewYearSendUIV2.f137738j2;
            eVar2.getClass();
            kotlin.jvm.internal.o.g(str3, "<set-?>");
            eVar2.f258475m = str3;
            h23.e eVar3 = luckyMoneyNewYearSendUIV2.T;
            eVar3.f258476n = 1;
            eVar3.f258477o = 1;
            eVar3.c(luckyMoneyNewYearSendUIV2.f137754q2);
        }
        if (luckyMoneyNewYearSendUIV2.getStreamVolume(3) <= 0) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            ch chVar = new ch(luckyMoneyNewYearSendUIV2);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(chVar, 2000L, false);
        }
    }

    public static void N6(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        int i16 = luckyMoneyNewYearSendUIV2.J1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 1) {
            if (!(luckyMoneyNewYearSendUIV2.I1 == 1)) {
                luckyMoneyNewYearSendUIV2.d7();
                return;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyNewYearSendUIV2.getContext(), 1, false);
            i1Var.f198461i = new yg(luckyMoneyNewYearSendUIV2);
            i1Var.f198469q = new zg(luckyMoneyNewYearSendUIV2);
            i1Var.u();
        }
    }

    public static void O6(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        View view = luckyMoneyNewYearSendUIV2.f137778y0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "hideAllPAGAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "hideAllPAGAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyNewYearSendUIV2.f137740l1.i(luckyMoneyNewYearSendUIV2.f137753q1);
        luckyMoneyNewYearSendUIV2.f137750p1.i(luckyMoneyNewYearSendUIV2.f137756r1);
        luckyMoneyNewYearSendUIV2.f137740l1.setVisibility(8);
        luckyMoneyNewYearSendUIV2.f137750p1.setVisibility(8);
        luckyMoneyNewYearSendUIV2.f137740l1.n();
        luckyMoneyNewYearSendUIV2.f137750p1.n();
        luckyMoneyNewYearSendUIV2.f137762t1.setVisibility(8);
        luckyMoneyNewYearSendUIV2.f137762t1.n();
    }

    public final void P6() {
        if (this.Q1 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "dealXmlAddEmojiInfo() mEmojiInfo == null", null);
            return;
        }
        try {
            int iIndexOf = this.f137782z1.indexOf("<wcpayinfo>");
            if (iIndexOf > 0 && iIndexOf < this.f137782z1.length()) {
                StringBuilder sb6 = new StringBuilder();
                IEmojiInfo emojiInfo = this.Q1;
                if (emojiInfo == null) {
                    ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).getClass();
                    emojiInfo = new EmojiInfo();
                }
                i13.l.a(sb6, emojiInfo, 0);
                StringBuilder sb7 = new StringBuilder(this.f137782z1.substring(0, iIndexOf));
                String strTrim = this.f137782z1.substring(iIndexOf).trim();
                sb7.append((CharSequence) sb6);
                sb7.append(strTrim);
                this.f137782z1 = sb7.toString();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "dealXmlAddEmojiInfo() success", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "dealXmlAddEmojiInfo() Exception:%s", e16.getMessage());
        }
    }

    public final void Q6(int i16, Intent intent) {
        com.tencent.mm.plugin.luckymoney.model.q5 q5Var;
        String strS = nt0.w1.s();
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onActivityResult() resultCode == RESULT_OK", null);
            this.D2 = 1;
            String str = this.f137737i2;
            String str2 = this.f137738j2;
            String str3 = this.f137775x1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str, str2, 1, strS, str3 == null ? "" : str3);
        } else {
            if (intent != null) {
                this.D2 = intent.getIntExtra("key_pay_reslut_type", 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "doNetSceneLuckyMoneyReport() data == null", null);
                this.D2 = 3;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onActivityResult() resultCode != RESULT_OK  payType:%s", Integer.valueOf(this.D2));
            String str4 = this.f137737i2;
            String str5 = this.f137738j2;
            int i17 = this.D2;
            String str6 = this.f137775x1;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str4, str5, i17, strS, str6 == null ? "" : str6);
        }
        rg0.j1.n().f345592b.g(q5Var);
    }

    public final void R6(int i16) {
        String md52;
        int type;
        com.tencent.mm.plugin.luckymoney.model.w5 w5Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "doSend()", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 15, 3, 0, 1, 1);
        f7(true);
        e7();
        String strS = nt0.w1.s();
        IEmojiInfo iEmojiInfo = this.Q1;
        if (iEmojiInfo != null) {
            md52 = iEmojiInfo.getMd5();
            type = this.Q1.getType();
        } else {
            md52 = "";
            type = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "doSend() mUniqueId:%s userConfirmJump:%s lastPayResult:%s mSendId:%s", this.f137738j2, Integer.valueOf(i16), Integer.valueOf(this.D2), this.f137737i2);
        if (this.f137729c2) {
            int i17 = this.G1;
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.m5(1, i17, i17, 3, this.E1, this.f137775x1, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.s(), 2), false);
            return;
        }
        int i18 = this.f137739k2;
        if (i18 == 3) {
            w5Var = new com.tencent.mm.plugin.luckymoney.model.w5();
            w5Var.f136951a = this.f137743m2;
            w5Var.f136952b = this.f137741l2;
            w5Var.f136953c = this.f137745n2;
            w5Var.f136954d = this.N.getF138957r();
            if (this.Z.isChecked()) {
                w5Var.f136955e = h23.e.f258459q.a(this.f137754q2, 512);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "not use voice, because cdnUploadState is %s", Integer.valueOf(i18));
        }
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.x5(this.G1, this.E1, com.tencent.mm.plugin.luckymoney.model.z4.j(strS), this.f137775x1, strS, nt0.w1.m(), this.f137779y1, md52, type, this.f137738j2, i16, this.D2, this.f137737i2, w5Var), false);
    }

    public final void S6() throws Throwable {
        int i16;
        this.W1++;
        this.L1++;
        LinkedList linkedList = this.K1;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "genRandomAmountIndex yearMessList is empty!", null);
            i16 = -1;
        } else {
            i16 = this.L1 < this.K1.size() ? this.L1 : 0;
        }
        this.L1 = i16;
        if (i16 >= 0 && i16 < this.K1.size()) {
            this.G1 = ((com.tencent.mm.plugin.luckymoney.model.s4) this.K1.get(this.L1)).f136877a;
            this.E1 = ((com.tencent.mm.plugin.luckymoney.model.s4) this.K1.get(this.L1)).f136878b;
            this.C1 = ((com.tencent.mm.plugin.luckymoney.model.s4) this.K1.get(this.L1)).f136879c;
            this.D1 = ((com.tencent.mm.plugin.luckymoney.model.s4) this.K1.get(this.L1)).f136880d;
            String str = ((com.tencent.mm.plugin.luckymoney.model.s4) this.K1.get(this.L1)).f136881e;
            List list = ((com.tencent.mm.plugin.luckymoney.model.s4) this.K1.get(this.L1)).f136882f;
            this.F1 = list;
            if (list == null || ((LinkedList) list).size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "randomCloudWords is null", null);
            } else {
                h23.h hVar = this.R;
                List cloudWords = this.F1;
                hVar.getClass();
                kotlin.jvm.internal.o.g(cloudWords, "cloudWords");
                if (h23.h.f258481f == null) {
                    String str2 = com.tencent.mm.plugin.luckymoney.model.r4.e() + "/WXfzysc.ttf";
                    if (!com.tencent.mm.vfs.w6.k(str2)) {
                        com.tencent.mm.plugin.luckymoney.model.r4.p();
                    }
                    if (com.tencent.mm.vfs.w6.k(str2)) {
                        h23.h.f258481f = Typeface.createFromFile(str2);
                    } else {
                        h23.h.f258481f = null;
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyWordCloudTextHelper", "ttf not exits:" + str2, null);
                    }
                }
                hVar.f258485d = cloudWords;
                h23.s sVar = hVar.f258484c;
                sVar.f258520g = 0.6f;
                sVar.f258519f = 12.0f;
                sVar.f258517d = 2000L;
                sVar.f258525l = true;
                sVar.f258524k = h23.h.f258481f;
                sVar.f258523j = sVar.f258514a.getResources().getColor(R.color.xk);
                sVar.f258521h = true;
                sVar.f258526m = false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "yearMessList.size():%s\uff0cmSelectIndex\uff1a%s, randomAmount:%s, randomWishing:%s, randomWishKeyWord:%s, randomPagName:%s", Integer.valueOf(this.K1.size()), Integer.valueOf(this.L1), Integer.valueOf(this.G1), this.E1, this.C1, this.D1);
        this.G.setFinalText(com.tencent.mm.wallet_core.ui.r1.o(this.G1 / 100.0d));
        g7(false);
        this.G.setFocusable(false);
        this.A.setFocusable(false);
        this.A.setClickable(false);
        this.f137781z.setFocusable(false);
        this.f137781z.setClickable(false);
        this.E.setFocusable(false);
        this.E.setClickable(false);
        this.G.setContentDescription("");
        if (!this.H1) {
            com.tencent.mm.plugin.luckymoney.model.r4.j(this.E, 4);
            LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = this.G;
            luckyMoneyAutoScrollView.f137283y = new hh(this);
            com.tencent.mm.sdk.platformtools.x3.h(new j(luckyMoneyAutoScrollView));
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        eh ehVar = new eh(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(ehVar, 500L, false);
    }

    public final void T6() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_NEW_YEAR_LAST_SEND_EMOJI_MD5_NEW_STRING, "");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && this.A2 != 5) {
            c7(str);
        } else if (!com.tencent.mm.plugin.luckymoney.model.r4.a()) {
            U6(6);
        } else {
            this.f137771w1 = "start";
            U6(5);
        }
    }

    public final void U6(int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new ah(this, i16));
    }

    public final void V6() {
        boolean z16 = this.f137730d2;
        View.OnClickListener onClickListener = this.f137783z2;
        if (z16) {
            LuckyMoneyVoiceTransLayout luckyMoneyVoiceTransLayout = this.N;
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_wxpay_close_newyear_voice_trans, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "clicfg_android_wxpay_close_newyear_voice_trans %s", Boolean.valueOf(zNa));
            luckyMoneyVoiceTransLayout.setDisableTrans(zNa);
            this.M.setVisibility(0);
            this.F.setVisibility(0);
            this.K.setVisibility(0);
            this.N.setVisibility(0);
            this.I.setVisibility(8);
            this.f137781z.setVisibility(8);
            View view = this.f137759s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "initViewWithVoice", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "initViewWithVoice", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.M.setOnClickListener(onClickListener);
            this.E.setOnClickListener(onClickListener);
            this.U.setOnClickListener(onClickListener);
            this.N.setVoiceListener(this.f137780y2);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((ImageView) findViewById(R.id.j46)).getLayoutParams();
            layoutParams.topMargin = is4.a.b(getContext(), 26);
            findViewById(R.id.j46).setLayoutParams(layoutParams);
        } else {
            this.f137759s1.setOnClickListener(onClickListener);
            this.I.setOnClickListener(onClickListener);
            this.f137781z.setOnClickListener(onClickListener);
        }
        b7();
    }

    public final boolean W6() {
        com.tencent.mm.wallet_core.b.a().getClass();
        com.tencent.mm.wallet_core.b.a().getClass();
        Boolean bool = Boolean.TRUE;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "[isOpenKinda} isKindaEnable: %s\uff0cisKindaWalletLuckyMoneyNewYear: %s", bool, bool);
        return true;
    }

    public final boolean X6() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_wxpay_default_close_keyword, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "clicfg_android_wxpay_default_close_keyword %s", Boolean.valueOf(zNa));
        return zNa;
    }

    public final void Y6(int i16) {
        Z6(i16, 0L);
    }

    public final void Z6(int i16, long j16) {
        LuckyMoneyNewYearReportStruct luckyMoneyNewYearReportStruct = new LuckyMoneyNewYearReportStruct();
        luckyMoneyNewYearReportStruct.f55874h = luckyMoneyNewYearReportStruct.b("sessionid", this.f137738j2, true);
        luckyMoneyNewYearReportStruct.f55875i = luckyMoneyNewYearReportStruct.b("flistid", this.f137737i2, true);
        luckyMoneyNewYearReportStruct.f55873g = this.G1;
        luckyMoneyNewYearReportStruct.f55871e = 1L;
        luckyMoneyNewYearReportStruct.f55876j = 1;
        luckyMoneyNewYearReportStruct.f55870d = i16;
        luckyMoneyNewYearReportStruct.f55872f = j16;
        if (!this.Z.isChecked()) {
            luckyMoneyNewYearReportStruct.f55877k = -1;
        } else if (com.tencent.mm.sdk.platformtools.x8.L0(this.f137754q2)) {
            luckyMoneyNewYearReportStruct.f55877k = 0;
        } else {
            luckyMoneyNewYearReportStruct.f55877k = this.f137754q2.size();
        }
        luckyMoneyNewYearReportStruct.k();
    }

    public final void a7(int i16) {
        HbSessionReportStruct hbSessionReportStruct = new HbSessionReportStruct();
        this.T1 = hbSessionReportStruct;
        hbSessionReportStruct.f55580d = i16;
        hbSessionReportStruct.f55581e = this.U1;
        hbSessionReportStruct.f55582f = this.W1;
        hbSessionReportStruct.f55583g = this.X1;
        hbSessionReportStruct.f55584h = this.Y1;
        hbSessionReportStruct.f55587k = this.Z1;
        hbSessionReportStruct.f55585i = this.f137727a2;
        IEmojiInfo iEmojiInfo = this.Q1;
        hbSessionReportStruct.f55586j = hbSessionReportStruct.b("EmoticonMd5", iEmojiInfo == null ? "" : iEmojiInfo.getMd5(), true);
        this.T1.k();
    }

    public final void b7() {
        int iB;
        int iB2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "setBackgroundContainerSize", null);
        Point pointB = com.tencent.mm.ui.nk.b(getContext());
        int i16 = pointB.x;
        int i17 = pointB.y;
        int iH = com.tencent.mm.ui.nk.h(getContext());
        int iC = com.tencent.mm.ui.nk.c(getContext());
        int iB3 = is4.a.b(getContext(), com.tencent.mapsdk.internal.km.f31538e);
        int iB4 = is4.a.b(getContext(), 560);
        ViewGroup.LayoutParams layoutParams = this.f137736i.getLayoutParams();
        float f16 = js4.e.f284028g;
        float fB = is4.a.b(getContext(), 48);
        if (f16 > 1.0f) {
            fB /= f16;
        }
        if (this.f137730d2) {
            iB = is4.a.b(getContext(), 40);
            iB2 = is4.a.b(getContext(), 102);
        } else {
            iB = is4.a.b(getContext(), 40);
            iB2 = is4.a.b(getContext(), 40);
        }
        int i18 = iB + iB2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "screenWidth\uff1a%s containerRealWidth:%s minPadding:%s Density:%s", Integer.valueOf(i16), Integer.valueOf(iB3), Float.valueOf(fB), Float.valueOf(is4.a.g(getContext())));
        float f17 = i16;
        if (f17 <= iB3 + fB) {
            int i19 = (int) (f17 - fB);
            layoutParams.width = i19;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "need adjust width to %s", Integer.valueOf(i19));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "screenHeight\uff1a%s  statusAndBottomHeight:%s containerRealHeight:%s buttonHeight:%s", Integer.valueOf(i17), Integer.valueOf(iH + iC), Integer.valueOf(iB4), Integer.valueOf(i18));
        int i26 = (i17 - iH) - iC;
        if (i26 < iB4 + i18) {
            if (this.f137730d2) {
                int iB5 = i26 - (is4.a.b(getContext(), 40) + is4.a.b(getContext(), 80));
                int i27 = iB4 - iB5;
                if (i27 > 0) {
                    layoutParams.height = iB5;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "need adjust height to %s, diff:%s", Integer.valueOf(iB5), Integer.valueOf(i27));
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.E.getLayoutParams();
                layoutParams2.bottomMargin = is4.a.b(getContext(), 0);
                if (i27 > is4.a.b(getContext(), 24)) {
                    layoutParams2.topMargin = is4.a.b(getContext(), 0);
                    this.E.setLayoutParams(layoutParams2);
                }
                int iB6 = is4.a.b(getContext(), 64) - i27;
                if (iB6 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "needTop:%s", Integer.valueOf(iB6));
                    layoutParams2.topMargin = iB6;
                    this.E.setLayoutParams(layoutParams2);
                }
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.M.getLayoutParams();
                layoutParams3.topMargin = is4.a.b(getContext(), 16);
                this.M.setLayoutParams(layoutParams3);
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ((ImageView) findViewById(R.id.j46)).getLayoutParams();
                layoutParams4.topMargin = is4.a.b(getContext(), 16);
                ((ImageView) findViewById(R.id.j46)).setLayoutParams(layoutParams4);
            } else {
                int i28 = i26 - i18;
                layoutParams.height = i28;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "need adjust height to %s", Integer.valueOf(i28));
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.E.getLayoutParams();
                layoutParams5.bottomMargin = is4.a.b(getContext(), 0);
                layoutParams5.topMargin = is4.a.b(getContext(), 8);
                this.E.setLayoutParams(layoutParams5);
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.I.getLayoutParams();
                layoutParams6.bottomMargin = is4.a.b(getContext(), 16);
                this.I.setLayoutParams(layoutParams6);
                LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) ((ImageView) findViewById(R.id.j46)).getLayoutParams();
                layoutParams7.topMargin = is4.a.b(getContext(), 24);
                ((ImageView) findViewById(R.id.j46)).setLayoutParams(layoutParams7);
            }
        }
        this.f137736i.setLayoutParams(layoutParams);
    }

    public final void c7(String str) {
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(str);
        this.Q1 = iEmojiInfoAa;
        if (iEmojiInfoAa == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNewYearSendUIV2", "mEmojiInfo is null", null);
            return;
        }
        com.tencent.mm.feature.emoji.api.j6 j6Var = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
        IEmojiInfo iEmojiInfo = this.Q1;
        ((com.tencent.mm.feature.emoji.z1) j6Var).getClass();
        if (ru1.m.j(iEmojiInfo)) {
            this.f137752q.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else if (this.Q1.k()) {
            this.f137752q.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        } else {
            this.f137752q.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        this.f137752q.setEmojiInfo(this.Q1);
        U6(1);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_NEW_YEAR_LAST_SEND_EMOJI_MD5_NEW_STRING, str);
    }

    public final void d7() {
        HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
        this.S1 = hBReportNewStruct;
        hBReportNewStruct.f55579d = 10L;
        hBReportNewStruct.k();
        this.V1 = 2;
        this.N1.show();
        int i16 = ChatFooterPanel.f179466e;
        int i17 = this.I1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 1) {
            this.M1.setHBScene(4);
        } else {
            this.M1.setHBScene(1);
        }
        h23.j.c("", this.O1, this.M1, 0, new xg(this));
    }

    public final void e7() {
        Dialog dialog = this.A1;
        if (dialog == null) {
            this.A1 = com.tencent.mm.wallet_core.ui.b2.h(getContext(), true, new dh(this));
        } else {
            if (dialog.isShowing()) {
                return;
            }
            this.A1.show();
        }
    }

    public final void f7(boolean z16) {
        if (this.f137733g2 == null || !this.f137732f2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "stopVoicePlay but no need", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "stopVoicePlay", null);
        this.f137757r2 = 0;
        if (z16) {
            com.tencent.mm.plugin.luckymoney.model.r4.n(this.W);
        }
        ((dw0.e0) this.f137733g2).stop();
        this.f137732f2 = false;
        long j16 = this.f137751p2;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        this.f137751p2 = 0L;
        Z6(16, jCurrentTimeMillis);
        this.T.a();
    }

    public final void g7(boolean z16) {
        this.I.setClickable(z16);
        if (z16) {
            if (this.I.getBackground() != null && this.I.getBackground().mutate() != null) {
                this.I.getBackground().mutate().setAlpha(255);
            }
            this.I.setTextColor(getResources().getColor(R.color.xh));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.but;
    }

    public void h7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "ljd:updateView", null);
        LinkedList linkedList = this.K1;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "ljd:year mess list is not valid!", null);
            if (!this.f137730d2) {
                this.f137781z.setVisibility(8);
                this.S.setVisibility(8);
            }
            this.Q.setVisibility(8);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "ljd:year mess list is valid!", null);
            if (!this.f137730d2) {
                this.f137781z.setVisibility(0);
                this.Q.setVisibility(8);
                this.S.setVisibility(8);
            }
        }
        this.H.setTextSize(1, 17.0f);
        this.f137777y.setTextSize(1, 15.0f);
        this.G.c(getResources().getDimensionPixelOffset(R.dimen.a58), getResources().getDimensionPixelOffset(R.dimen.a56));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.G.getLayoutParams();
        layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.a50);
        this.G.setLayoutParams(layoutParams);
        this.G.invalidate();
        if (this.f137730d2) {
            int i16 = this.f137760s2;
            if (i16 == 1) {
                this.Q.setVisibility(0);
                this.R.a();
                this.f137757r2 = 0;
                this.T.f(false);
                this.M.setVisibility(0);
                this.F.setVisibility(0);
                this.N.setVisibility(0);
                this.E.setVisibility(0);
                View view = this.A;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.K.setVisibility(0);
                this.L.setVisibility(8);
                this.U.setVisibility(8);
                this.Y.setVisibility(8);
                if (!X6()) {
                    this.Z.setChecked(true);
                    this.S.setVisibility(0);
                }
                i7(true, this.M);
                i7(true, this.P);
                this.A.postDelayed(new bh(this), 300L);
            } else if (i16 == 2) {
                this.Q.setVisibility(8);
                this.R.b(false);
                com.tencent.mm.plugin.luckymoney.model.r4.k(this.E, 8);
                com.tencent.mm.plugin.luckymoney.model.r4.k(this.A, 8);
                com.tencent.mm.plugin.luckymoney.model.r4.k(this.K, 8);
                i7(false, this.M);
                i7(false, this.P);
            } else if (i16 == 3) {
                this.Q.setVisibility(8);
                this.R.b(false);
                com.tencent.mm.plugin.luckymoney.model.r4.k(this.U, 0);
                com.tencent.mm.plugin.luckymoney.model.r4.k(this.E, 0);
                com.tencent.mm.plugin.luckymoney.model.r4.k(this.A, 0);
                this.N.setVisibility(8);
                this.L.setVisibility(8);
                this.K.setVisibility(8);
                i7(true, this.M);
                i7(true, this.P);
                ViewGroup.LayoutParams layoutParams2 = this.U.getLayoutParams();
                if (this.N.getF138957r() > 5000) {
                    this.V.setImageResource(R.drawable.a5g);
                    layoutParams2.width = is4.a.b(this, 182);
                } else {
                    this.V.setImageResource(R.drawable.a5h);
                    layoutParams2.width = is4.a.b(this, 120);
                }
                this.U.setLayoutParams(layoutParams2);
                this.X.setText((this.N.getF138957r() / 1000) + "\"");
            }
        } else {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f137781z.getLayoutParams();
            layoutParams3.topMargin = getResources().getDimensionPixelOffset(R.dimen.a53);
            this.f137781z.setLayoutParams(layoutParams3);
            this.f137781z.invalidate();
        }
        b7();
    }

    public final void i7(boolean z16, View view) {
        view.setClickable(z16);
        if (view instanceof Button) {
            view.setEnabled(z16);
            return;
        }
        if (z16) {
            if (view.getBackground() != null && view.getBackground().mutate() != null) {
                view.getBackground().mutate().setAlpha(255);
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "updateViewState", "(ZLandroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "updateViewState", "(ZLandroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        if (view.getBackground() != null && view.getBackground().mutate() != null) {
            view.getBackground().mutate().setAlpha(128);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(0.5f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "updateViewState", "(ZLandroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2", "updateViewState", "(ZLandroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setActionbarColor(-839716110);
        setContentViewVisibility(8);
        this.f137734h = findViewById(R.id.j44);
        if (com.tencent.mm.ui.oj.C()) {
            this.f137734h.setBackgroundResource(R.color.BW_0_Alpha_0_8);
            setActionbarColor(getResources().getColor(R.color.BW_0_Alpha_0_8));
            setNavigationbarColor(getResources().getColor(R.color.BW_0_Alpha_0_8));
        } else {
            this.f137734h.setBackgroundColor(-839716110);
            setActionbarColor(-839716110);
            setNavigationbarColor(-839716110);
        }
        this.Q = (FrameLayout) findViewById(R.id.r3w);
        this.S = (FrameLayout) findViewById(R.id.r3k);
        this.R = new h23.h(this, this.Q);
        this.T = new h23.e(this, this.S);
        this.f137736i = findViewById(R.id.j4q);
        this.f137777y = (TextView) findViewById(R.id.iy4);
        this.G = (LuckyMoneyAutoScrollView) findViewById(R.id.j3c);
        this.E = (LinearLayout) findViewById(R.id.j4b);
        this.F = (ImageView) findViewById(R.id.j4c);
        this.H = (TextView) findViewById(R.id.j4a);
        this.I = (Button) findViewById(R.id.j43);
        this.f137726J = (RelativeLayout) findViewById(R.id.j48);
        this.K = (TextView) findViewById(R.id.j49);
        this.L = (TextView) findViewById(R.id.j47);
        this.M = (Button) findViewById(R.id.j4_);
        this.N = (LuckyMoneyVoiceTransLayout) findViewById(R.id.j7c);
        this.U = (RelativeLayout) findViewById(R.id.r3p);
        this.V = (ImageView) findViewById(R.id.r3o);
        this.W = (ImageView) findViewById(R.id.r3n);
        this.X = (TextView) findViewById(R.id.r3q);
        ImageView imageView = (ImageView) findViewById(R.id.j46);
        this.P = imageView;
        View.OnClickListener onClickListener = this.f137783z2;
        imageView.setOnClickListener(onClickListener);
        this.f137742m = (ImageView) findViewById(R.id.j3p);
        this.f137744n = findViewById(R.id.j3n);
        this.f137746o = (TextView) findViewById(R.id.j3o);
        ((ImageView) findViewById(R.id.j3g)).setOnClickListener(onClickListener);
        ((TextView) findViewById(R.id.j3o)).setOnClickListener(onClickListener);
        this.f137748p = findViewById(R.id.j3m);
        this.f137752q = (BaseEmojiView) findViewById(R.id.j3f);
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) findViewById(R.id.j3h);
        this.f137755r = roundCornerRelativeLayout;
        roundCornerRelativeLayout.setRadius(is4.a.b(getContext(), 16));
        this.f137758s = findViewById(R.id.j3i);
        this.f137752q.setOnClickListener(onClickListener);
        View viewFindViewById = findViewById(R.id.j3l);
        this.f137764u = viewFindViewById;
        viewFindViewById.setOnClickListener(onClickListener);
        this.f137761t = (ImageView) findViewById(R.id.j3j);
        TextView textView = (TextView) findViewById(R.id.j41);
        this.f137767v = textView;
        textView.setOnClickListener(onClickListener);
        this.f137770w = (LinearLayout) findViewById(R.id.j3e);
        this.f137773x = (MMAnimateView) findViewById(R.id.im5);
        this.f137781z = (LinearLayout) findViewById(R.id.j40);
        View viewFindViewById2 = findViewById(R.id.iy0);
        this.A = viewFindViewById2;
        viewFindViewById2.setOnClickListener(onClickListener);
        this.N1 = new b(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.buc, (ViewGroup) null);
        this.P1 = viewInflate;
        this.N1.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.P1.findViewById(R.id.j0q).setOnClickListener(new ph(this));
        this.N1.f138091f = new sh(this);
        this.O1 = (ViewGroup) this.P1.findViewById(R.id.j0s);
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        this.M1 = chatFooterPanelAa;
        chatFooterPanelAa.setTalkerName(this.f137775x1);
        h23.j.b(this.M1);
        this.B = (LinearLayout) findViewById(R.id.j3q);
        this.C = (TextView) findViewById(R.id.j22);
        this.D = (TextView) findViewById(R.id.j21);
        if (this.f137729c2) {
            this.B.setVisibility(4);
            this.f137736i.setBackgroundResource(R.drawable.c_n);
            this.C.setVisibility(0);
            this.D.setVisibility(4);
            this.f137777y.setVisibility(8);
        }
        this.Y = (LinearLayout) findViewById(R.id.r3u);
        this.Z = (CheckBox) findViewById(R.id.r3s);
        this.f137749p0 = (TextView) findViewById(R.id.r3t);
        this.f137774x0 = (TextView) findViewById(R.id.r3v);
        this.Z.setClickable(false);
        this.Y.setOnClickListener(new th(this, true, 310L));
        int i16 = X6() ? 80 : 68;
        this.T.f258478p = i16 + 20;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.U.getLayoutParams();
        layoutParams.bottomMargin = is4.a.b(this, i16);
        this.U.setLayoutParams(layoutParams);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.r3r);
        this.f137762t1 = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.f137762t1.setRepeatCount(0);
        this.f137762t1.setScaleMode(3);
        this.f137778y0 = findViewById(R.id.j3w);
        this.f137759s1 = findViewById(R.id.j3v);
        MMPAGView mMPAGView2 = (MMPAGView) findViewById(R.id.j3t);
        this.f137740l1 = mMPAGView2;
        if (mMPAGView2 != null) {
            mMPAGView2.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        MMPAGView mMPAGView3 = (MMPAGView) findViewById(R.id.j3x);
        this.f137750p1 = mMPAGView3;
        if (mMPAGView3 != null) {
            mMPAGView3.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        nh nhVar = new nh(this);
        this.f137753q1 = nhVar;
        this.f137756r1 = new oh(this);
        this.f137740l1.a(nhVar);
        this.f137740l1.setRepeatCount(1);
        this.f137740l1.setScaleMode(3);
        this.f137750p1.setRepeatCount(1);
        this.f137750p1.setScaleMode(3);
        V6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        RealnameGuideHelper realnameGuideHelper;
        boolean z16 = false;
        if (i16 != 1) {
            if (i16 == 5) {
                if (intent == null || !intent.hasExtra("result_data")) {
                    return;
                }
                Bundle bundleExtra = intent.getBundleExtra("result_data");
                if (bundleExtra == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "onActivityResult REQUEST_CODE_H5_PAY bundle is null", null);
                    return;
                }
                int iO = com.tencent.mm.sdk.platformtools.x8.O(bundleExtra.getString("payState", "2"), 0);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "onActivityResult REQUEST_CODE_H5_PAY payState is " + iO, null);
                if (iO == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 15, 3, 0, 1, 2);
                    finish();
                    return;
                }
                return;
            }
            if (i16 != 1111) {
                return;
            }
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "go emoji capture failed!", null);
                return;
            }
            if (intent != null) {
                this.f137728b2 = intent.getLongExtra("key_enter_time", 0L);
            }
            if (com.tencent.mm.sdk.platformtools.x8.B0(this.f137728b2, 0L)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "mTimeEnter == 0L go emoji capture failed!", null);
                return;
            }
            U6(3);
            g7(false);
            kq.e eVar = kq.e.f293510a;
            long j16 = this.f137728b2;
            kq.a callback = this.C2;
            kotlin.jvm.internal.o.g(callback, "callback");
            ah0.v.V(new kq.c(j16, callback));
            return;
        }
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "do pay success!", null);
            Y6(19);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 15, 3, 0, 1, 2);
            if (this.f137739k2 != 3 || com.tencent.mm.sdk.platformtools.x8.K0(this.f137741l2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "no rename voice. cdnUploadState:%s cdnAesKey:%s", Integer.valueOf(this.f137739k2), this.f137741l2);
            } else {
                this.f137731e2 = com.tencent.mm.plugin.luckymoney.model.r4.h(this.f137731e2, this.f137741l2);
            }
            if (intent != null && intent.hasExtra("key_realname_guide_helper") && (realnameGuideHelper = (RealnameGuideHelper) intent.getParcelableExtra("key_realname_guide_helper")) != null) {
                z16 = !realnameGuideHelper.a(this, null, new lh(this), null);
            }
            P6();
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(this.f137782z1, "msg", null);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "LuckyMoneyNewYearSendUIV2 onActivityResult values is null", null);
                finish();
                return;
            }
            if (j13.m.ma().ya().a((String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid"))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "sendLocalMsg() for hb! mMsgXml:%s", this.f137782z1);
                com.tencent.mm.plugin.luckymoney.model.z4.C(this.f137782z1, this.f137775x1, 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "it is a duplicate msg", null);
            }
            if (!z16) {
                finish();
            }
            HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
            this.S1 = hBReportNewStruct;
            int i18 = this.U1;
            if (i18 == 1) {
                hBReportNewStruct.f55579d = 8L;
            } else if (i18 == 2) {
                hBReportNewStruct.f55579d = 6L;
            } else if (i18 == 3) {
                hBReportNewStruct.f55579d = 7L;
            } else if (i18 == 4) {
                hBReportNewStruct.f55579d = 14L;
            }
            hBReportNewStruct.k();
            a7(1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "do pay cancel or failed!", null);
        }
        Q6(i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        a7(2);
        finish();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "lucky send ui create", null);
        this.f137775x1 = getIntent().getStringExtra("key_username");
        this.f137779y1 = getIntent().getIntExtra("key_way", 0);
        this.B1 = getIntent().getIntExtra("pay_channel", -1);
        W6();
        this.B1 = 11;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137775x1)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNewYearSendUIV2", "name null finish", null);
            finish();
        }
        this.f137729c2 = com.tencent.mm.plugin.luckymoney.model.z4.s();
        initView();
        if (this.f137729c2) {
            doSceneProgress(new a23.f());
        } else {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.k5(8, "v1.0", ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0)).intValue()));
        }
        Y6(1);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onDestroy", null);
        Dialog dialog = this.A1;
        if (dialog != null && dialog.isShowing()) {
            this.A1.dismiss();
        }
        if (this.M1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "commentfooter release", null);
            this.M1.h();
            this.M1.getClass();
            this.M1.a();
        }
        MMAnimateView mMAnimateView = this.f137773x;
        if (mMAnimateView != null) {
            mMAnimateView.pause();
            this.f137773x.y();
        }
        if (this.R != null) {
            this.Q.setVisibility(8);
            this.R.b(false);
        }
        h23.e eVar = this.T;
        if (eVar != null) {
            eVar.f(false);
        }
        f7(false);
        com.tencent.mm.plugin.luckymoney.model.r4.o(this.f137740l1, this.f137753q1, this.f137756r1);
        com.tencent.mm.plugin.luckymoney.model.r4.o(this.f137750p1, this.f137753q1, this.f137756r1);
        com.tencent.mm.plugin.luckymoney.model.r4.o(this.f137762t1, null, null);
        kq.e.f293510a.b(this.f137728b2, this.C2);
        this.f137763t2.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rd5.u0 u0Var = rd5.t0.f344539d;
        uh uhVar = new uh(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(uhVar, 300L, false);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.k5) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.plugin.luckymoney.model.k5 k5Var = (com.tencent.mm.plugin.luckymoney.model.k5) n1Var;
                this.G1 = k5Var.f136744m;
                this.E1 = k5Var.f136742h;
                this.I1 = k5Var.f136757z;
                this.J1 = k5Var.A;
                this.f137738j2 = k5Var.f136750s;
                this.K1 = k5Var.D;
                this.f137765u1 = k5Var.E;
                this.f137768v1 = k5Var.F;
                boolean z16 = k5Var.G;
                this.f137730d2 = z16;
                if (z16) {
                    this.Q.setVisibility(0);
                    if (this.Z.isChecked()) {
                        this.S.setVisibility(0);
                    }
                    this.T.b();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "enableSelfIe:%s enableYearVoice:%s", Integer.valueOf(this.I1), Boolean.valueOf(this.f137730d2));
                V6();
                S6();
                h7();
                T6();
                setContentViewVisibility(0);
                com.tencent.mm.plugin.luckymoney.model.r4.g(this.f137736i, null);
                return true;
            }
            finish();
        } else if (n1Var instanceof a23.f) {
            if (i16 == 0 && i17 == 0) {
                a23.f fVar = (a23.f) n1Var;
                int i18 = fVar.f805p;
                if (i18 == 1) {
                    this.G1 = fVar.f802m;
                    this.E1 = fVar.f803n;
                    this.K1 = fVar.f806q;
                    S6();
                    T6();
                    h7();
                    setContentViewVisibility(0);
                    com.tencent.mm.plugin.luckymoney.model.r4.g(this.f137736i, null);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "hk sceneSwitch is %d", Integer.valueOf(i18));
                finish();
            } else {
                finish();
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.m5) {
            Dialog dialog = this.A1;
            if (dialog != null && dialog.isShowing()) {
                this.A1.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                String str2 = ((com.tencent.mm.plugin.luckymoney.model.m5) n1Var).f136798h;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "payUrl is null", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "payUrl is not null", null);
                    com.tencent.mm.wallet_core.ui.r1.Z(getContext(), str2, false, 5);
                }
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.u5) {
            Dialog dialog2 = this.A1;
            if (dialog2 != null && dialog2.isShowing()) {
                W6();
            }
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "send hb success!", null);
                com.tencent.mm.plugin.luckymoney.model.u5 u5Var = (com.tencent.mm.plugin.luckymoney.model.u5) n1Var;
                this.f137782z1 = u5Var.f136938m;
                PayInfo payInfo = new PayInfo();
                payInfo.f181654m = u5Var.f136937i;
                payInfo.f181651g = this.B1;
                W6();
                payInfo.f181649e = 78;
                ((mq4.p) bv4.n0.c(mq4.p.class)).startSNSPay(this, payInfo);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "send hb failed!", null);
        } else {
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.x5) {
                Dialog dialog3 = this.A1;
                if (dialog3 != null && dialog3.isShowing()) {
                    W6();
                }
                if (i16 != 0 || i17 != 0) {
                    if (i17 == 268502454) {
                        tw4.e1.s(this, str, "", new jh(this, n1Var));
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUIV2", "send hb failed!", null);
                    this.D2 = 2;
                    if (TextUtils.isEmpty(str)) {
                        str = getString(R.string.l0g);
                    }
                    setContentViewVisibility(4);
                    tw4.e1.F(this, str, null, false, new kh(this, this));
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "send hb success!", null);
                com.tencent.mm.plugin.luckymoney.model.x5 x5Var = (com.tencent.mm.plugin.luckymoney.model.x5) n1Var;
                this.f137782z1 = x5Var.f136987m;
                this.f137737i2 = x5Var.f136985h;
                if (x5Var.isJumpRemind()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onSceneEnd() NetScenePrepareNewYearLuckyMoney show JumpRemind Alert", null);
                    x5Var.f136535f.h(this, new ih(this));
                    return true;
                }
                PayInfo payInfo2 = new PayInfo();
                payInfo2.f181654m = x5Var.f136986i;
                payInfo2.f181651g = this.B1;
                W6();
                payInfo2.f181649e = 78;
                ((mq4.p) bv4.n0.c(mq4.p.class)).startSNSPay(this, payInfo2);
                return true;
            }
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.q5) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "onStop", null);
        f7(true);
    }
}
