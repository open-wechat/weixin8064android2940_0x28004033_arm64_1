package jz3;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.AsyncTextView;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter;
import com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemHeader;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.p5;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.ui.lk;

/* loaded from: classes4.dex */
public abstract class w1 extends LinearLayout {
    public static final n1 F = new n1(null);
    public static final oh5.g G = oh5.h.a(y0.f285191d);
    public static final oh5.g H = oh5.h.a(a1.f284907d);
    public static final oh5.g I = oh5.h.a(m1.f285044d);

    /* renamed from: J */
    public static final oh5.g f285150J;
    public static final oh5.g K;
    public static final oh5.g L;
    public static final oh5.g M;
    public static final oh5.g N;
    public static final oh5.g P;
    public static final oh5.g Q;
    public static final oh5.g R;
    public static final oh5.g S;
    public static final oh5.g T;
    public View A;
    public LinearLayout B;
    public final ImproveItemHeader C;
    public final ImproveItemFooter D;
    public final View E;

    /* renamed from: d */
    public final androidx.lifecycle.y f285151d;

    /* renamed from: e */
    public ViewGroup f285152e;

    /* renamed from: f */
    public final oh5.g f285153f;

    /* renamed from: g */
    public final oh5.g f285154g;

    /* renamed from: h */
    public final oh5.g f285155h;

    /* renamed from: i */
    public final oh5.g f285156i;

    /* renamed from: m */
    public final oh5.g f285157m;

    /* renamed from: n */
    public final oh5.g f285158n;

    /* renamed from: o */
    public final LinearLayout f285159o;

    /* renamed from: p */
    public TextView f285160p;

    /* renamed from: q */
    public final oh5.g f285161q;

    /* renamed from: r */
    public View f285162r;

    /* renamed from: s */
    public View f285163s;

    /* renamed from: t */
    public View f285164t;

    /* renamed from: u */
    public View f285165u;

    /* renamed from: v */
    public View f285166v;

    /* renamed from: w */
    public View f285167w;

    /* renamed from: x */
    public View f285168x;

    /* renamed from: y */
    public View f285169y;

    /* renamed from: z */
    public View f285170z;

    static {
        oh5.h.a(l1.f285038d);
        f285150J = oh5.h.a(b1.f284925d);
        K = oh5.h.a(f1.f284963d);
        L = oh5.h.a(k1.f285034d);
        M = oh5.h.a(g1.f284976d);
        oh5.h.a(h1.f284988d);
        N = oh5.h.a(c1.f284942d);
        P = oh5.h.a(e1.f284951d);
        Q = oh5.h.a(i1.f285005d);
        R = oh5.h.a(d1.f284947d);
        S = oh5.h.a(z0.f285201d);
        T = oh5.h.a(j1.f285021d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w1(Context context) {
        int i16;
        String str;
        int i17;
        int i18;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f285151d = (androidx.lifecycle.y) context;
        this.f285153f = oh5.h.a(new o1(context));
        this.f285154g = oh5.h.a(new u1(context));
        this.f285155h = oh5.h.a(new t1(context));
        this.f285156i = oh5.h.a(new s1(context, this));
        this.f285157m = oh5.h.a(new v1(context));
        this.f285158n = oh5.h.a(new r1(context));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f285159o = linearLayout;
        this.f285161q = oh5.h.a(new q1(context));
        this.f285162r = new ViewStub(context);
        this.f285163s = new ViewStub(context);
        this.f285164t = new ViewStub(context);
        this.f285165u = new ViewStub(context);
        this.f285166v = new ViewStub(context);
        this.f285167w = new ViewStub(context);
        this.f285168x = new ViewStub(context);
        this.f285169y = new ViewStub(context);
        this.f285170z = new ViewStub(context);
        this.A = new ViewStub(context);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setId(R.id.n94);
        this.B = linearLayout2;
        ImproveItemHeader improveItemHeader = new ImproveItemHeader(context);
        this.C = improveItemHeader;
        ImproveItemFooter improveItemFooter = new ImproveItemFooter(context);
        this.D = improveItemFooter;
        View view = new View(context);
        this.E = view;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("setupSelfAttribute", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        setId(R.id.n9a);
        setOrientation(1);
        SnsMethodCalculate.markStartTimeMs("getParent_Layout_Padding_Top", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getParent_Layout_Padding_Top$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        oh5.g gVar = Q;
        SnsMethodCalculate.markEndTimeMs("access$getParent_Layout_Padding_Top$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        int iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getParent_Layout_Padding_Top", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        setPadding(0, iIntValue, 0, 0);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SnsMethodCalculate.markEndTimeMs("setupSelfAttribute", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markStartTimeMs("buildItemView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markStartTimeMs("buildHeaderLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        oh5.l lVar = new oh5.l(improveItemHeader, new LinearLayout.LayoutParams(-1, -2));
        SnsMethodCalculate.markEndTimeMs("buildHeaderLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        j(this, lVar, null, 2, null);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setClipChildren(false);
        linearLayout3.setClipToPadding(false);
        this.f285152e = linearLayout3;
        linearLayout3.setId(R.id.n95);
        linearLayout3.setOrientation(0);
        n1 n1Var = F;
        linearLayout3.setPadding(n1Var.c(), 0, n1Var.c(), 0);
        SnsMethodCalculate.markStartTimeMs("buildAvatar", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        getAvatarImage().setId(R.id.od);
        getAvatarImage().setImageResource(R.drawable.bhm);
        SnsAvatarImageView avatarImage = getAvatarImage();
        SnsMethodCalculate.markStartTimeMs("access$getAvatar_Description", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("getAvatar_Description", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getAvatar_Description$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        oh5.g gVar2 = G;
        SnsMethodCalculate.markEndTimeMs("access$getAvatar_Description$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        CharSequence charSequence = (String) ((oh5.n) gVar2).getValue();
        SnsMethodCalculate.markEndTimeMs("getAvatar_Description", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markEndTimeMs("access$getAvatar_Description", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        avatarImage.setContentDescription(charSequence);
        getAvatarImage().setPadding(n1Var.e(), n1Var.e(), n1Var.e(), n1Var.e());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n1Var.a(), n1Var.a());
        layoutParams.setMargins(0, 0, 0, 0);
        oh5.l lVar2 = new oh5.l(getAvatarImage(), layoutParams);
        SnsMethodCalculate.markEndTimeMs("buildAvatar", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar2, linearLayout3);
        SnsMethodCalculate.markStartTimeMs("buildRightPanelLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        boolean z16 = com.tencent.mm.plugin.sns.ui.improve.component.m.f159050d;
        SnsMethodCalculate.markEndTimeMs("access$getEnableLargeUI$cp", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("getRightPanelLayoutWidth", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
        if (z16) {
            int iD = n1Var.d();
            SnsMethodCalculate.markEndTimeMs("getRightPanelLayoutWidth", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
            i16 = iD;
        } else {
            SnsMethodCalculate.markEndTimeMs("getRightPanelLayoutWidth", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
            i16 = -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.TimelineItemBuild", "buildRightPanelLayout: width=" + i16 + ", enableLargeUI:" + z16, null);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i16, -2);
        layoutParams2.setMarginStart(n1Var.f());
        oh5.l lVar3 = new oh5.l(getRightPanelLayout(), layoutParams2);
        SnsMethodCalculate.markEndTimeMs("buildRightPanelLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar3, linearLayout3);
        SnsMethodCalculate.markStartTimeMs("setupRightPanelDetailLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markStartTimeMs("buildNickNameLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        getNickNameText().setId(R.id.kbq);
        getNickNameText().setTextColor(is4.a.d(getContext(), R.color.fp));
        getNickNameText().setTextSize(0, is4.a.p(getContext(), R.dimen.ia));
        getNickNameText().setSingleLine(true);
        getNickNameText().setEllipsize(TextUtils.TruncateAt.END);
        getNickNameText().setClickable(true);
        getNickNameText().setOnTouchListener(new p5());
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams3.f6581q = 0;
        layoutParams3.f6583s = 0;
        layoutParams3.f6568h = 0;
        layoutParams3.setMargins(0, n1Var.e(), is4.a.h(getContext(), R.dimen.j8), 0);
        getRightPanelLayout().addView(getNickNameText(), layoutParams3);
        SnsMethodCalculate.markEndTimeMs("buildNickNameLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markStartTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z17 = b04.a.f10579c;
        SnsMethodCalculate.markEndTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        if (z17) {
            SnsMethodCalculate.markStartTimeMs("buildDebugTextView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            str = "access$getEnableLargeUI$cp";
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-1, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = n1Var.h();
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = n1Var.h();
            layoutParams4.f6570i = R.id.kbq;
            oh5.l lVar4 = new oh5.l(getDebugLabel(), layoutParams4);
            SnsMethodCalculate.markEndTimeMs("buildDebugTextView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            i(lVar4, getRightPanelLayout());
        } else {
            str = "access$getEnableLargeUI$cp";
        }
        SnsMethodCalculate.markStartTimeMs("buildContentTextView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        getContentText().setId(R.id.cuf);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(-1, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = m(3);
        layoutParams5.f6581q = 0;
        SnsMethodCalculate.markStartTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z18 = b04.a.f10579c;
        SnsMethodCalculate.markEndTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        if (z18) {
            layoutParams5.f6570i = R.id.n97;
        } else {
            layoutParams5.f6570i = R.id.kbq;
        }
        getContentText().setStateChangeListener(new p1());
        oh5.l lVar5 = new oh5.l(getContentText(), layoutParams5);
        SnsMethodCalculate.markEndTimeMs("buildContentTextView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar5, getRightPanelLayout());
        SnsMethodCalculate.markStartTimeMs("processCustomLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        oh5.l lVarK = k();
        if (getViewType() != 6) {
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) lVarK.f319908e;
            SnsMethodCalculate.markStartTimeMs("getMiddle_Padding", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getMiddle_Padding$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            oh5.g gVar3 = M;
            SnsMethodCalculate.markEndTimeMs("access$getMiddle_Padding$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            int iIntValue2 = ((Number) ((oh5.n) gVar3).getValue()).intValue();
            SnsMethodCalculate.markEndTimeMs("getMiddle_Padding", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
            i17 = 0;
            layoutParams6.setMargins(0, iIntValue2, 0, n1Var.h());
        } else {
            i17 = 0;
        }
        ((View) lVarK.f319907d).setId(R.id.n96);
        ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) lVarK.f319908e;
        layoutParams7.f6581q = i17;
        layoutParams7.f6570i = R.id.cuf;
        SnsMethodCalculate.markEndTimeMs("processCustomLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVarK, getRightPanelLayout());
        SnsMethodCalculate.markStartTimeMs("buildFeedAboutLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        LinearLayout linearLayout4 = new LinearLayout(getContext());
        linearLayout4.setOrientation(1);
        linearLayout4.setGravity(16);
        linearLayout4.addView(this.f285162r);
        linearLayout4.addView(this.f285170z);
        linearLayout4.addView(this.f285168x);
        linearLayout4.addView(this.f285169y);
        linearLayout4.addView(this.A);
        linearLayout4.addView(this.f285164t);
        linearLayout4.setId(R.id.n98);
        ConstraintLayout.LayoutParams layoutParams8 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams8.f6560d = 0;
        layoutParams8.f6570i = R.id.n96;
        oh5.l lVar6 = new oh5.l(linearLayout4, layoutParams8);
        SnsMethodCalculate.markEndTimeMs("buildFeedAboutLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar6, getRightPanelLayout());
        SnsMethodCalculate.markStartTimeMs("buildBottomLineLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        String str2 = str;
        TextView textViewL = l(this, true, R.color.FG_2, R.dimen.j4, true, 0, 0, null, 112, null);
        this.f285160p = textViewL;
        linearLayout.addView(textViewL, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.f285163s);
        linearLayout.addView(this.f285166v);
        linearLayout.addView(this.f285165u);
        linearLayout.addView(this.f285167w);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setGravity(16);
        relativeLayout.setId(R.id.n93);
        getCommentImage().setId(R.id.r2);
        getCommentImage().setImageDrawable(lk.d(getContext(), R.attr.iu));
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(m(32), m(20));
        layoutParams9.setMargins(m(10), 0, 0, 0);
        layoutParams9.addRule(21, -1);
        layoutParams9.addRule(15, -1);
        relativeLayout.addView(getCommentImage(), layoutParams9);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.setMarginEnd(is4.a.h(getContext(), R.dimen.db));
        layoutParams10.addRule(15, -1);
        relativeLayout.addView(linearLayout, layoutParams10);
        ConstraintLayout.LayoutParams layoutParams11 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams11.f6560d = 0;
        layoutParams11.f6566g = 0;
        layoutParams11.f6570i = R.id.n98;
        layoutParams11.setMargins(0, n1Var.g(), 0, 0);
        oh5.l lVar7 = new oh5.l(relativeLayout, layoutParams11);
        SnsMethodCalculate.markEndTimeMs("buildBottomLineLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar7, getRightPanelLayout());
        SnsMethodCalculate.markStartTimeMs("buildCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ConstraintLayout.LayoutParams layoutParams12 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams12.f6560d = 0;
        layoutParams12.f6566g = 0;
        layoutParams12.f6570i = R.id.n93;
        oh5.l lVar8 = new oh5.l(this.B, layoutParams12);
        SnsMethodCalculate.markEndTimeMs("buildCommentView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar8, getRightPanelLayout());
        SnsMethodCalculate.markStartTimeMs("buildTip", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ConstraintLayout.LayoutParams layoutParams13 = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams13.f6560d = 0;
        layoutParams13.f6566g = 0;
        layoutParams13.f6570i = R.id.n94;
        oh5.l lVar9 = new oh5.l(improveItemFooter, layoutParams13);
        SnsMethodCalculate.markEndTimeMs("buildTip", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        i(lVar9, getRightPanelLayout());
        SnsMethodCalculate.markEndTimeMs("setupRightPanelDetailLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markStartTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs(str2, "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        boolean z19 = com.tencent.mm.plugin.sns.ui.improve.component.m.f159050d;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        SnsMethodCalculate.markEndTimeMs("getEnableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC$Companion");
        SnsMethodCalculate.markStartTimeMs("getContentLayoutParams", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
        int i19 = z19 ? -2 : -1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.TimelineItemBuild", "getContentLayoutParams: enableLargeUI=" + z19 + ", lp width:" + i19, null);
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(i19, -2);
        if (z19) {
            i18 = 1;
            layoutParams14.gravity = 1;
        } else {
            i18 = 1;
            layoutParams14.gravity = 0;
        }
        SnsMethodCalculate.markEndTimeMs("getContentLayoutParams", "com.tencent.mm.plugin.sns.ui.improve.item.large.IImproveEnableLargeUI");
        j(this, new oh5.l(linearLayout3, layoutParams14), null, 2, null);
        SnsMethodCalculate.markStartTimeMs("buildDivider", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        view.setBackgroundColor(is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.BW_90));
        LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-1, i18);
        layoutParams15.setMargins(0, yz3.s.f440704d.b(), 0, 0);
        oh5.l lVar10 = new oh5.l(view, layoutParams15);
        SnsMethodCalculate.markEndTimeMs("buildDivider", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        j(this, lVar10, null, 2, null);
        SnsMethodCalculate.markEndTimeMs("buildItemView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.TimelineItemBuild", "buildItemView cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    public static /* synthetic */ void j(w1 w1Var, oh5.l lVar, ViewGroup viewGroup, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("addCustomView$default", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCustomView");
            SnsMethodCalculate.markEndTimeMs("addCustomView$default", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            throw unsupportedOperationException;
        }
        if ((i16 & 2) != 0) {
            viewGroup = w1Var;
        }
        w1Var.i(lVar, viewGroup);
        SnsMethodCalculate.markEndTimeMs("addCustomView$default", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public static TextView l(w1 w1Var, boolean z16, int i16, int i17, boolean z17, int i18, int i19, String contentDescription, int i26, Object obj) {
        SnsMethodCalculate.markStartTimeMs("createImproveTextView$default", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createImproveTextView");
            SnsMethodCalculate.markEndTimeMs("createImproveTextView$default", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            throw unsupportedOperationException;
        }
        if ((i26 & 8) != 0) {
            z17 = true;
        }
        if ((i26 & 16) != 0) {
            i18 = -1;
        }
        if ((i26 & 32) != 0) {
            i19 = 0;
        }
        if ((i26 & 64) != 0) {
            contentDescription = "";
        }
        w1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("createImproveTextView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(contentDescription, "contentDescription");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.TimelineItemBuild", "createImproveTextView: ", null);
        ImproveTextView improveTextView = new ImproveTextView(w1Var.getContext());
        if (z16) {
            improveTextView.setSingleLine();
        }
        improveTextView.setTextColor(is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, i16));
        if (z17) {
            SnsMethodCalculate.markStartTimeMs("setSpecialTextSize", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
            improveTextView.setTextSize(0, Math.min(is4.a.f(w1Var.getContext(), i17) * is4.a.t(w1Var.getContext()), is4.a.p(w1Var.getContext(), i17)));
            SnsMethodCalculate.markEndTimeMs("setSpecialTextSize", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        } else {
            improveTextView.setTextSize(0, is4.a.p(w1Var.getContext(), i17));
        }
        if (i18 > 0) {
            improveTextView.setId(i18);
        }
        if (i19 != 0) {
            improveTextView.setBackgroundResource(i19);
        }
        if (!kotlin.jvm.internal.o.b(contentDescription, "")) {
            improveTextView.setContentDescription(contentDescription);
        }
        SnsMethodCalculate.markEndTimeMs("createImproveTextView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markEndTimeMs("createImproveTextView$default", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return improveTextView;
    }

    public final View getAddressStub() {
        SnsMethodCalculate.markStartTimeMs("getAddressStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285163s;
        SnsMethodCalculate.markEndTimeMs("getAddressStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getAppNameStub() {
        SnsMethodCalculate.markStartTimeMs("getAppNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285168x;
        SnsMethodCalculate.markEndTimeMs("getAppNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final SnsAvatarImageView getAvatarImage() {
        SnsMethodCalculate.markStartTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsAvatarImageView snsAvatarImageView = (SnsAvatarImageView) ((oh5.n) this.f285153f).getValue();
        SnsMethodCalculate.markEndTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return snsAvatarImageView;
    }

    public final LinearLayout getCommentContainer() {
        SnsMethodCalculate.markStartTimeMs("getCommentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        LinearLayout linearLayout = this.B;
        SnsMethodCalculate.markEndTimeMs("getCommentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return linearLayout;
    }

    public final ImageView getCommentImage() {
        SnsMethodCalculate.markStartTimeMs("getCommentImage", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ImageView imageView = (ImageView) ((oh5.n) this.f285161q).getValue();
        SnsMethodCalculate.markEndTimeMs("getCommentImage", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return imageView;
    }

    public final ViewGroup getContentContainer() {
        SnsMethodCalculate.markStartTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ViewGroup viewGroup = this.f285152e;
        SnsMethodCalculate.markEndTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return viewGroup;
    }

    public final ImproveContentView getContentText() {
        SnsMethodCalculate.markStartTimeMs("getContentText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ImproveContentView improveContentView = (ImproveContentView) ((oh5.n) this.f285158n).getValue();
        SnsMethodCalculate.markEndTimeMs("getContentText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return improveContentView;
    }

    public final ImproveTextView getDebugLabel() {
        SnsMethodCalculate.markStartTimeMs("getDebugLabel", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ImproveTextView improveTextView = (ImproveTextView) ((oh5.n) this.f285156i).getValue();
        SnsMethodCalculate.markEndTimeMs("getDebugLabel", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return improveTextView;
    }

    public final View getDelIconStub() {
        SnsMethodCalculate.markStartTimeMs("getDelIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285167w;
        SnsMethodCalculate.markEndTimeMs("getDelIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getDivider() {
        SnsMethodCalculate.markStartTimeMs("getDivider", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.E;
        SnsMethodCalculate.markEndTimeMs("getDivider", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getFestivalStub() {
        SnsMethodCalculate.markStartTimeMs("getFestivalStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.A;
        SnsMethodCalculate.markEndTimeMs("getFestivalStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getGameAboutStub() {
        SnsMethodCalculate.markStartTimeMs("getGameAboutStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285162r;
        SnsMethodCalculate.markEndTimeMs("getGameAboutStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getGroupImageStub() {
        SnsMethodCalculate.markStartTimeMs("getGroupImageStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285165u;
        SnsMethodCalculate.markEndTimeMs("getGroupImageStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final ImproveItemFooter getItemFooter() {
        SnsMethodCalculate.markStartTimeMs("getItemFooter", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markEndTimeMs("getItemFooter", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return this.D;
    }

    public final ImproveItemHeader getItemHeader() {
        SnsMethodCalculate.markStartTimeMs("getItemHeader", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markEndTimeMs("getItemHeader", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return this.C;
    }

    public final androidx.lifecycle.y getLifecycleOwner() {
        SnsMethodCalculate.markStartTimeMs("getLifecycleOwner", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        SnsMethodCalculate.markEndTimeMs("getLifecycleOwner", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return this.f285151d;
    }

    public final ViewGroup.LayoutParams getMatchWidthWrapHeightParams() {
        SnsMethodCalculate.markStartTimeMs("getMatchWidthWrapHeightParams", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        SnsMethodCalculate.markEndTimeMs("getMatchWidthWrapHeightParams", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return layoutParams;
    }

    public final AsyncTextView getNickNameText() {
        SnsMethodCalculate.markStartTimeMs("getNickNameText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        AsyncTextView asyncTextView = (AsyncTextView) ((oh5.n) this.f285155h).getValue();
        SnsMethodCalculate.markEndTimeMs("getNickNameText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return asyncTextView;
    }

    public final TextView getPublishTimeText() {
        SnsMethodCalculate.markStartTimeMs("getPublishTimeText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        TextView textView = this.f285160p;
        SnsMethodCalculate.markEndTimeMs("getPublishTimeText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return textView;
    }

    public final ConstraintLayout getRightPanelLayout() {
        SnsMethodCalculate.markStartTimeMs("getRightPanelLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        ConstraintLayout constraintLayout = (ConstraintLayout) ((oh5.n) this.f285154g).getValue();
        SnsMethodCalculate.markEndTimeMs("getRightPanelLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return constraintLayout;
    }

    public final View getShopNameStub() {
        SnsMethodCalculate.markStartTimeMs("getShopNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285169y;
        SnsMethodCalculate.markEndTimeMs("getShopNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getStarIconStub() {
        SnsMethodCalculate.markStartTimeMs("getStarIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285166v;
        SnsMethodCalculate.markEndTimeMs("getStarIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final LinearLayout getSubLayout() {
        SnsMethodCalculate.markStartTimeMs("getSubLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        LinearLayout linearLayout = this.f285159o;
        SnsMethodCalculate.markEndTimeMs("getSubLayout", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return linearLayout;
    }

    public abstract int getViewType();

    public final d04.i getWeComTagImage() {
        SnsMethodCalculate.markStartTimeMs("getWeComTagImage", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        d04.i iVar = (d04.i) ((oh5.n) this.f285157m).getValue();
        SnsMethodCalculate.markEndTimeMs("getWeComTagImage", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return iVar;
    }

    public final View getWeappView() {
        SnsMethodCalculate.markStartTimeMs("getWeappView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285170z;
        SnsMethodCalculate.markEndTimeMs("getWeappView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final View getWithFriendStub() {
        SnsMethodCalculate.markStartTimeMs("getWithFriendStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        View view = this.f285164t;
        SnsMethodCalculate.markEndTimeMs("getWithFriendStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return view;
    }

    public final void i(oh5.l pair, ViewGroup view) {
        SnsMethodCalculate.markStartTimeMs("addCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(pair, "pair");
        kotlin.jvm.internal.o.g(view, "view");
        view.addView((View) pair.f319907d, (ViewGroup.LayoutParams) pair.f319908e);
        SnsMethodCalculate.markEndTimeMs("addCustomView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public abstract oh5.l k();

    public final int m(int i16) {
        SnsMethodCalculate.markStartTimeMs("dip", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, i16);
        SnsMethodCalculate.markEndTimeMs("dip", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        return iB;
    }

    public abstract String name();

    public final void setAddressStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setAddressStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285163s = view;
        SnsMethodCalculate.markEndTimeMs("setAddressStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setAppNameStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setAppNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285168x = view;
        SnsMethodCalculate.markEndTimeMs("setAppNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setCommentContainer(LinearLayout linearLayout) {
        SnsMethodCalculate.markStartTimeMs("setCommentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(linearLayout, "<set-?>");
        this.B = linearLayout;
        SnsMethodCalculate.markEndTimeMs("setCommentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setContentContainer(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        this.f285152e = viewGroup;
        SnsMethodCalculate.markEndTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setDelIconStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setDelIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285167w = view;
        SnsMethodCalculate.markEndTimeMs("setDelIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setFestivalStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setFestivalStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.A = view;
        SnsMethodCalculate.markEndTimeMs("setFestivalStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setGameAboutStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setGameAboutStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285162r = view;
        SnsMethodCalculate.markEndTimeMs("setGameAboutStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setGroupImageStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setGroupImageStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285165u = view;
        SnsMethodCalculate.markEndTimeMs("setGroupImageStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setPublishTimeText(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("setPublishTimeText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        this.f285160p = textView;
        SnsMethodCalculate.markEndTimeMs("setPublishTimeText", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setShopNameStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setShopNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285169y = view;
        SnsMethodCalculate.markEndTimeMs("setShopNameStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setStarIconStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setStarIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285166v = view;
        SnsMethodCalculate.markEndTimeMs("setStarIconStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setWeappView(View view) {
        SnsMethodCalculate.markStartTimeMs("setWeappView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285170z = view;
        SnsMethodCalculate.markEndTimeMs("setWeappView", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }

    public final void setWithFriendStub(View view) {
        SnsMethodCalculate.markStartTimeMs("setWithFriendStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f285164t = view;
        SnsMethodCalculate.markEndTimeMs("setWithFriendStub", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
    }
}
