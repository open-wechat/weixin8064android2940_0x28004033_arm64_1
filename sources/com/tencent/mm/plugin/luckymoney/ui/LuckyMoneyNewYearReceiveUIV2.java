package com.tencent.mm.plugin.luckymoney.ui;

import android.graphics.Point;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.WxPayLuckMoneyNewYearDownloadPAGResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.LuckyMoneyNewYearReportStruct;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.view.MMPAGView;
import dl.b30;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes10.dex */
public class LuckyMoneyNewYearReceiveUIV2 extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int S1 = 0;
    public TextView A;
    public long A1;
    public boolean B1;
    public ImageView C;
    public long C1;
    public ImageView D;
    public String D1;
    public View E;
    public int E1;
    public ImageView F;
    public int F1;
    public View G;
    public int G1;
    public BaseEmojiView H;
    public boolean H1;
    public View I1;

    /* renamed from: J, reason: collision with root package name */
    public String f137658J;
    public boolean J1;
    public boolean K1;
    public com.tencent.mm.storage.i8 L;
    public com.tencent.mm.plugin.luckymoney.model.y5 L1;
    public int M;
    public final IListener M1;
    public boolean N;
    public final com.tencent.mm.feature.emoji.api.q5 N1;
    public final wk.e O1;
    public long P;
    public final wk.f P1;
    public IEmojiInfo Q;
    public final hu0.m0 Q1;
    public String R;
    public final View.OnClickListener R1;
    public View S;
    public MMPAGView T;
    public s65.v1 U;
    public s65.v1 V;
    public com.tencent.mm.plugin.luckymoney.model.f4 W;
    public View X;
    public View Y;
    public TextView Z;

    /* renamed from: h, reason: collision with root package name */
    public String f137659h;

    /* renamed from: i, reason: collision with root package name */
    public View f137660i;

    /* renamed from: l1, reason: collision with root package name */
    public ImageView f137661l1;

    /* renamed from: m, reason: collision with root package name */
    public View f137662m;

    /* renamed from: n, reason: collision with root package name */
    public LuckyMoneyAutoScrollView f137663n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f137664o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f137665p;

    /* renamed from: p0, reason: collision with root package name */
    public CdnImageView f137666p0;

    /* renamed from: p1, reason: collision with root package name */
    public TextView f137667p1;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f137668q;

    /* renamed from: q1, reason: collision with root package name */
    public FrameLayout f137669q1;

    /* renamed from: r, reason: collision with root package name */
    public TextView f137670r;

    /* renamed from: r1, reason: collision with root package name */
    public h23.e f137671r1;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f137672s;

    /* renamed from: s1, reason: collision with root package name */
    public List f137673s1;

    /* renamed from: t, reason: collision with root package name */
    public TextView f137674t;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f137675t1;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f137676u;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f137677u1;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f137678v;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f137679v1;

    /* renamed from: w, reason: collision with root package name */
    public LinearLayout f137680w;

    /* renamed from: w1, reason: collision with root package name */
    public wk.h f137681w1;

    /* renamed from: x, reason: collision with root package name */
    public MMAnimateView f137682x;

    /* renamed from: x0, reason: collision with root package name */
    public RelativeLayout f137683x0;

    /* renamed from: x1, reason: collision with root package name */
    public String f137684x1;

    /* renamed from: y, reason: collision with root package name */
    public TextView f137685y;

    /* renamed from: y0, reason: collision with root package name */
    public ImageView f137686y0;

    /* renamed from: y1, reason: collision with root package name */
    public String f137687y1;

    /* renamed from: z, reason: collision with root package name */
    public LinearLayout f137688z;

    /* renamed from: z1, reason: collision with root package name */
    public String f137689z1;
    public com.tencent.mm.ui.widget.dialog.r3 B = null;
    public int I = 0;
    public String K = "";

    public LuckyMoneyNewYearReceiveUIV2() {
        new com.tencent.mm.sdk.platformtools.q3();
        this.N = false;
        this.P = 0L;
        this.W = new com.tencent.mm.plugin.luckymoney.model.f4();
        this.f137673s1 = null;
        this.f137675t1 = false;
        this.f137677u1 = false;
        this.f137679v1 = false;
        this.f137684x1 = "";
        this.f137687y1 = "";
        this.f137689z1 = "";
        this.B1 = true;
        this.D1 = "";
        this.E1 = 2;
        this.F1 = 2;
        this.G1 = 1;
        this.H1 = false;
        this.J1 = false;
        this.K1 = false;
        this.M1 = new IListener<WxPayLuckMoneyNewYearDownloadPAGResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearReceiveUIV2.1
            {
                this.__eventId = -261846412;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WxPayLuckMoneyNewYearDownloadPAGResultEvent wxPayLuckMoneyNewYearDownloadPAGResultEvent = (WxPayLuckMoneyNewYearDownloadPAGResultEvent) iEvent;
                Boolean boolValueOf = Boolean.valueOf(wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g.f212368a);
                b30 b30Var = wxPayLuckMoneyNewYearDownloadPAGResultEvent.f52342g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "downloadPAGResultIListener downloadret\uff1a%s unfoldret:%s", boolValueOf, Boolean.valueOf(b30Var.f212369b));
                if (b30Var.f212368a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "downloadPAGResult succ", null);
                } else {
                    boolean z16 = b30Var.f212369b;
                    LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = LuckyMoneyNewYearReceiveUIV2.this;
                    if (z16 && com.tencent.mm.plugin.luckymoney.model.r4.a()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "zipPAGResult succ", null);
                        int i16 = LuckyMoneyNewYearReceiveUIV2.S1;
                        luckyMoneyNewYearReceiveUIV2.R6(1);
                        luckyMoneyNewYearReceiveUIV2.M1.dead();
                    } else {
                        int i17 = LuckyMoneyNewYearReceiveUIV2.S1;
                        luckyMoneyNewYearReceiveUIV2.R6(0);
                    }
                }
                return true;
            }
        };
        this.N1 = new pf(this);
        this.O1 = new rf(this);
        this.P1 = new tf(this);
        this.Q1 = new hu0.m0() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearReceiveUIV2$$a
            /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
            @Override // hu0.m0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void a(hu0.j1 r10) {
                /*
                    r9 = this;
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearReceiveUIV2 r0 = r9.f137690a
                    java.lang.String r1 = r0.f137684x1
                    dm.l r2 = r10.f264996d
                    if (r2 == 0) goto L12
                    java.lang.String r3 = r2.field_fullpath
                    boolean r3 = android.text.TextUtils.isEmpty(r3)
                    if (r3 != 0) goto L12
                    java.lang.String r1 = r2.field_fullpath
                L12:
                    hu0.i1 r2 = hu0.i1.f264967f
                    java.lang.String r3 = "MicroMsg.LuckyMoneyNewYearReceiveUIV2"
                    hu0.i1 r4 = r10.f264993a
                    if (r4 == r2) goto L2c
                    java.lang.String r2 = r0.f137684x1
                    int r5 = r10.f264995c
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                    java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r4, r5}
                    java.lang.String r5 = "voice download fullPath: %s, fileName:%s %s %s"
                    com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r2)
                L2c:
                    int r2 = r4.ordinal()
                    r4 = 0
                    if (r2 == 0) goto L80
                    r5 = 1
                    if (r2 == r5) goto L44
                    r10 = 2
                    if (r2 == r10) goto L88
                    r10 = 6
                    if (r2 == r10) goto L80
                    r10 = 7
                    if (r2 == r10) goto L80
                    r10 = 10
                    if (r2 == r10) goto L80
                    goto L88
                L44:
                    dm.g r10 = r10.f264998f
                    r2 = 4
                    if (r10 == 0) goto L75
                    long r5 = com.tencent.mm.vfs.w6.l(r1)
                    long r7 = r0.A1
                    int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r10 >= 0) goto L6c
                    java.lang.Long r10 = java.lang.Long.valueOf(r5)
                    long r4 = r0.A1
                    java.lang.Long r4 = java.lang.Long.valueOf(r4)
                    java.lang.Object[] r10 = new java.lang.Object[]{r10, r4}
                    java.lang.String r4 = "OnDownloadCallbackSuccess, but realLength:%s < voiceFileLength:%s, need to delete"
                    com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r10)
                    r0.G1 = r2
                    com.tencent.mm.vfs.w6.h(r1)
                    goto L88
                L6c:
                    java.lang.String r10 = "OnDownloadCallbackSuccess"
                    com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
                    r10 = 3
                    r0.G1 = r10
                    goto L88
                L75:
                    java.lang.String r10 = "OnDownloadCallbackSuccess, but getSceneResult is null"
                    com.tencent.mm.sdk.platformtools.m2.e(r3, r10, r4)
                    r0.G1 = r2
                    r0.Q6(r1)
                    goto L88
                L80:
                    java.lang.String r10 = "cdn download error"
                    com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
                    r0.Q6(r1)
                L88:
                    android.view.View r10 = r0.f137660i
                    if (r10 == 0) goto L94
                    com.tencent.mm.plugin.luckymoney.ui.uf r1 = new com.tencent.mm.plugin.luckymoney.ui.uf
                    r1.<init>(r0)
                    r10.post(r1)
                L94:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearReceiveUIV2$$a.a(hu0.j1):void");
            }
        };
        this.R1 = new vf(this);
    }

    public static void M6(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        luckyMoneyNewYearReceiveUIV2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "voicePlayer startPlay", null);
        luckyMoneyNewYearReceiveUIV2.f137679v1 = true;
        luckyMoneyNewYearReceiveUIV2.H1 = false;
        luckyMoneyNewYearReceiveUIV2.f137677u1 = true;
        ImageView imageView = luckyMoneyNewYearReceiveUIV2.f137661l1;
        String str = com.tencent.mm.plugin.luckymoney.model.r4.f136857a;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.amt);
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
            if (animationDrawable != null) {
                animationDrawable.start();
            }
        }
        ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).getClass();
        dw0.e0 e0Var = new dw0.e0(luckyMoneyNewYearReceiveUIV2, 1.0f);
        luckyMoneyNewYearReceiveUIV2.f137681w1 = e0Var;
        e0Var.f216582e = luckyMoneyNewYearReceiveUIV2.O1;
        e0Var.f216583f = luckyMoneyNewYearReceiveUIV2.P1;
        e0Var.H(luckyMoneyNewYearReceiveUIV2.f137684x1, true, 0, true);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        luckyMoneyNewYearReceiveUIV2.C1 = System.currentTimeMillis();
        luckyMoneyNewYearReceiveUIV2.U6(14);
        List list = luckyMoneyNewYearReceiveUIV2.f137673s1;
        if (list != null && list.size() > 0) {
            luckyMoneyNewYearReceiveUIV2.f137671r1.f(false);
            h23.e eVar = luckyMoneyNewYearReceiveUIV2.f137671r1;
            String str2 = luckyMoneyNewYearReceiveUIV2.f137659h;
            eVar.getClass();
            kotlin.jvm.internal.o.g(str2, "<set-?>");
            eVar.f258474l = str2;
            h23.e eVar2 = luckyMoneyNewYearReceiveUIV2.f137671r1;
            String str3 = luckyMoneyNewYearReceiveUIV2.D1;
            eVar2.getClass();
            kotlin.jvm.internal.o.g(str3, "<set-?>");
            eVar2.f258475m = str3;
            h23.e eVar3 = luckyMoneyNewYearReceiveUIV2.f137671r1;
            eVar3.f258476n = luckyMoneyNewYearReceiveUIV2.E1;
            eVar3.f258477o = luckyMoneyNewYearReceiveUIV2.F1;
            eVar3.c(luckyMoneyNewYearReceiveUIV2.f137673s1);
        }
        if (luckyMoneyNewYearReceiveUIV2.getStreamVolume(3) <= 0) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            wf wfVar = new wf(luckyMoneyNewYearReceiveUIV2);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(wfVar, 2000L, false);
        }
    }

    public static void N6(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        luckyMoneyNewYearReceiveUIV2.f137685y.setVisibility(8);
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(luckyMoneyNewYearReceiveUIV2.K);
        luckyMoneyNewYearReceiveUIV2.Q = iEmojiInfoAa;
        if (iEmojiInfoAa == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "showExpression() mEmojiInfo == null ", null);
            return;
        }
        if (com.tencent.mm.vfs.w6.l(((EmojiInfo) iEmojiInfoAa).X0()) <= 0 && !luckyMoneyNewYearReceiveUIV2.Q.k() && !luckyMoneyNewYearReceiveUIV2.Q.N1()) {
            luckyMoneyNewYearReceiveUIV2.H.setVisibility(8);
            luckyMoneyNewYearReceiveUIV2.f137680w.setVisibility(0);
            luckyMoneyNewYearReceiveUIV2.f137682x.setImageResource(R.raw.lucky_money_newyear_creat_loading);
            ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(luckyMoneyNewYearReceiveUIV2.N1);
            ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ca(luckyMoneyNewYearReceiveUIV2.Q);
            return;
        }
        luckyMoneyNewYearReceiveUIV2.H.setVisibility(0);
        com.tencent.mm.feature.emoji.api.j6 j6Var = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
        IEmojiInfo iEmojiInfo = luckyMoneyNewYearReceiveUIV2.Q;
        ((com.tencent.mm.feature.emoji.z1) j6Var).getClass();
        if (ru1.m.j(iEmojiInfo)) {
            luckyMoneyNewYearReceiveUIV2.H.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else if (luckyMoneyNewYearReceiveUIV2.Q.k()) {
            luckyMoneyNewYearReceiveUIV2.H.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        } else {
            luckyMoneyNewYearReceiveUIV2.H.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        luckyMoneyNewYearReceiveUIV2.H.setEmojiInfo(luckyMoneyNewYearReceiveUIV2.Q);
    }

    public final void O6(int i16) {
        StringBuilder sb6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "dealMessageInfo() localReceiveStatus:%s newStatus:%s", Integer.valueOf(this.M), Integer.valueOf(i16));
        if (i16 == 0) {
            this.E1 = 2;
        } else if (i16 == 1) {
            this.E1 = 4;
        } else if (i16 == 2) {
            this.E1 = 3;
        }
        com.tencent.mm.storage.i8 i8Var = this.L;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "dealMessageInfo() mEmojiInfo == null", null);
            return;
        }
        int i17 = this.M;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == i16) {
            return;
        }
        if (i17 == 2) {
            return;
        }
        try {
            StringBuilder sb7 = new StringBuilder(i8Var.j());
            StringBuilder sb8 = new StringBuilder();
            int iIndexOf = sb7.indexOf("<localreceivestatus>");
            if (iIndexOf <= 0 || iIndexOf >= sb7.length()) {
                int iIndexOf2 = sb7.indexOf("<emoji>");
                if (iIndexOf2 <= 0 || iIndexOf2 >= sb7.length()) {
                    int iIndexOf3 = sb7.indexOf("<wcpayinfo>");
                    sb8.append("<emoji><localreceivestatus>");
                    sb8.append(i16);
                    sb8.append("</localreceivestatus></emoji>");
                    StringBuilder sb9 = new StringBuilder(sb7.substring(0, iIndexOf3));
                    String strTrim = sb7.substring(iIndexOf3).trim();
                    sb9.append((CharSequence) sb8);
                    sb9.append(strTrim);
                    sb6 = sb9;
                } else {
                    sb8.append("<localreceivestatus>");
                    sb8.append(i16);
                    sb8.append("</localreceivestatus>");
                    int i18 = iIndexOf2 + 7;
                    sb6 = new StringBuilder(sb7.substring(0, i18));
                    String strTrim2 = sb7.substring(i18).trim();
                    sb6.append((CharSequence) sb8);
                    sb6.append(strTrim2);
                }
            } else {
                sb6 = new StringBuilder(sb7.substring(0, iIndexOf + 20));
                String strSubstring = sb7.substring(iIndexOf + 21);
                sb6.append(i16);
                sb6.append(strSubstring);
            }
            this.L.g1(sb6.toString());
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(this.L.getMsgId(), this.L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "dealMessageInfo() success msgXml:%s", sb6);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "dealMessageInfo() Exception:%s", e16.getMessage());
        }
    }

    public final void P6(int i16, int i17, String str, String str2, String str3) {
        this.J1 = true;
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.s5(i16, i17, str, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.m(), getIntent().getStringExtra("key_username"), "v1.0", str3), false);
    }

    public final void Q6(String str) {
        long jL = com.tencent.mm.vfs.w6.l(str);
        if (jL >= this.A1) {
            this.G1 = 3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "cdn download finish, file is exists", null);
        } else {
            this.G1 = 4;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "cdn download finish, and realLength:%s < voiceFileLength:%s, need to delete", Long.valueOf(jL), Long.valueOf(this.A1));
            com.tencent.mm.vfs.w6.h(str);
        }
    }

    public final void R6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "exchangeExpressionState() state:%s", Integer.valueOf(i16));
        ((rd5.t0) rd5.t0.f344539d).B(new lf(this, i16));
    }

    public final void S6() {
        View view = this.S;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "hideAllPAGAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "hideAllPAGAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.T.setVisibility(8);
        com.tencent.mm.plugin.luckymoney.model.r4.o(this.T, this.U, this.V);
    }

    public final void T6(boolean z16) {
        if (!z16) {
            this.f137688z.setVisibility(8);
            this.f137688z.setOnClickListener(new gf(this));
            this.A.setText(getString(R.string.gnf));
        } else {
            this.f137688z.setVisibility(8);
            ((RelativeLayout.LayoutParams) this.f137688z.getLayoutParams()).addRule(3, R.id.j4h);
            this.A.setText(getString(R.string.gng));
            this.f137688z.setOnClickListener(new ff(this));
        }
    }

    public final void U6(int i16) {
        V6(i16, 0L);
    }

    public final void V6(int i16, long j16) {
        LuckyMoneyNewYearReportStruct luckyMoneyNewYearReportStruct = new LuckyMoneyNewYearReportStruct();
        luckyMoneyNewYearReportStruct.f55874h = luckyMoneyNewYearReportStruct.b("sessionid", this.D1, true);
        luckyMoneyNewYearReportStruct.f55875i = luckyMoneyNewYearReportStruct.b("flistid", this.f137659h, true);
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = this.L1;
        if (y5Var != null) {
            luckyMoneyNewYearReportStruct.f55873g = (int) y5Var.f137011r;
        }
        luckyMoneyNewYearReportStruct.f55871e = this.F1;
        luckyMoneyNewYearReportStruct.f55876j = this.E1;
        luckyMoneyNewYearReportStruct.f55870d = i16;
        luckyMoneyNewYearReportStruct.f55872f = j16;
        if (com.tencent.mm.sdk.platformtools.x8.L0(this.f137673s1)) {
            luckyMoneyNewYearReportStruct.f55877k = 0;
        } else {
            luckyMoneyNewYearReportStruct.f55877k = this.f137673s1.size();
        }
        luckyMoneyNewYearReportStruct.k();
    }

    public final void W6(boolean z16) {
        if (this.f137681w1 == null || !this.f137677u1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "stopVoicePlay but no need", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "stopVoicePlay", null);
        if (z16) {
            com.tencent.mm.plugin.luckymoney.model.r4.n(this.f137661l1);
        }
        ((dw0.e0) this.f137681w1).stop();
        this.f137677u1 = false;
        long j16 = this.C1;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        this.C1 = 0L;
        V6(16, jCurrentTimeMillis);
        List list = this.f137673s1;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f137671r1.a();
    }

    public final void X6(boolean z16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.W.f136620f) || !this.B1) {
            View view = this.X;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "updateStatusLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "updateStatusLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "show StatusLayout:%s", this.W.f136620f);
        if (z16) {
            com.tencent.mm.plugin.luckymoney.model.r4.j(this.X, 0);
        } else {
            View view2 = this.X;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "updateStatusLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "updateStatusLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.Z.setText(getString(R.string.gm8, this.W.f136620f));
        String strFa = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).fa();
        String strGa = ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).ga();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "updateStatusLayout:publishIconId:%s  showIconId:%s", strFa, strGa);
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Na(this.f137666p0, strGa, s44.d.FILLED, s44.b.DEFAULT);
        this.X.setOnClickListener(new of(this, strFa));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.buv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setActionbarColor(-839716110);
        this.f137660i = findViewById(R.id.j3z);
        if (com.tencent.mm.ui.oj.C()) {
            this.f137660i.setBackgroundResource(R.color.BW_0_Alpha_0_8);
            setActionbarColor(getResources().getColor(R.color.BW_0_Alpha_0_8));
            setNavigationbarColor(getResources().getColor(R.color.BW_0_Alpha_0_8));
        } else {
            this.f137660i.setBackgroundColor(-839716110);
            setActionbarColor(-839716110);
            setNavigationbarColor(-839716110);
        }
        this.f137662m = findViewById(R.id.j4i);
        this.f137663n = (LuckyMoneyAutoScrollView) findViewById(R.id.j4e);
        this.f137664o = (TextView) findViewById(R.id.f42153iy4);
        this.f137665p = (TextView) findViewById(R.id.j4p);
        this.f137668q = (ImageView) findViewById(R.id.j4f);
        this.f137672s = (LinearLayout) findViewById(R.id.j4n);
        this.f137674t = (TextView) findViewById(R.id.j4l);
        this.f137676u = (ImageView) findViewById(R.id.j4m);
        this.f137670r = (TextView) findViewById(R.id.j4o);
        this.f137678v = (LinearLayout) findViewById(R.id.j4k);
        this.F = (ImageView) findViewById(R.id.j3p);
        this.G = findViewById(R.id.j3m);
        this.H = (BaseEmojiView) findViewById(R.id.j3f);
        this.f137685y = (TextView) findViewById(R.id.f42186j42);
        this.f137680w = (LinearLayout) findViewById(R.id.j3r);
        this.f137682x = (MMAnimateView) findViewById(R.id.f42089im5);
        this.f137688z = (LinearLayout) findViewById(R.id.iyp);
        this.A = (TextView) findViewById(R.id.iyq);
        this.X = findViewById(R.id.j4r);
        this.Y = findViewById(R.id.j4s);
        this.Z = (TextView) findViewById(R.id.j4y);
        this.f137666p0 = (CdnImageView) findViewById(R.id.j4w);
        View viewFindViewById = findViewById(R.id.j4t);
        this.I1 = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.3f));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "initView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "initView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.S = findViewById(R.id.j3w);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.j3y);
        this.T = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        Cif cif = new Cif(this);
        this.U = cif;
        this.V = new jf(this);
        this.T.a(cif);
        this.T.setRepeatCount(1);
        this.T.setScaleMode(3);
        this.f137685y.setOnClickListener(new xf(this));
        this.f137683x0 = (RelativeLayout) findViewById(R.id.f42194j54);
        this.f137686y0 = (ImageView) findViewById(R.id.r3o);
        this.f137661l1 = (ImageView) findViewById(R.id.r3n);
        this.f137667p1 = (TextView) findViewById(R.id.r3q);
        this.f137669q1 = (FrameLayout) findViewById(R.id.r3k);
        this.f137671r1 = new h23.e(this, this.f137669q1);
        if (this.f137675t1) {
            this.f137683x0.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f137683x0.getLayoutParams();
            if (this.P > 5000) {
                this.f137686y0.setImageResource(R.drawable.a5g);
                layoutParams.width = is4.a.b(this, 182);
            } else {
                this.f137686y0.setImageResource(R.drawable.a5h);
                layoutParams.width = is4.a.b(this, 120);
            }
            this.f137683x0.setLayoutParams(layoutParams);
            this.f137667p1.setText((this.P / 1000) + "\"");
            RelativeLayout relativeLayout = this.f137683x0;
            View.OnClickListener onClickListener = this.R1;
            relativeLayout.setOnClickListener(onClickListener);
            this.f137662m.setOnClickListener(onClickListener);
            this.f137669q1.setVisibility(0);
            this.f137671r1.b();
        }
        ImageView imageView = (ImageView) findViewById(R.id.j46);
        this.C = imageView;
        imageView.setOnClickListener(new yf(this));
        this.E = findViewById(R.id.j3d);
        ImageView imageView2 = (ImageView) findViewById(R.id.f42189j45);
        this.D = imageView2;
        imageView2.setOnClickListener(new xe(this));
        setContentViewVisibility(8);
        this.B = tw4.e1.P(getContext(), null, getString(R.string.ggc), true, true, new ye(this));
        if (this.f137675t1) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) findViewById(R.id.j4g).getLayoutParams();
            layoutParams2.topMargin = is4.a.b(getContext(), com.tencent.mm.plugin.appbrand.jsapi.t4.CTRL_INDEX);
            findViewById(R.id.j4g).setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) findViewById(R.id.j4h).getLayoutParams();
            layoutParams3.topMargin = is4.a.b(getContext(), -16);
            findViewById(R.id.j4h).setLayoutParams(layoutParams3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "setBackgroundContainerSize", null);
        Point pointB = com.tencent.mm.ui.nk.b(getContext());
        int i16 = pointB.x;
        int i17 = pointB.y;
        int iH = com.tencent.mm.ui.nk.h(getContext());
        int iC = com.tencent.mm.ui.nk.c(getContext());
        int iB = is4.a.b(getContext(), com.tencent.mapsdk.internal.km.f31538e);
        int iB2 = is4.a.b(getContext(), 560);
        ViewGroup.LayoutParams layoutParams4 = this.f137662m.getLayoutParams();
        float f16 = js4.e.f284028g;
        float fB = is4.a.b(getContext(), 48);
        if (f16 > 1.0f) {
            fB /= f16;
        }
        int iB3 = is4.a.b(getContext(), 48) + is4.a.b(getContext(), 40);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "screenWidth\uff1a%s containerRealWidth:%s", Integer.valueOf(i16), Integer.valueOf(iB));
        float f17 = i16;
        if (f17 <= iB + fB) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "need adjust width", null);
            layoutParams4.width = (int) (f17 - fB);
        }
        int i18 = (i17 - iH) - iC;
        int i19 = iB2 + iB3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "carsonhe screenHeighh - s - n\uff1a%s  statusHeight:%s containerRealHeight + buttonHeight:%s", Integer.valueOf(i18), Integer.valueOf(iH), Integer.valueOf(i19));
        if (i18 < i19) {
            this.K1 = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "need adjust height", null);
            layoutParams4.height = i18 - iB3;
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) findViewById(R.id.j4g).getLayoutParams();
            layoutParams5.topMargin = is4.a.b(getContext(), 256);
            findViewById(R.id.j4g).setLayoutParams(layoutParams5);
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.f137665p.getLayoutParams();
            layoutParams6.bottomMargin = 0;
            this.f137665p.setLayoutParams(layoutParams6);
            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) this.f137678v.getLayoutParams();
            layoutParams7.bottomMargin = is4.a.b(getContext(), 6);
            this.f137678v.setLayoutParams(layoutParams7);
            LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) this.E.getLayoutParams();
            layoutParams8.topMargin = is4.a.b(getContext(), 24);
            this.E.setLayoutParams(layoutParams8);
        }
        this.f137662m.setLayoutParams(layoutParams4);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        this.f137658J = getIntent().getStringExtra("key_username");
        this.K = getIntent().getStringExtra("key_emoji_md5");
        this.L = sn0.g0.ch(this.f137658J, getIntent().getLongExtra("key_msgid", 0L));
        this.M = getIntent().getIntExtra("key_msg_newyear_localreceivestatus", 0);
        this.D1 = UUID.randomUUID().toString();
        this.f137689z1 = getIntent().getStringExtra("key_voice_url");
        this.f137687y1 = getIntent().getStringExtra("key_voice_asekey");
        this.A1 = getIntent().getLongExtra("key_voice_length", 0L);
        this.P = getIntent().getLongExtra("key_voice_play_time", 0L);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f137687y1)) {
            this.f137675t1 = true;
            String str = this.f137687y1;
            String str2 = com.tencent.mm.plugin.luckymoney.model.r4.f136857a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(com.tencent.mm.plugin.luckymoney.model.r4.f136857a + "voice/");
            sb6.append(str);
            String string = sb6.toString();
            this.f137684x1 = string;
            if (com.tencent.mm.vfs.w6.k(string)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "onCreate, cdn already download", null);
                this.G1 = 3;
            } else if (com.tencent.mm.plugin.luckymoney.model.r4.c(this.f137689z1, this.f137687y1, this.Q1)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "onCreate, wait cdn download", null);
                this.H1 = true;
                this.G1 = 2;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "onCreate, cdn download fail", null);
                this.G1 = 4;
            }
        }
        String stringExtra = getIntent().getStringExtra("key_voice_keyword");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            h23.a aVar = h23.e.f258459q;
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                kotlin.jvm.internal.o.d(stringExtra);
                Iterator it = wk5.n0.b0(stringExtra, new String[]{"|"}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    List listB0 = wk5.n0.b0((String) it.next(), new String[]{"-"}, false, 0, 6, null);
                    if (listB0.size() >= 2) {
                        arrayList.add(new gw0.c((String) listB0.get(0), (String) listB0.get(1)));
                    }
                }
            }
            this.f137673s1 = arrayList;
        }
        this.R = getIntent().getStringExtra("key_native_url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "emojiMd5:" + this.K + " cdnAesKey:" + this.f137687y1 + " playTime:" + this.P + " keywordStr:" + stringExtra, null);
        String str3 = this.R;
        if (str3 == null) {
            str3 = "";
        }
        Uri uri = Uri.parse(str3);
        try {
            this.f137659h = uri.getQueryParameter("sendid");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "onCreate() Exception:%s", e16.getMessage());
        }
        initView();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137659h)) {
            finish();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "sendid null & finish", null);
        } else {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.y5(1, com.tencent.mm.sdk.platformtools.x8.O(uri.getQueryParameter("channelid"), 1), this.f137659h, this.R, 1, "v1.0", ""), false);
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.B;
            if (r3Var != null) {
                r3Var.show();
            }
        }
        U6(1);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.B;
        if (r3Var != null && r3Var.isShowing()) {
            this.B.dismiss();
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(null);
        S6();
        W6(false);
        h23.e eVar = this.f137671r1;
        if (eVar != null) {
            eVar.f(false);
        }
        MMAnimateView mMAnimateView = this.f137682x;
        if (mMAnimateView != null) {
            mMAnimateView.pause();
            this.f137682x.y();
        }
        this.M1.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.N) {
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var;
        int i19;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.y5)) {
            if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.s5)) {
                return false;
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.B;
            if (r3Var != null && r3Var.isShowing()) {
                this.B.dismiss();
            }
            if (i16 != 0 || i17 != 0) {
                if (i17 != 416) {
                    tw4.e1.F(this, TextUtils.isEmpty(str) ? getString(R.string.l0g) : str, null, false, new ef(this));
                    return true;
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.B;
                if (r3Var2 != null && r3Var2.isShowing()) {
                    this.B.dismiss();
                }
                this.N = true;
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".pay.ui.WalletPayUChangeBankcardUI");
                bundle.putString("realname_verify_process_jump_plugin", "wallet_payu");
                return com.tencent.mm.plugin.luckymoney.model.z4.d(this, i17, str, n1Var, bundle, true, null, null, 1004);
            }
            com.tencent.mm.plugin.luckymoney.model.s5 s5Var = (com.tencent.mm.plugin.luckymoney.model.s5) n1Var;
            this.B1 = s5Var.f136898z;
            if (com.tencent.mm.plugin.wallet_core.utils.k0.d(s5Var.f136893u)) {
                setContentViewVisibility(4);
                new com.tencent.mm.plugin.wallet_core.utils.k0(this).b(s5Var.f136893u, new cf(this, s5Var));
                return true;
            }
            setContentViewVisibility(0);
            this.J1 = false;
            this.I = s5Var.f136889q;
            this.W = s5Var.f136896x;
            this.f137663n.c(getResources().getDimensionPixelOffset(R.dimen.a59), getResources().getDimensionPixelOffset(R.dimen.a57));
            this.f137663n.invalidate();
            this.f137665p.setVisibility(0);
            int i26 = this.I;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i26 == 1) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.K)) {
                    R6(2);
                } else if (com.tencent.mm.plugin.luckymoney.model.r4.a()) {
                    R6(1);
                } else {
                    R6(3);
                }
            } else if (com.tencent.mm.plugin.luckymoney.model.r4.a()) {
                R6(1);
            } else {
                R6(3);
            }
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var = s5Var.f136883h;
            this.f137674t.setText(z0Var.f137023f);
            rd5.u0 u0Var = rd5.t0.f344539d;
            ze zeVar = new ze(this, s5Var);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(zeVar, 500L, false);
            if (z0Var.f137022e == 4 && !TextUtils.isEmpty(s5Var.f136883h.f137023f)) {
                this.f137676u.setVisibility(8);
            }
            T6(false);
            setContentViewVisibility(0);
            com.tencent.mm.plugin.luckymoney.model.r4.g(this.f137662m, null);
            O6(2);
            U6(20);
            if (this.f137679v1 || this.G1 != 3) {
                return true;
            }
            rd5.u0 u0Var2 = rd5.t0.f344539d;
            df dfVar = new df(this);
            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(dfVar, 1000L, false);
            return true;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.B;
            if (r3Var3 != null && r3Var3.isShowing()) {
                this.B.dismiss();
            }
            return false;
        }
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = (com.tencent.mm.plugin.luckymoney.model.y5) n1Var;
        this.L1 = y5Var2;
        this.I = y5Var2.K;
        this.B1 = y5Var2.R;
        if (y5Var2.f137017x == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "is Sender hb!", null);
            this.F1 = 1;
            if (y5Var2.f137012s != 4) {
                this.f137678v.setVisibility(8);
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = this.B;
            if (r3Var4 != null && r3Var4.isShowing()) {
                this.B.dismiss();
            }
            if (y5Var2.f137012s != 5) {
                String strO = com.tencent.mm.wallet_core.ui.r1.o(y5Var2.f137011r / 100.0d);
                this.f137663n.setContentDescription(strO);
                this.f137663n.setFinalText(strO);
                this.f137663n.a();
                com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137665p, y5Var2.f137016w);
                this.f137672s.setVisibility(8);
                this.f137678v.setVisibility(0);
                if (y5Var2.f137012s == 4) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f137668q, this.f137658J);
                    O6(2);
                } else {
                    this.f137668q.setVisibility(8);
                }
                this.f137670r.setText(y5Var2.f137014u);
                this.f137670r.setTextSize(1, 16.0f);
                if (!this.K1) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f137678v.getLayoutParams();
                    layoutParams.bottomMargin = is4.a.b(this, 20);
                    this.f137678v.setLayoutParams(layoutParams);
                }
                this.f137678v.invalidate();
                View viewFindViewById = findViewById(R.id.j4g);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewFindViewById2 = findViewById(R.id.j4g);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ((TextView) findViewById(R.id.j4h)).setText(y5Var2.f137014u);
                ((TextView) findViewById(R.id.j4h)).setVisibility(0);
                ((TextView) findViewById(R.id.j4h)).setTextSize(24.0f);
                T6(true);
                O6(1);
            }
            setContentViewVisibility(0);
            com.tencent.mm.plugin.luckymoney.model.r4.g(this.f137662m, null);
            this.C.setVisibility(8);
            this.D.setVisibility(0);
            i18 = 5;
            y5Var = y5Var2;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "is receiver hb!", null);
            if (!TextUtils.isEmpty(getIntent().getStringExtra("key_username"))) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f137668q, getIntent().getStringExtra("key_username"));
            } else if (!TextUtils.isEmpty(y5Var2.f137010q)) {
                com.tencent.mm.plugin.luckymoney.model.z4.b(this.f137668q, y5Var2.f137010q, y5Var2.f137019z);
            }
            this.f137670r.setTextSize(1, 16.0f);
            com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137670r, y5Var2.f137008o + getString(R.string.f48266gm5));
            if (!this.K1) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f137678v.getLayoutParams();
                layoutParams2.bottomMargin = is4.a.b(this, 20);
                this.f137678v.setLayoutParams(layoutParams2);
            }
            this.f137678v.invalidate();
            this.f137678v.setVisibility(8);
            this.f137672s.setVisibility(8);
            if (y5Var2.f137013t != 0 || (i19 = y5Var2.f137012s) == 4 || i19 == 5 || i19 == 1) {
                i18 = 5;
                y5Var = y5Var2;
                com.tencent.mm.ui.widget.dialog.r3 r3Var5 = this.B;
                if (r3Var5 != null && r3Var5.isShowing()) {
                    this.B.dismiss();
                }
                if (y5Var.f137012s != 5) {
                    String strO2 = com.tencent.mm.wallet_core.ui.r1.o(y5Var.f137011r / 100.0d);
                    this.f137663n.setContentDescription(strO2);
                    this.f137663n.setFinalText(strO2);
                    this.f137663n.a();
                    com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137665p, y5Var.f137016w);
                    O6(2);
                    T6(false);
                    View viewFindViewById3 = findViewById(R.id.j4g);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    this.f137683x0.setVisibility(8);
                    this.f137688z.setVisibility(8);
                    View viewFindViewById4 = findViewById(R.id.j4g);
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ((TextView) findViewById(R.id.j4h)).setText(y5Var.f137014u);
                    ((TextView) findViewById(R.id.j4h)).setVisibility(0);
                    ((TextView) findViewById(R.id.j4h)).setTextSize(24.0f);
                    O6(1);
                }
                setContentViewVisibility(0);
                com.tencent.mm.plugin.luckymoney.model.r4.g(this.f137662m, null);
            } else if ("0".equals(y5Var2.C)) {
                com.tencent.mm.plugin.luckymoney.model.e4 e4Var = this.f137284e;
                String str2 = y5Var2.D;
                String str3 = y5Var2.E;
                String str4 = y5Var2.F;
                String str5 = y5Var2.G;
                af afVar = new af(this, y5Var2);
                qf4.q qVar = new qf4.q();
                qVar.f336548e = new WeakReference(this);
                qVar.f336549f = new WeakReference(e4Var);
                WeakReference weakReference = qVar.f336548e;
                if (weakReference == null || weakReference.get() == null) {
                    i18 = 5;
                    y5Var = y5Var2;
                } else {
                    qVar.f336547d = afVar;
                    String str6 = str2 + str3;
                    com.tencent.mm.plugin.wallet_core.ui.b4 b4Var = new com.tencent.mm.plugin.wallet_core.ui.b4(this);
                    b4Var.f170114d = new qf4.g(qVar, 1005, str4, this);
                    ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                    SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, str6);
                    SpannableString spannableString = new SpannableString(spannableStringI);
                    spannableString.setSpan(b4Var, spannableStringI.length() - str3.length(), spannableStringI.length(), 33);
                    TextView textView = new TextView(this);
                    textView.setText(spannableString);
                    textView.setTextSize(0, is4.a.h(this, R.dimen.f36665h2));
                    textView.setTextColor(getResources().getColorStateList(R.color.a0c));
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    com.tencent.mm.wallet_core.ui.r1.t0(0, 1, com.tencent.mm.sdk.platformtools.x8.i1(), 1005);
                    i18 = 5;
                    y5Var = y5Var2;
                    qVar.f336550g = tw4.e1.q(this, "", textView, str5, getString(R.string.f46319sg), new qf4.h(qVar, 1005), new qf4.i(qVar, 1005));
                }
            } else {
                i18 = 5;
                y5Var = y5Var2;
                P6(y5Var.f137004h, y5Var.f137005i, y5Var.f137006m, y5Var.f137007n, y5Var.P);
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f137672s.getLayoutParams();
            layoutParams3.topMargin = getResources().getDimensionPixelOffset(R.dimen.a5_);
            this.f137672s.setLayoutParams(layoutParams3);
            this.f137672s.invalidate();
            this.f137674t.setTextSize(1, 12.0f);
            this.C.setVisibility(8);
            this.D.setVisibility(0);
        }
        if (this.J1) {
            return true;
        }
        this.W = y5Var.B;
        if (!(y5Var.f137017x == 1)) {
            X6(false);
        }
        int i27 = y5Var.f137012s;
        boolean z17 = (i27 == i18 || i27 == 1) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "receiveScene.hbStatus is " + y5Var.f137012s + ", isValidStatus is " + z17, null);
        int i28 = this.I;
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (((i28 == 1) && !com.tencent.mm.sdk.platformtools.x8.K0(this.K)) && z17) {
            R6(2);
        } else if (com.tencent.mm.plugin.luckymoney.model.r4.a()) {
            R6(1);
        } else {
            R6(3);
        }
        this.f137663n.c(getResources().getDimensionPixelOffset(R.dimen.a59), getResources().getDimensionPixelOffset(R.dimen.a57));
        this.f137663n.invalidate();
        this.f137665p.setVisibility(0);
        if (this.f137679v1 || this.G1 != 3 || this.f137683x0.getVisibility() != 0) {
            return true;
        }
        rd5.u0 u0Var3 = rd5.t0.f344539d;
        bf bfVar = new bf(this);
        rd5.t0 t0Var3 = (rd5.t0) u0Var3;
        t0Var3.getClass();
        t0Var3.z(bfVar, 1000L, false);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "onStop", null);
        W6(true);
    }
}
