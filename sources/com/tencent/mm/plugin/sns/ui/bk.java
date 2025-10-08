package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.dm3;
import wq4.mv5;
import wq4.tv5;
import wq4.uu5;

/* loaded from: classes4.dex */
public class bk extends com.tencent.mm.ui.r9 {

    /* renamed from: y */
    public static final /* synthetic */ int f158155y = 0;

    /* renamed from: o */
    public int f158156o;

    /* renamed from: p */
    public int f158157p;

    /* renamed from: q */
    public final int f158158q;

    /* renamed from: r */
    public tw4.f6 f158159r;

    /* renamed from: s */
    public tw4.b6 f158160s;

    /* renamed from: t */
    public tw4.e6 f158161t;

    /* renamed from: u */
    public uy3.a f158162u;

    /* renamed from: v */
    public final Map f158163v;

    /* renamed from: w */
    public final tw4.c6 f158164w;

    /* renamed from: x */
    public final /* synthetic */ SnsMsgUI f158165x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(SnsMsgUI snsMsgUI, Context context, com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        super(context, q1Var);
        this.f158165x = snsMsgUI;
        new HashSet();
        this.f158164w = new ck(this);
        this.f158158q = com.tencent.mm.ui.lk.a(context, 14);
        this.f158156o = 10;
        this.f158157p = 10;
        this.f158163v = new HashMap();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "adapter created", null);
    }

    public final boolean A(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isAdLoadBigImage", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        boolean z16 = false;
        if (snsInfo == null || !snsInfo.isAd()) {
            SnsMethodCalculate.markEndTimeMs("isAdLoadBigImage", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
            return false;
        }
        boolean z17 = snsInfo.field_type == 1;
        int i16 = SnsMsgUI.f157492p0;
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMsgUI snsMsgUI = this.f158165x;
        boolean z18 = snsMsgUI.A;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        if (z18 && z17 && (snsInfo.isCardAd() || snsInfo.isCombinedGridAD() || snsInfo.isDynamicAD() || snsInfo.getAdXml().isNormalAd())) {
            z16 = true;
        }
        StringBuilder sb6 = new StringBuilder("isAdLoadBigImage, isPhotoStyle is ");
        sb6.append(z17);
        sb6.append(", isLoadBigImage is");
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        sb6.append(snsMsgUI.A);
        sb6.append(", ret is ");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("isAdLoadBigImage", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return z16;
    }

    public void B(String str) {
        SnsMethodCalculate.markStartTimeMs("markSnsIdForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        ((HashMap) this.f158163v).put(str, 2);
        SnsMethodCalculate.markEndTimeMs("markSnsIdForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int C(int r6, com.tencent.mm.ui.MMImageView r7) {
        /*
            r5 = this;
            java.lang.String r0 = "setDefaultImg"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 15
            if (r6 == r2) goto L36
            r2 = 42
            if (r6 == r2) goto L32
            r2 = 47
            if (r6 == r2) goto L32
            r2 = 54
            r3 = 2131230953(0x7f0800e9, float:1.8077973E38)
            if (r6 == r2) goto L39
            r2 = 2131689592(0x7f0f0078, float:1.9008204E38)
            r4 = 0
            switch(r6) {
                case 1: goto L39;
                case 2: goto L2d;
                case 3: goto L2b;
                case 4: goto L32;
                case 5: goto L36;
                case 6: goto L27;
                case 7: goto L39;
                case 8: goto L23;
                default: goto L22;
            }
        L22:
            goto L2b
        L23:
            r7.setImageDrawable(r4)
            goto L30
        L27:
            r3 = 2131689561(0x7f0f0059, float:1.900814E38)
            goto L39
        L2b:
            r3 = r2
            goto L39
        L2d:
            r7.setImageDrawable(r4)
        L30:
            r3 = -1
            goto L39
        L32:
            r3 = 2131689563(0x7f0f005b, float:1.9008145E38)
            goto L39
        L36:
            r3 = 2131689589(0x7f0f0075, float:1.9008198E38)
        L39:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.bk.C(int, com.tencent.mm.ui.MMImageView):int");
    }

    public final void D(View view, TextView textView, uu5 uu5Var, long j16, String str, final com.tencent.mm.plugin.sns.storage.q1 q1Var) throws Resources.NotFoundException {
        String str2;
        Drawable drawableP;
        String str3;
        int i16;
        int i17;
        Drawable drawable;
        SpannableString spannableString;
        Drawable drawable2;
        SnsMethodCalculate.markStartTimeMs("setMsgContent", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        textView.setVisibility(0);
        if (com.tencent.mm.sdk.platformtools.x8.L0(uu5Var.f411982w) || uu5Var.f411982w.get(0) == null) {
            textView.setTag(null);
        } else {
            textView.setTag(((tv5) uu5Var.f411982w.get(0)).f411099d);
        }
        int[] iArr = new int[2];
        q1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("isCommentDelFlag", "com.tencent.mm.plugin.sns.storage.SnsComment");
        boolean z16 = (q1Var.field_commentflag & 1) > 0;
        SnsMethodCalculate.markEndTimeMs("isCommentDelFlag", "com.tencent.mm.plugin.sns.storage.SnsComment");
        SnsMsgUI snsMsgUI = this.f158165x;
        if (z16) {
            textView.setText(R.string.jcr);
            textView.setBackgroundColor(snsMsgUI.getResources().getColor(R.color.ip));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            SnsMethodCalculate.markEndTimeMs("setMsgContent", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
            return;
        }
        textView.setTag(R.id.n5q, "");
        textView.setTextColor(snsMsgUI.getResources().getColor(R.color.a0c));
        textView.setBackgroundDrawable(null);
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setText("");
        textView.setCompoundDrawablePadding(0);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.twp);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.tx0);
        viewGroup2.setVisibility(0);
        viewGroup.setVisibility(8);
        int i18 = uu5Var.f411970h;
        kx3.b bVar = kx3.b.f294493a;
        if (i18 != 1) {
            com.tencent.mm.plugin.sns.ui.widget.o2 o2Var = com.tencent.mm.plugin.sns.ui.widget.o2.f161372a;
            str2 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter";
            if (i18 == 2 || i18 == 3) {
                String str4 = uu5Var.f411973n;
                str3 = str4 != null ? str4 : "";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                AdSnsInfo adSnsInfoX0 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(q1Var.field_snsID);
                ColorStateList colorStateListE = is4.a.e(this.f196425e, R.color.a62);
                TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(null, 1, (int) textView.getTextSize(), colorStateListE, colorStateListE);
                if (com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var.f411980u, 1)) {
                    if (adSnsInfoX0 != null) {
                        rg0.j1.i();
                        com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(adSnsInfoX0.field_userName);
                        spannableStringBuilder.append((CharSequence) this.f196425e.getString(R.string.jcw)).append((CharSequence) d3VarQ.l2()).append((CharSequence) ": ");
                        int length = this.f196425e.getString(R.string.jcw).length();
                        iArr[0] = length;
                        iArr[1] = length + d3VarQ.l2().length();
                    }
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    spannableStringBuilder.append((CharSequence) this.f196425e.getString(R.string.jcx)).append((CharSequence) str).append((CharSequence) ": ");
                    int length2 = this.f196425e.getString(R.string.jcx).length();
                    iArr[0] = length2;
                    iArr[1] = length2 + str.length();
                }
                mv5 mv5VarP = com.tencent.mm.plugin.sns.ui.widget.n2.p(q1Var);
                boolean z17 = (com.tencent.mm.plugin.sns.ui.widget.n2.c(mv5VarP) || com.tencent.mm.plugin.sns.ui.widget.n2.e(mv5VarP)) ? false : true;
                if (z17) {
                    spannableStringBuilder.append((CharSequence) str3).append((CharSequence) " ");
                } else {
                    spannableStringBuilder.append((CharSequence) str3);
                }
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(snsMsgUI, spannableStringBuilder, textSize);
                int i19 = iArr[0];
                if (i19 >= 0 && (i16 = iArr[1]) > i19) {
                    spannableStringJ.setSpan(textAppearanceSpan, i19, i16, 33);
                }
                if (z17) {
                    textView.setText(spannableStringJ);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringJ);
                    com.tencent.mm.plugin.sns.ui.widget.n2.k(this.f196425e, pw3.x0.t0(j16), mv5VarP, spannableStringBuilder2, new com.tencent.mm.plugin.sns.ui.widget.m() { // from class: com.tencent.mm.plugin.sns.ui.bk$$j
                        @Override // com.tencent.mm.plugin.sns.ui.widget.m
                        public final void a(mv5 mv5Var) {
                            bk bkVar = this.f158196a;
                            bkVar.getClass();
                            SnsMethodCalculate.markStartTimeMs("lambda$setMsgContent$18", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                            com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.i("view_clk", mv5Var, SnsMsgUI.Q6(bkVar.f158165x, q1Var));
                            SnsMethodCalculate.markEndTimeMs("lambda$setMsgContent$18", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                        }
                    });
                    o2Var.i("view_exp", mv5VarP, SnsMsgUI.Q6(snsMsgUI, q1Var));
                    textView.setText(spannableStringBuilder2);
                }
            } else if (i18 == 4) {
                textView.setText(snsMsgUI.getString(R.string.jgc));
            } else if (i18 != 5) {
                if (i18 == 7) {
                    SnsInfo snsInfoR6 = SnsMsgUI.R6(snsMsgUI, q1Var);
                    if (snsInfoR6 == null || !snsInfoR6.isSocialAttitudeAd()) {
                        Context context = this.f196425e;
                        Drawable drawableE = com.tencent.mm.ui.gk.e(context, R.raw.friendactivity_likeicon, context.getResources().getColor(R.color.a5));
                        int iH = is4.a.h(this.f196425e, R.dimen.cs);
                        drawableE.setBounds(0, 0, iH, iH);
                        SpannableString spannableString2 = new SpannableString(" ");
                        spannableString2.setSpan(new ImageSpan(drawableE), 0, 1, 18);
                        textView.setText(spannableString2);
                        textView.setContentDescription(snsMsgUI.getContext().getString(R.string.ja9));
                    } else {
                        String strF = snsInfoR6.getAdXml().adSocialInfo.cheerIcon;
                        if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(snsInfoR6.getAdXml().adSocialInfo.cheerIconDark)) {
                            strF = snsInfoR6.getAdXml().adSocialInfo.cheerIconDark;
                        }
                        if (snsInfoR6.isFireworkCheerAd()) {
                            strF = snsInfoR6.getAdXml().adSocialInfo.f447926m.f();
                            String strG = snsInfoR6.getAdXml().adSocialInfo.f447926m.g();
                            if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                                strF = strG;
                            }
                        }
                        textView.setTag(R.id.n5q, strF);
                        bv3.m.g(strF, new ak(textView, strF));
                    }
                } else if (i18 == 8) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    String str5 = uu5Var.f411973n;
                    str3 = str5 != null ? str5 : "";
                    AdSnsInfo adSnsInfoX02 = com.tencent.mm.plugin.sns.model.l4.Ba().x0(q1Var.field_snsID);
                    ColorStateList colorStateListE2 = is4.a.e(this.f196425e, R.color.a62);
                    TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(null, 1, (int) textView.getTextSize(), colorStateListE2, colorStateListE2);
                    if (com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var.f411980u, 1)) {
                        if (adSnsInfoX02 != null) {
                            rg0.j1.i();
                            com.tencent.mm.storage.d3 d3VarQ2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(adSnsInfoX02.field_userName);
                            spannableStringBuilder3.append((CharSequence) this.f196425e.getString(R.string.jcw)).append((CharSequence) d3VarQ2.l2()).append((CharSequence) ": ");
                            int length3 = this.f196425e.getString(R.string.jcw).length();
                            iArr[0] = length3;
                            iArr[1] = length3 + d3VarQ2.l2().length();
                        }
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        spannableStringBuilder3.append((CharSequence) this.f196425e.getString(R.string.jcx)).append((CharSequence) str).append((CharSequence) ": ");
                        int length4 = this.f196425e.getString(R.string.jcx).length();
                        iArr[0] = length4;
                        iArr[1] = length4 + str.length();
                    }
                    final mv5 mv5VarP2 = com.tencent.mm.plugin.sns.ui.widget.n2.p(q1Var);
                    boolean z18 = (com.tencent.mm.plugin.sns.ui.widget.n2.c(mv5VarP2) || com.tencent.mm.plugin.sns.ui.widget.n2.e(mv5VarP2)) ? false : true;
                    if (z18) {
                        spannableStringBuilder3.append((CharSequence) str3).append((CharSequence) " ");
                    } else {
                        spannableStringBuilder3.append((CharSequence) str3);
                    }
                    x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                    float textSize2 = textView.getTextSize();
                    ((w90.e) xVar2).getClass();
                    SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(snsMsgUI, spannableStringBuilder3, textSize2);
                    int i26 = iArr[0];
                    if (i26 >= 0 && (i17 = iArr[1]) > i26) {
                        spannableStringJ2.setSpan(textAppearanceSpan2, i26, i17, 33);
                    }
                    if (z18) {
                        textView.setText(spannableStringJ2);
                    } else {
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringJ2);
                        com.tencent.mm.plugin.sns.ui.widget.n2.k(this.f196425e, pw3.x0.t0(j16), mv5VarP2, spannableStringBuilder4, new com.tencent.mm.plugin.sns.ui.widget.m() { // from class: com.tencent.mm.plugin.sns.ui.bk$$k
                            @Override // com.tencent.mm.plugin.sns.ui.widget.m
                            public final void a(mv5 mv5Var) {
                                bk bkVar = this.f158198a;
                                bkVar.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$setMsgContent$19", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                                com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.i("view_clk", mv5VarP2, SnsMsgUI.Q6(bkVar.f158165x, q1Var));
                                SnsMethodCalculate.markEndTimeMs("lambda$setMsgContent$19", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                            }
                        });
                        o2Var.i("view_exp", mv5VarP2, SnsMsgUI.Q6(snsMsgUI, q1Var));
                        textView.setText(spannableStringBuilder4);
                    }
                } else if (i18 == 13) {
                    dm3 dm3Var = new dm3();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "curAction.HBBuffer " + uu5Var.f411979t, null);
                    try {
                        dm3Var.parseFrom(yy0.j1.d(uu5Var.f411979t));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "hbbuffer  " + dm3Var.f397436d, null);
                        drawable = null;
                    } catch (Exception e16) {
                        drawable = null;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUI", "parser hbbuffer " + e16.getMessage(), null);
                    }
                    ((com.tencent.mm.storage.o3) SnsMsgUI.P6(snsMsgUI)).m(uu5Var.f411966d);
                    if (dm3Var.f397436d == 0) {
                        SnsMethodCalculate.markStartTimeMs("access$2902", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                        SnsMethodCalculate.markEndTimeMs("access$2902", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                        spannableString = new SpannableString(snsMsgUI.getString(R.string.gj4));
                        drawable2 = drawable;
                    } else {
                        SnsMethodCalculate.markStartTimeMs("access$2902", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                        SnsMethodCalculate.markEndTimeMs("access$2902", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                        spannableString = new SpannableString(" " + snsMsgUI.getString(R.string.gj3, com.tencent.mm.sdk.platformtools.x8.t(dm3Var.f397436d / 100.0d)));
                        drawable2 = snsMsgUI.getResources().getDrawable(R.drawable.c0);
                    }
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                        y45.n nVar = new y45.n(drawable2, 1);
                        drawable2.getIntrinsicHeight();
                        textView.getTextSize();
                        is4.a.b(snsMsgUI, 2);
                        spannableString.setSpan(nVar, 0, 1, 33);
                    }
                    textView.setText(spannableString);
                } else if (i18 == 14) {
                    dm3 dm3Var2 = new dm3();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "curAction.HBBuffer " + uu5Var.f411979t, null);
                    try {
                        dm3Var2.parseFrom(yy0.j1.d(uu5Var.f411979t));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "hbbuffer  " + dm3Var2.f397436d, null);
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUI", "parser hbbuffer " + e17.getMessage(), null);
                    }
                    textView.setText(snsMsgUI.getString(R.string.gj2, ((com.tencent.mm.storage.o3) SnsMsgUI.P6(snsMsgUI)).n(uu5Var.f411966d, true).l2(), com.tencent.mm.sdk.platformtools.x8.t(dm3Var2.f397436d / 100.0d)));
                } else if (i18 == 16) {
                    String str6 = "[" + snsMsgUI.getString(R.string.j6k) + "]";
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("" + str6);
                    sb6.append(" ");
                    String str7 = uu5Var.f411973n;
                    sb6.append(str7 != null ? str7 : "");
                    String string = sb6.toString();
                    x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                    float textSize3 = textView.getTextSize();
                    ((w90.e) xVar3).getClass();
                    SpannableString spannableStringN = com.tencent.mm.pluginsdk.ui.span.a0.n(snsMsgUI, string, textSize3);
                    SnsInfo snsInfoR62 = SnsMsgUI.R6(snsMsgUI, q1Var);
                    if (snsInfoR62 != null && snsInfoR62.isFireworkCheerAd()) {
                        spannableStringN.setSpan(new ForegroundColorSpan(iv3.d4.V.b(snsInfoR62)), 0, str6.length(), 33);
                    }
                    final mv5 mv5VarP3 = com.tencent.mm.plugin.sns.ui.widget.n2.p(q1Var);
                    if (com.tencent.mm.plugin.sns.ui.widget.n2.c(mv5VarP3) || com.tencent.mm.plugin.sns.ui.widget.n2.e(mv5VarP3)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(spannableStringN);
                        com.tencent.mm.plugin.sns.ui.widget.n2.k(this.f196425e, pw3.x0.t0(j16), mv5VarP3, spannableStringBuilder5, new com.tencent.mm.plugin.sns.ui.widget.m() { // from class: com.tencent.mm.plugin.sns.ui.bk$$m
                            @Override // com.tencent.mm.plugin.sns.ui.widget.m
                            public final void a(mv5 mv5Var) {
                                bk bkVar = this.f158205a;
                                bkVar.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$setMsgContent$20", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                                com.tencent.mm.plugin.sns.ui.widget.o2.f161372a.i("view_clk", mv5VarP3, SnsMsgUI.Q6(bkVar.f158165x, q1Var));
                                SnsMethodCalculate.markEndTimeMs("lambda$setMsgContent$20", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                            }
                        });
                        o2Var.i("view_exp", mv5VarP3, SnsMsgUI.Q6(snsMsgUI, q1Var));
                        textView.setText(spannableStringBuilder5);
                    } else {
                        textView.setText(spannableStringN);
                    }
                } else if (i18 == 19) {
                    textView.setText(snsMsgUI.getString(R.string.jg_));
                    SnsMethodCalculate.markStartTimeMs("isTogetherRedDotDefault", "com.tencent.mm.plugin.sns.model.SnsConfig");
                    boolean z19 = com.tencent.mm.sdk.platformtools.r4.G().getInt("sns_with_together_red", 0) == 0;
                    SnsMethodCalculate.markEndTimeMs("isTogetherRedDotDefault", "com.tencent.mm.plugin.sns.model.SnsConfig");
                    if (z19) {
                        com.tencent.mm.sdk.platformtools.r4.G().x("sns_with_together_red", 1);
                    }
                } else if (i18 == 22) {
                    viewGroup2.setVisibility(8);
                    viewGroup.setVisibility(0);
                    boolean z26 = kx3.g.I() && kx3.g.i(Integer.valueOf(uu5Var.f411984y));
                    E(viewGroup, q1Var, z26);
                    bVar.f("view_exp", SnsMsgUI.Q6(snsMsgUI, q1Var), q1Var, !z26);
                }
            }
            SnsMethodCalculate.markEndTimeMs("setMsgContent", str2);
        }
        str2 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter";
        SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(q1Var.field_snsID);
        if (snsInfoE1 == null || snsInfoE1.field_type != 7) {
            boolean z27 = kx3.g.I() && kx3.g.i(Integer.valueOf(uu5Var.f411984y));
            boolean zG = com.tencent.mm.plugin.sns.ui.widget.q2.g(uu5Var.f411980u, 131072);
            if (z27 && zG) {
                viewGroup2.setVisibility(8);
                viewGroup.setVisibility(0);
                if (kx3.g.f294502d.z()) {
                    bVar.e("view_exp", SnsMsgUI.Q6(snsMsgUI, q1Var), q1Var, q1Var.field_springWishFlag != 0);
                    F(viewGroup, q1Var);
                } else {
                    E(viewGroup, q1Var, z27);
                }
            } else {
                int iH2 = is4.a.h(snsMsgUI.getContext(), R.dimen.cs);
                pw3.c1 c1Var = pw3.d1.f331405a;
                if (snsInfoE1 != null) {
                    TimeLineObject timeLine = snsInfoE1.getTimeLine();
                    Context context2 = this.f196425e;
                    SnsMethodCalculate.markStartTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                    SnsMethodCalculate.markStartTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    kotlin.jvm.internal.o.g(context2, "context");
                    kx3.g gVar = kx3.g.f294502d;
                    drawableP = c1Var.p(context2, gVar.y(timeLine), iH2, iH2);
                    SnsMethodCalculate.markEndTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
                    SnsMethodCalculate.markEndTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                    if (gVar.y(timeLine)) {
                        textView.setContentDescription(snsMsgUI.getContext().getString(R.string.m6s));
                    } else {
                        textView.setContentDescription(snsMsgUI.getContext().getString(R.string.ja9));
                    }
                } else {
                    Context context3 = this.f196425e;
                    SnsMethodCalculate.markStartTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                    drawableP = c1Var.p(context3, z27, iH2, iH2);
                    SnsMethodCalculate.markEndTimeMs("getLikeIconDrawable", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
                    textView.setContentDescription(snsMsgUI.getContext().getString(R.string.ja9));
                }
                SpannableString spannableString3 = new SpannableString(" ");
                spannableString3.setSpan(new ImageSpan(drawableP), 0, 1, 18);
                textView.setText(spannableString3);
            }
        } else {
            textView.setText(snsMsgUI.getString(R.string.jc9));
        }
        SnsMethodCalculate.markEndTimeMs("setMsgContent", str2);
    }

    public final void E(ViewGroup viewGroup, com.tencent.mm.plugin.sns.storage.q1 q1Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setReceiveCnyBlessLayout", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        ((ViewGroup) viewGroup.findViewById(R.id.txb)).setVisibility(8);
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.txd);
        TextView textView = (TextView) viewGroup.findViewById(R.id.txe);
        SnsMsgUI snsMsgUI = this.f158165x;
        if (z16) {
            weImageView.setIconColor(is4.a.d(snsMsgUI.getContext(), R.color.af9));
            textView.setTextColor(is4.a.d(snsMsgUI.getContext(), R.color.af9));
        } else {
            weImageView.setIconColor(is4.a.d(snsMsgUI.getContext(), R.color.a0c));
            textView.setTextColor(is4.a.d(snsMsgUI.getContext(), R.color.a0c));
        }
        SnsMethodCalculate.markEndTimeMs("setReceiveCnyBlessLayout", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }

    public final void F(ViewGroup viewGroup, com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("setSendCnyBlessLayout", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.txb);
        viewGroup2.setVisibility(0);
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.txd);
        TextView textView = (TextView) viewGroup.findViewById(R.id.txe);
        SnsMsgUI snsMsgUI = this.f158165x;
        weImageView.setIconColor(is4.a.d(snsMsgUI.getContext(), R.color.af9));
        textView.setTextColor(is4.a.d(snsMsgUI.getContext(), R.color.af9));
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.txc);
        View viewFindViewById = viewGroup.findViewById(R.id.tx_);
        WeImageView weImageView2 = (WeImageView) viewGroup.findViewById(R.id.txa);
        WeImageView weImageView3 = (WeImageView) viewGroup.findViewById(R.id.tx9);
        if (q1Var.field_springWishFlag == 0) {
            viewGroup2.setBackgroundResource(R.drawable.d3o);
            com.tencent.mm.plugin.sns.storage.q1 q1Var2 = new com.tencent.mm.plugin.sns.storage.q1();
            q1Var2.convertFrom(q1Var.convertTo(), true);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI$SnsMsgAdapter", "setSendCnyBlessLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/sns/storage/SnsComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$SnsMsgAdapter", "setSendCnyBlessLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/sns/storage/SnsComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView2.setVisibility(0);
            weImageView3.setVisibility(4);
            textView2.setTextColor(is4.a.d(this.f196425e, R.color.af9));
            textView2.setText(is4.a.r(this.f196425e, R.string.o9y));
            viewGroup2.setOnClickListener(new hk(this, q1Var2, viewGroup2, weImageView2, weImageView3, viewGroup, q1Var));
        } else {
            viewGroup2.setBackgroundResource(R.drawable.d3p);
            weImageView3.clearAnimation();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsMsgUI$SnsMsgAdapter", "setSendCnyBlessLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/sns/storage/SnsComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$SnsMsgAdapter", "setSendCnyBlessLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/sns/storage/SnsComment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setTextColor(is4.a.d(this.f196425e, R.color.aji));
            textView2.setText(is4.a.r(this.f196425e, R.string.o9z));
            viewGroup2.setOnClickListener(null);
        }
        SnsMethodCalculate.markEndTimeMs("setSendCnyBlessLayout", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(java.lang.String r7, android.widget.TextView r8, int r9, int r10) {
        /*
            r6 = this;
            java.lang.String r0 = "setSourceIcon"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "isStranger"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            r3 = 0
            r4 = 1
            if (r10 == r4) goto L4a
            r5 = 2
            if (r10 == r5) goto L4a
            r5 = 3
            if (r10 == r5) goto L45
            r5 = 4
            if (r10 == r5) goto L41
            r5 = 5
            if (r10 == r5) goto L45
            r5 = 7
            if (r10 == r5) goto L3d
            r5 = 8
            if (r10 == r5) goto L3d
            r5 = 13
            if (r10 == r5) goto L3d
            r5 = 14
            if (r10 == r5) goto L3d
            r5 = 16
            if (r10 == r5) goto L3d
            r5 = 19
            if (r10 == r5) goto L41
            r5 = 22
            if (r10 == r5) goto L4a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L48
        L3d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L4d
        L41:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L4d
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L48:
            r3 = r4
            goto L4d
        L4a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
        L4d:
            r10 = 0
            if (r3 == 0) goto La6
            int r2 = com.tencent.mm.plugin.sns.ui.SnsMsgUI.f157492p0
            java.lang.String r2 = "access$2500"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.SnsMsgUI r4 = r6.f158165x
            java.lang.String r4 = r4.f157502p
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L67
            goto La6
        L67:
            r7 = 18
            if (r9 == r7) goto L96
            switch(r9) {
                case 22: goto L8c;
                case 23: goto L8c;
                case 24: goto L8c;
                case 25: goto L82;
                case 26: goto L8c;
                case 27: goto L8c;
                case 28: goto L8c;
                case 29: goto L8c;
                case 30: goto L78;
                default: goto L6e;
            }
        L6e:
            android.content.Context r7 = r6.f196425e
            r9 = 2131235460(0x7f081284, float:1.8087115E38)
            android.graphics.drawable.Drawable r7 = is4.a.i(r7, r9)
            goto L9f
        L78:
            android.content.Context r7 = r6.f196425e
            r9 = 2131235458(0x7f081282, float:1.808711E38)
            android.graphics.drawable.Drawable r7 = is4.a.i(r7, r9)
            goto L9f
        L82:
            android.content.Context r7 = r6.f196425e
            r9 = 2131235457(0x7f081281, float:1.8087109E38)
            android.graphics.drawable.Drawable r7 = is4.a.i(r7, r9)
            goto L9f
        L8c:
            android.content.Context r7 = r6.f196425e
            r9 = 2131235461(0x7f081285, float:1.8087117E38)
            android.graphics.drawable.Drawable r7 = is4.a.i(r7, r9)
            goto L9f
        L96:
            android.content.Context r7 = r6.f196425e
            r9 = 2131235459(0x7f081283, float:1.8087113E38)
            android.graphics.drawable.Drawable r7 = is4.a.i(r7, r9)
        L9f:
            r8.setCompoundDrawablesWithIntrinsicBounds(r10, r10, r7, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        La6:
            r8.setCompoundDrawablesWithIntrinsicBounds(r10, r10, r10, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.bk.G(java.lang.String, android.widget.TextView, int, int):void");
    }

    public boolean H() {
        SnsMethodCalculate.markStartTimeMs("showAll", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        boolean z16 = this.f158156o >= this.f158157p;
        SnsMethodCalculate.markEndTimeMs("showAll", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return z16;
    }

    public final void I(MMImageView mMImageView, Object obj, jk jkVar) {
        SnsMethodCalculate.markStartTimeMs("showThumbView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        if (mMImageView.getTag() != null && mMImageView.getTag().equals(obj)) {
            SnsMethodCalculate.markEndTimeMs("showThumbView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
            return;
        }
        mMImageView.setTag(obj);
        jkVar.a();
        mMImageView.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("showThumbView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }

    @Override // com.tencent.mm.ui.r9
    public /* bridge */ /* synthetic */ Object d(Object obj, Cursor cursor) throws Exception {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        com.tencent.mm.plugin.sns.storage.q1 q1VarX = x((com.tencent.mm.plugin.sns.storage.q1) obj, cursor);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return q1VarX;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        long j16 = ((com.tencent.mm.plugin.sns.storage.q1) getItem(i16)).field_snsID;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return j16;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:820|537|(3:(5:717|799|718|719|(2:721|(6:723|810|746|747|789|748)(7:818|(3:803|725|(3:727|(3:729|730|731)(1:732)|733)(0))(2:737|(1:739))|810|746|747|789|748))(1:744))(2:541|(6:543|(1:547)|548|819|(2:703|(1:705)(2:706|(2:708|(2:710|(1:712))(0))))(6:555|556|815|(2:558|(1:560))(2:564|(2:700|(1:702))(3:569|570|(2:572|(1:574))(3:576|577|(2:579|(3:581|(1:583)(1:584)|585))(3:587|588|(2:590|(1:592))(2:594|(3:696|(1:698)|699)(3:601|602|(2:604|(2:612|(2:614|(1:616)(1:617)))(2:606|(1:608)(4:609|(1:611)|612|(0))))(2:619|(2:690|(2:692|(1:694))(1:695))(3:624|625|(2:627|(3:629|(1:631)|632)(1:633))(3:635|636|(2:638|(2:640|(1:642)(1:643)))(2:645|(2:687|(1:689))(2:650|(4:652|653|654|655)(2:656|(4:658|(1:660)(6:661|(1:663)(1:664)|665|(2:667|(1:669)(3:670|(1:672)|678))(1:676)|677|678)|679|(1:685)(1:684))(1:686)))))))))))))|644|655)|713)(0))|789|748)|745|810|746|747) */
    /* JADX WARN: Code restructure failed: missing block: B:752:0x0c51, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:753:0x0c52, code lost:
    
        r2 = r28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:459:0x01e5 A[Catch: Exception -> 0x01d8, TRY_ENTER, TryCatch #4 {Exception -> 0x01d8, blocks: (B:449:0x01c7, B:451:0x01d3, B:459:0x01e5, B:461:0x01ef, B:462:0x0200, B:467:0x022b, B:474:0x0240), top: B:797:0x01c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0212 A[Catch: Exception -> 0x0c74, TRY_ENTER, TryCatch #8 {Exception -> 0x0c74, blocks: (B:447:0x01bf, B:456:0x01dc, B:465:0x0217, B:469:0x022e, B:464:0x0212), top: B:805:0x01bf }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x022b A[Catch: Exception -> 0x01d8, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01d8, blocks: (B:449:0x01c7, B:451:0x01d3, B:459:0x01e5, B:461:0x01ef, B:462:0x0200, B:467:0x022b, B:474:0x0240), top: B:797:0x01c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x022e A[Catch: Exception -> 0x0c74, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x0c74, blocks: (B:447:0x01bf, B:456:0x01dc, B:465:0x0217, B:469:0x022e, B:464:0x0212), top: B:805:0x01bf }] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x02b0 A[PHI: r3
  0x02b0: PHI (r3v143 java.lang.String) = (r3v25 java.lang.String), (r3v26 java.lang.String) binds: [B:471:0x0234, B:479:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:494:0x02bc A[Catch: Exception -> 0x02a9, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x02a9, blocks: (B:482:0x025b, B:484:0x0265, B:494:0x02bc), top: B:795:0x025b }] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0409 A[Catch: Exception -> 0x0c5e, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x0c5e, blocks: (B:518:0x03dc, B:534:0x041c, B:528:0x0409), top: B:813:0x03dc }] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0415 A[Catch: Exception -> 0x0405, TRY_ENTER, TRY_LEAVE, TryCatch #18 {Exception -> 0x0405, blocks: (B:524:0x03fa, B:543:0x0481, B:530:0x0415), top: B:822:0x03f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:532:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x048f A[Catch: Exception -> 0x0ba8, TRY_ENTER, TryCatch #17 {Exception -> 0x0ba8, blocks: (B:537:0x0469, B:539:0x046f, B:541:0x0477, B:548:0x0494, B:550:0x04b0, B:552:0x04bc, B:555:0x04ca, B:564:0x04ff, B:566:0x050c, B:569:0x051a, B:576:0x059b, B:587:0x060e, B:594:0x066d, B:596:0x0679, B:598:0x0685, B:601:0x0693, B:619:0x077a, B:621:0x0786, B:624:0x0794, B:635:0x081b, B:645:0x089c, B:647:0x08a8, B:650:0x08b6, B:652:0x08bc, B:547:0x048f), top: B:820:0x0469 }] */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0717 A[Catch: Exception -> 0x04fb, TryCatch #13 {Exception -> 0x04fb, blocks: (B:558:0x04d6, B:560:0x04e9, B:572:0x0527, B:574:0x0539, B:579:0x05a7, B:581:0x05b9, B:583:0x05c3, B:585:0x0606, B:584:0x05f3, B:590:0x061a, B:592:0x062c, B:604:0x069f, B:609:0x06b0, B:611:0x06c2, B:612:0x0705, B:614:0x0717, B:616:0x0729, B:617:0x076e, B:627:0x07a0, B:629:0x07b2, B:631:0x07c4, B:632:0x0807, B:633:0x080f, B:638:0x0827, B:640:0x0839, B:642:0x084b, B:643:0x088f), top: B:815:0x04d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0b9c A[Catch: Exception -> 0x0968, TRY_LEAVE, TryCatch #16 {Exception -> 0x0968, blocks: (B:654:0x08dd, B:656:0x08f9, B:658:0x0901, B:660:0x090f, B:679:0x0989, B:681:0x098f, B:684:0x0996, B:685:0x09a2, B:661:0x0919, B:665:0x092e, B:667:0x0933, B:677:0x096c, B:678:0x096f, B:670:0x0946, B:672:0x0956, B:686:0x09b8, B:687:0x09c1, B:689:0x09d7, B:690:0x09e3, B:692:0x09f9, B:694:0x0a0b, B:695:0x0a50, B:696:0x0a5c, B:698:0x0a71, B:699:0x0ad0, B:700:0x0ad8, B:702:0x0aee, B:703:0x0b32, B:705:0x0b45, B:706:0x0b7b, B:708:0x0b86, B:710:0x0b96, B:712:0x0b9c), top: B:819:0x04ae }] */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x0c94  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x0ca9  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x0cab  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x0cf4  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:797:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:812:0x02df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:820:0x0469 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v44 */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r38, android.view.View r39, android.view.ViewGroup r40) {
        /*
            Method dump skipped, instructions count: 3416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.bk.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        SnsMethodCalculate.markStartTimeMs("initCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "adapter initCursor", null);
        c();
        q();
        SnsMethodCalculate.markEndTimeMs("initCursor", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public synchronized void onNotifyChange(String str, ht4.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        f();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onNotifyChange: ", null);
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    @Override // com.tencent.mm.ui.r9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q() {
        /*
            r11 = this;
            java.lang.String r0 = "resetCursor"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.storage.r1 r2 = com.tencent.mm.plugin.sns.model.l4.Qb()
            int r2 = r2.r1()
            com.tencent.mm.plugin.sns.ui.SnsMsgUI r3 = r11.f158165x
            java.lang.String r4 = "MicroMsg.SnsMsgUI"
            r5 = 0
            if (r2 <= 0) goto L40
            int r6 = com.tencent.mm.plugin.sns.ui.SnsMsgUI.f157492p0
            java.lang.String r6 = "access$1800"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.SnsMsgUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            boolean r8 = r3.f157503q
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            if (r8 != 0) goto L40
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "adapter resetCursor unReadCount = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r6)
            com.tencent.mm.plugin.sns.storage.r1 r4 = com.tencent.mm.plugin.sns.model.l4.Qb()
            android.database.Cursor r4 = r4.e1()
            r11.s(r4)
            goto L86
        L40:
            com.tencent.mm.plugin.sns.storage.r1 r6 = com.tencent.mm.plugin.sns.model.l4.Qb()
            int r6 = r6.R0(r5)
            r11.f158157p = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "adapter resetCursor totalCount = %d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r6)
            com.tencent.mm.plugin.sns.storage.r1 r4 = com.tencent.mm.plugin.sns.model.l4.Qb()
            int r6 = r11.f158156o
            r4.getClass()
            java.lang.String r7 = "getCursor"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.storage.SnsCommentStorage"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "select *, rowid from SnsComment where isSend = 0 order by createTime desc LIMIT "
            r9.<init>(r10)
            r4.d1()
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            ht4.i0 r4 = r4.f156381d
            r9 = 0
            android.database.Cursor r4 = r4.j(r6, r9)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            r11.s(r4)
        L86:
            boolean r4 = r3.D
            if (r4 == 0) goto L8f
            boolean r3 = r3.C
            if (r3 != 0) goto L8f
            r2 = r5
        L8f:
            r11.u(r2)
            r11.notifyDataSetChanged()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.bk.q():void");
    }

    public int t() {
        SnsMethodCalculate.markStartTimeMs("addShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        if (!H()) {
            int i16 = this.f158156o + 10;
            this.f158156o = i16;
            int i17 = this.f158157p;
            if (i16 <= i17) {
                SnsMethodCalculate.markEndTimeMs("addShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
                return 10;
            }
            this.f158156o = i17;
            int i18 = i17 % 10;
            SnsMethodCalculate.markEndTimeMs("addShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
            return i18;
        }
        int i19 = SnsMsgUI.f157492p0;
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        SnsMsgUI snsMsgUI = this.f158165x;
        View view = snsMsgUI.f157497h;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        if (view.getParent() != null) {
            ListView listView = snsMsgUI.f157494e;
            SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            View view2 = snsMsgUI.f157497h;
            SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            listView.removeFooterView(view2);
        }
        SnsMethodCalculate.markEndTimeMs("addShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0414  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u(int r31) {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.bk.u(int):void");
    }

    public boolean v(String str) {
        SnsMethodCalculate.markStartTimeMs("checkSnsIdHadEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        Map map = this.f158163v;
        boolean z16 = false;
        if (map != null && !com.tencent.mm.sdk.platformtools.x8.K0(str) && ((HashMap) map).get(str) != null && ((Integer) ((HashMap) map).get(str)).intValue() == 1) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkSnsIdHadEnableAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return z16;
    }

    public boolean w(String str) {
        SnsMethodCalculate.markStartTimeMs("checkSnsIdHadForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        Map map = this.f158163v;
        boolean z16 = false;
        if (map != null && !com.tencent.mm.sdk.platformtools.x8.K0(str) && ((HashMap) map).get(str) != null && ((Integer) ((HashMap) map).get(str)).intValue() == 2) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkSnsIdHadForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return z16;
    }

    public com.tencent.mm.plugin.sns.storage.q1 x(com.tencent.mm.plugin.sns.storage.q1 q1Var, Cursor cursor) throws Exception {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        if (q1Var == null) {
            q1Var = new com.tencent.mm.plugin.sns.storage.q1();
        }
        q1Var.convertFrom(cursor);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return q1Var;
    }

    public int y() {
        SnsMethodCalculate.markStartTimeMs("getShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        int i16 = this.f158156o;
        SnsMethodCalculate.markEndTimeMs("getShowCount", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        return i16;
    }

    public final void z(MMImageView mMImageView) {
        SnsMethodCalculate.markStartTimeMs("hideThumbView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
        mMImageView.setTag(null);
        mMImageView.setVisibility(8);
        mMImageView.setImageBitmap(null);
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("removeImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        int iHashCode = mMImageView.hashCode();
        CopyOnWriteArraySet copyOnWriteArraySet = i1VarNa.f154491i;
        Iterator it = copyOnWriteArraySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.tencent.mm.plugin.sns.model.b2 b2Var = (com.tencent.mm.plugin.sns.model.b2) it.next();
            if (iHashCode == b2Var.a()) {
                copyOnWriteArraySet.remove(b2Var);
                break;
            }
        }
        ((ConcurrentHashMap) i1VarNa.f154487e).remove(Integer.valueOf(iHashCode));
        SnsMethodCalculate.markEndTimeMs("removeImageViewToKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("hideThumbView", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter");
    }
}
