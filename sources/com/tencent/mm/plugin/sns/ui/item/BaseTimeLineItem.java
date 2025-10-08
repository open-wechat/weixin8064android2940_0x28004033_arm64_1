package com.tencent.mm.plugin.sns.ui.item;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.storage.p2;
import com.tencent.mm.plugin.sns.storage.q2;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.AsyncNormalTextView;
import com.tencent.mm.plugin.sns.ui.AsyncTextView;
import com.tencent.mm.plugin.sns.ui.MaskTextView;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.SnsLikesTextView;
import com.tencent.mm.plugin.sns.ui.SnsTranslateResultView;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.qw;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.StoryAvatarDotsView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import qo4.q1;
import vr.v1;
import wq4.d8;
import wq4.mv5;
import wq4.r84;

/* loaded from: classes4.dex */
public abstract class BaseTimeLineItem {

    /* renamed from: d */
    public boolean f159340d;

    /* renamed from: e */
    public yu3.b f159341e;

    /* renamed from: f */
    public Activity f159342f;

    /* renamed from: g */
    public int f159343g;

    /* renamed from: h */
    public pp f159344h;

    /* renamed from: m */
    public ViewGroup f159346m;

    /* renamed from: n */
    public StoryAvatarDotsView f159347n;

    /* renamed from: o */
    public uz3.f f159348o;

    /* renamed from: r */
    public final boolean f159351r;

    /* renamed from: s */
    public final com.tencent.mm.pluginsdk.ui.span.a f159352s;

    /* renamed from: i */
    public boolean f159345i = false;

    /* renamed from: p */
    public ArrayList f159349p = new ArrayList();

    /* renamed from: q */
    public di5.a f159350q = null;

    public static abstract class BaseViewHolder implements uz3.r {
        public qw A;
        public StoryAvatarDotsView A0;
        public RelativeLayout B;
        public ViewGroup B0;
        public TextView C;
        public TextView D;
        public ViewStub D0;
        public WeImageView E;
        public TextView E0;
        public TextView F;
        public TextView F0;
        public ViewGroup G;
        public View G0;
        public TextView H;
        public TextView I;

        /* renamed from: J */
        public TextView f159353J;
        public View K;
        public ImageView L;
        public View M;
        public LinearLayout N;
        public SnsLikesTextView O;
        public LinearLayout Q;
        public LinearLayout R;
        public View S;
        public PhotosContent T;
        public View U;
        public ViewStub V;
        public ViewStub X;
        public TextView Y;

        /* renamed from: a0 */
        public ViewStub f159355a0;

        /* renamed from: b */
        public int f159356b;

        /* renamed from: b0 */
        public ViewStub f159357b0;

        /* renamed from: c */
        public int f159358c;

        /* renamed from: d */
        public String f159360d;

        /* renamed from: d0 */
        public View f159361d0;

        /* renamed from: e */
        public long f159362e;

        /* renamed from: f */
        public boolean f159364f;

        /* renamed from: g */
        public String f159366g;

        /* renamed from: g0 */
        public com.tencent.mm.contact.l f159367g0;

        /* renamed from: h */
        public int f159368h;

        /* renamed from: h0 */
        public r84 f159369h0;

        /* renamed from: i */
        public View f159370i;

        /* renamed from: i0 */
        public SnsInfo f159371i0;
        public boolean isAd;

        /* renamed from: j */
        public SnsAvatarImageView f159372j;

        /* renamed from: j0 */
        public View f159373j0;

        /* renamed from: k */
        public AsyncTextView f159374k;

        /* renamed from: k0 */
        public ViewGroup f159375k0;

        /* renamed from: l */
        public ImageView f159376l;

        /* renamed from: l0 */
        public ViewGroup f159377l0;

        /* renamed from: m */
        public AsyncNormalTextView f159378m;

        /* renamed from: m0 */
        public BaseTimeLineItem f159379m0;

        /* renamed from: n */
        public SnsTranslateResultView f159380n;

        /* renamed from: n0 */
        public ViewStub f159381n0;

        /* renamed from: o */
        public LinearLayout f159382o;

        /* renamed from: o0 */
        public View f159383o0;

        /* renamed from: p */
        public ViewStub f159384p;

        /* renamed from: p0 */
        public TextView f159385p0;

        /* renamed from: q0 */
        public MaskTextView f159387q0;

        /* renamed from: r */
        public TextView f159388r;

        /* renamed from: r0 */
        public View f159389r0;

        /* renamed from: s */
        public ViewStub f159390s;

        /* renamed from: s0 */
        public TextView f159391s0;
        public SnsObject snsobj;

        /* renamed from: t */
        public View f159392t;

        /* renamed from: t0 */
        public ViewStub f159393t0;
        public TimeLineObject timeLineObject;

        /* renamed from: u */
        public View f159394u;

        /* renamed from: u0 */
        public View f159395u0;

        /* renamed from: v */
        public TagImageView f159396v;

        /* renamed from: v0 */
        public View f159397v0;

        /* renamed from: w */
        public ImageView f159398w;

        /* renamed from: w0 */
        public volatile boolean f159399w0;

        /* renamed from: x */
        public TextView f159400x;

        /* renamed from: x0 */
        public ViewGroup f159401x0;

        /* renamed from: y */
        public TextView f159402y;

        /* renamed from: z0 */
        public ViewStub f159405z0;

        /* renamed from: a */
        public String f159354a = "";

        /* renamed from: q */
        public boolean f159386q = false;

        /* renamed from: z */
        public int f159404z = 0;
        public boolean P = false;
        public boolean W = false;
        public boolean Z = false;

        /* renamed from: c0 */
        public boolean f159359c0 = false;

        /* renamed from: e0 */
        public boolean f159363e0 = false;

        /* renamed from: f0 */
        public f9 f159365f0 = new f9();

        /* renamed from: y0 */
        public boolean f159403y0 = false;
        public boolean C0 = false;

        public static /* synthetic */ StoryAvatarDotsView a(BaseViewHolder baseViewHolder) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder");
            StoryAvatarDotsView storyAvatarDotsView = baseViewHolder.A0;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder");
            return storyAvatarDotsView;
        }

        public String b() {
            SnsMethodCalculate.markStartTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder");
            String str = this.f159354a;
            SnsMethodCalculate.markEndTimeMs("getAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder");
            return str;
        }
    }

    public BaseTimeLineItem() {
        SnsMethodCalculate.markStartTimeMs("isEnableAdCommentExtraPadding", "com.tencent.mm.plugin.sns.data.SnsAdCommentUtil");
        boolean z16 = pw3.l0.l0(iw1.c0.clicfg_ad_enable_comment_item_extra_padding, 1) == 1;
        SnsMethodCalculate.markEndTimeMs("isEnableAdCommentExtraPadding", "com.tencent.mm.plugin.sns.data.SnsAdCommentUtil");
        this.f159351r = z16;
        this.f159352s = new uz3.b(this);
    }

    private void D(TextView textView, int i16, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("setWithContent", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        textView.setVisibility(0);
        if (i16 != 0) {
            charSequence = this.f159342f.getString(i16, charSequence);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity activity = this.f159342f;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, charSequence, textSize), TextView.BufferType.SPANNABLE);
        SnsMethodCalculate.markEndTimeMs("setWithContent", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public static /* synthetic */ void g(BaseTimeLineItem baseTimeLineItem, LinkedList linkedList) {
        baseTimeLineItem.getClass();
        SnsMethodCalculate.markStartTimeMs("lambda$checkUnreadTip$0", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        baseTimeLineItem.f159347n.setVisibility(0);
        baseTimeLineItem.u(baseTimeLineItem.f159347n, linkedList, 3);
        SnsMethodCalculate.markEndTimeMs("lambda$checkUnreadTip$0", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public static void n(BaseViewHolder baseViewHolder, vs vsVar) {
        SnsMethodCalculate.markStartTimeMs("doPOILayout", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        try {
            if (x8.K0(vsVar.E)) {
                baseViewHolder.H.setVisibility(8);
                baseViewHolder.H.setContentDescription(null);
            } else {
                baseViewHolder.H.setVisibility(0);
                baseViewHolder.H.setText(vsVar.E);
                baseViewHolder.H.setContentDescription(vsVar.E);
            }
            ViewGroup.LayoutParams layoutParams = baseViewHolder.G.getLayoutParams();
            Context context = baseViewHolder.H.getContext();
            if (vsVar.f160863q) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = is4.a.b(context, 10);
                }
                SnsInfo snsInfo = vsVar.f160842a;
                if (snsInfo != null && snsInfo.isSocialAttitudeAd()) {
                    baseViewHolder.H.setVisibility(8);
                }
            } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = is4.a.b(context, 8);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.BaseTimeLineItem", "doPOILayout, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("doPOILayout", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public static ViewStub s(BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("getImageKeeper", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        ViewStub viewStub = baseViewHolder.f159384p;
        SnsMethodCalculate.markEndTimeMs("getImageKeeper", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        return viewStub;
    }

    private void u(StoryAvatarDotsView storyAvatarDotsView, List list, int i16) {
        SnsMethodCalculate.markStartTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        storyAvatarDotsView.setIconSize(is4.a.b(this.f159342f, 20));
        storyAvatarDotsView.setIconGap(is4.a.b(this.f159342f, 24));
        if (list.size() > 0) {
            storyAvatarDotsView.setVisibility(0);
            storyAvatarDotsView.setIconLayerCount(Math.min(list.size(), i16));
            for (int i17 = 0; i17 < storyAvatarDotsView.getChildCount(); i17++) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(storyAvatarDotsView.a(i17), (String) list.get(i17), 0.1f);
                storyAvatarDotsView.a(i17).setPadding(is4.a.b(this.f159342f, 1), is4.a.b(this.f159342f, 1), is4.a.b(this.f159342f, 1), is4.a.b(this.f159342f, 1));
            }
        } else {
            storyAvatarDotsView.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean A(java.util.List r37, b65.c r38, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r39, com.tencent.mm.plugin.sns.ui.vs r40, int r41, com.tencent.mm.plugin.sns.storage.SnsInfo r42) {
        /*
            Method dump skipped, instructions count: 1615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.A(java.util.List, b65.c, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, com.tencent.mm.plugin.sns.ui.vs, int, com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    public final void B(BaseViewHolder baseViewHolder, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("setImageKeeperVisible", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (snsInfo.isAd()) {
            AsyncNormalTextView asyncNormalTextView = baseViewHolder.f159378m;
            if (asyncNormalTextView != null) {
                asyncNormalTextView.setVisibility(0);
            }
            baseViewHolder.f159382o.setLongClickable(false);
            baseViewHolder.f159382o.setOnClickListener(null);
            baseViewHolder.f159382o.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            baseViewHolder.f159382o.setBackgroundColor(Color.parseColor("#00ffffff"));
            PhotosContent photosContent = baseViewHolder.T;
            if (photosContent != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) photosContent.getLayoutParams();
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
                baseViewHolder.T.setLayoutParams(layoutParams);
            }
            if (baseViewHolder.f159363e0) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baseViewHolder.f159365f0.f158533d.getLayoutParams();
                layoutParams2.leftMargin = 0;
                layoutParams2.rightMargin = 0;
                baseViewHolder.f159365f0.f158533d.setLayoutParams(layoutParams2);
            }
        } else {
            AsyncNormalTextView asyncNormalTextView2 = baseViewHolder.f159378m;
            if (asyncNormalTextView2 != null) {
                asyncNormalTextView2.setVisibility(0);
            }
            baseViewHolder.f159382o.setLongClickable(false);
            baseViewHolder.f159382o.setOnClickListener(null);
            PhotosContent photosContent2 = baseViewHolder.T;
            if (photosContent2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) photosContent2.getLayoutParams();
                layoutParams3.leftMargin = 0;
                layoutParams3.rightMargin = 0;
                baseViewHolder.T.setLayoutParams(layoutParams3);
            }
            if (baseViewHolder.f159363e0) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) baseViewHolder.f159365f0.f158533d.getLayoutParams();
                layoutParams4.leftMargin = 0;
                layoutParams4.rightMargin = 0;
                baseViewHolder.f159365f0.f158533d.setLayoutParams(layoutParams4);
            }
            baseViewHolder.f159382o.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            baseViewHolder.f159382o.setBackgroundColor(Color.parseColor("#00ffffff"));
        }
        SnsMethodCalculate.markEndTimeMs("setImageKeeperVisible", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public final void C(MaskTextView maskTextView, b65.c cVar, int i16) throws Resources.NotFoundException {
        String str = ", ";
        SnsMethodCalculate.markStartTimeMs("setRewardList", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (cVar.b() == 0) {
            maskTextView.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("setRewardList", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
            return;
        }
        maskTextView.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int i17 = 1;
        int length = spannableStringBuilder.length() - 1;
        StringBuffer stringBuffer = new StringBuffer();
        int iB = cVar.b();
        int[] iArr = new int[iB];
        int[] iArr2 = new int[cVar.b()];
        int i18 = 0;
        boolean z16 = true;
        while (i18 < cVar.b()) {
            try {
                String str2 = (String) ((h65.j) cVar.a(i18)).a(i17);
                if (z16) {
                    spannableStringBuilder.append((CharSequence) " ");
                    stringBuffer.append(" ");
                    z16 = false;
                } else {
                    spannableStringBuilder.append((CharSequence) str);
                    stringBuffer.append(str);
                }
                int length2 = spannableStringBuilder.length();
                iArr[i18] = length2;
                iArr2[i18] = length2 + str2.length();
                stringBuffer.append(str2);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activity = this.f159342f;
                String str3 = str;
                float textSize = maskTextView.getTextSize();
                ((w90.e) xVar).getClass();
                spannableStringBuilder.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str2, textSize));
                i18++;
                str = str3;
                i17 = 1;
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.BaseTimeLineItem", "setReward error  e:%s", c4.c(e16));
            }
        }
        Drawable drawable = this.f159342f.getResources().getDrawable(R.raw.friendactivity_luckymoney_icon);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        y45.n nVar = new y45.n(drawable, 1);
        drawable.getIntrinsicHeight();
        maskTextView.getTextSize();
        is4.a.b(this.f159342f, 2);
        spannableStringBuilder.setSpan(nVar, length, length + 1, 33);
        int i19 = i16 == 10 ? 3 : 2;
        for (int i26 = 0; i26 < iB; i26++) {
            spannableStringBuilder.setSpan(new com.tencent.mm.pluginsdk.ui.span.b1((MMActivity) this.f159342f, (String) ((h65.j) cVar.a(i26)).a(0), this.f159344h.f160264v, i19), iArr[i26], iArr2[i26], 33);
        }
        maskTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        maskTextView.setOriginText(stringBuffer.toString());
        SnsMethodCalculate.markEndTimeMs("setRewardList", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        return false;
    }

    public final void F(View view, CharSequence charSequence, CharSequence charSequence2, int i16, int i17, mv5 mv5Var, vs vsVar) {
        CharSequence content;
        SnsMethodCalculate.markStartTimeMs("spanCommentTextView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (view instanceof SnsCommentCollapseLayout) {
            SnsCommentCollapseLayout snsCommentCollapseLayout = (SnsCommentCollapseLayout) view;
            int i18 = mv5Var != null ? mv5Var.f405222y : 0;
            if (vsVar != null && vsVar.f160863q && (content = snsCommentCollapseLayout.getContent()) != null && charSequence != null && content.length() != charSequence.length()) {
                m2.j("MicroMsg.BaseTimeLineItem", "clearTextLayout, type=" + i18 + ", commentLen=" + charSequence.length() + ", oldLen=" + content.length(), null);
                SnsMethodCalculate.markStartTimeMs("clearTextLayout", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
                xg0.h hVar = snsCommentCollapseLayout.f161013e.f64482d;
                hVar.f();
                View view2 = hVar.f423370l;
                view2.setWillNotDraw(false);
                hVar.f423359a = null;
                hVar.f423362d = null;
                hVar.f423361c = null;
                hVar.f423366h = false;
                view2.invalidate();
                xg0.h hVar2 = snsCommentCollapseLayout.f161012d.f64482d;
                hVar2.f();
                View view3 = hVar2.f423370l;
                view3.setWillNotDraw(false);
                hVar2.f423359a = null;
                hVar2.f423362d = null;
                hVar2.f423361c = null;
                hVar2.f423366h = false;
                view3.invalidate();
                SnsMethodCalculate.markEndTimeMs("clearTextLayout", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentCollapseLayout");
            }
            snsCommentCollapseLayout.d(charSequence, charSequence2, i16, i17, i18);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        hx3.b.f265595a.b(view, mv5Var);
        SnsMethodCalculate.markEndTimeMs("spanCommentTextView", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public void h(vs vsVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("aiReportExpose", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("aiReportExpose", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public abstract void i(ViewStub viewStub, BaseViewHolder baseViewHolder);

    /* JADX WARN: Removed duplicated region for block: B:28:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r14, int r15) {
        /*
            r13 = this;
            java.lang.String r0 = "checkReachLast"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.pp r2 = r13.f159344h
            r3 = 0
            if (r2 == 0) goto L7a
            int r2 = r2.g()
            int r2 = r2 + (-1)
            if (r2 != r15) goto L7a
            android.view.ViewGroup r15 = r14.f159401x0
            r15.setBackgroundColor(r3)
            com.tencent.mm.plugin.sns.ui.pp r15 = r13.f159344h
            if (r15 == 0) goto L33
            com.tencent.mm.plugin.sns.ui.l1 r15 = r15.f160244b
            if (r15 == 0) goto L33
            r15.getClass()
            java.lang.String r2 = "isLoadingEndVisible"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.BaseTimeLine"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            boolean r15 = r15.f159693h
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            if (r15 == 0) goto Lca
        L33:
            android.view.View r14 = r14.G0
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r15.add(r2)
            java.util.Collections.reverse(r15)
            java.lang.Object[] r6 = r15.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem"
            java.lang.String r8 = "checkReachLast"
            java.lang.String r9 = "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;I)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r5 = r14
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r15 = r15.get(r3)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            r14.setVisibility(r15)
            java.lang.String r6 = "com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem"
            java.lang.String r7 = "checkReachLast"
            java.lang.String r8 = "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;I)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r5 = r14
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
            goto Lca
        L7a:
            android.view.ViewGroup r15 = r14.f159401x0
            r2 = 2131234524(0x7f080edc, float:1.8085216E38)
            r15.setBackgroundResource(r2)
            android.view.View r14 = r14.G0
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            r2 = 8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r15.add(r2)
            java.util.Collections.reverse(r15)
            java.lang.Object[] r5 = r15.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem"
            java.lang.String r7 = "checkReachLast"
            java.lang.String r8 = "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;I)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r14
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r15 = r15.get(r3)
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r15 = r15.intValue()
            r14.setVisibility(r15)
            java.lang.String r5 = "com/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem"
            java.lang.String r6 = "checkReachLast"
            java.lang.String r7 = "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;I)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r14
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
        Lca:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.j(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int):void");
    }

    public final void k(BaseViewHolder baseViewHolder, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("checkRetryTip", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (l4.yc().a(snsInfo.field_snsId, snsInfo.getCreateTime(), snsInfo.localid)) {
            if (!baseViewHolder.C0) {
                LinearLayout linearLayout = (LinearLayout) baseViewHolder.D0.inflate();
                baseViewHolder.C0 = true;
                baseViewHolder.E0 = (TextView) linearLayout.findViewById(R.id.nal);
            }
            baseViewHolder.D0.setVisibility(0);
            baseViewHolder.f159401x0.setBackgroundColor(0);
            baseViewHolder.E0.setOnClickListener(new h(this, baseViewHolder));
        } else {
            if (baseViewHolder.C0) {
                baseViewHolder.D0.setVisibility(8);
            }
            baseViewHolder.f159401x0.setBackgroundResource(R.drawable.bfj);
        }
        SnsMethodCalculate.markEndTimeMs("checkRetryTip", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r17, com.tencent.mm.plugin.sns.storage.SnsInfo r18) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.l(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, com.tencent.mm.plugin.sns.storage.SnsInfo):void");
    }

    public final void m(BaseViewHolder baseViewHolder, SnsInfo snsInfo) {
        p2 p2Var;
        String str;
        SnsMethodCalculate.markStartTimeMs("checkWsFoldDebug", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        baseViewHolder.F0.setVisibility(8);
        pp ppVar = this.f159344h;
        if (ppVar != null) {
            SnsMethodCalculate.markStartTimeMs("isWsFoldDebugEnable", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            SnsMethodCalculate.markEndTimeMs("isWsFoldDebugEnable", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            if (ppVar.f160265w) {
                q2 q2VarLd = l4.ld();
                long j16 = snsInfo.field_snsId;
                q2VarLd.getClass();
                SnsMethodCalculate.markStartTimeMs("getGroup", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
                Cursor cursorA = q2VarLd.f156370d.a("select *,rowid from SnsWsFoldGroup  where SnsWsFoldGroup.bottom<=" + j16 + " AND SnsWsFoldGroup.top>=" + j16, null, 2);
                if (cursorA != null) {
                    if (cursorA.moveToFirst()) {
                        p2Var = new p2();
                        p2Var.convertFrom(cursorA);
                    } else {
                        p2Var = null;
                    }
                    cursorA.close();
                } else {
                    p2Var = null;
                }
                SnsMethodCalculate.markEndTimeMs("getGroup", "com.tencent.mm.plugin.sns.storage.SnsWsFoldGroupStorage");
                if (p2Var != null) {
                    String strS0 = pw3.x0.s0(p2Var.field_top);
                    String strS02 = pw3.x0.s0(p2Var.field_bottom);
                    a2 a2VarIc = l4.ic();
                    a2VarIc.getClass();
                    SnsMethodCalculate.markStartTimeMs("getCursorByTimeLineSeqIncluded", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    SnsMethodCalculate.markStartTimeMs("getFullTimeLineSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    SnsMethodCalculate.markEndTimeMs("getFullTimeLineSql", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    if (strS0 == null || !strS0.equals("")) {
                        str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 )  AND " + a2VarIc.i2(strS0);
                    } else {
                        str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ";
                    }
                    if (a2VarIc.y4(strS02)) {
                        str = str + " AND " + a2VarIc.X1(strS02);
                    }
                    Cursor cursorJ = a2VarIc.f156212d.j(str + a2.f156200o, null);
                    SnsMethodCalculate.markEndTimeMs("getCursorByTimeLineSeqIncluded", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
                    ArrayList arrayList = new ArrayList();
                    if (cursorJ != null) {
                        while (cursorJ.moveToNext()) {
                            SnsInfo snsInfo2 = new SnsInfo();
                            snsInfo2.convertFrom(cursorJ);
                            arrayList.add(snsInfo2);
                        }
                        cursorJ.close();
                    }
                    int i16 = 0;
                    while (true) {
                        if (i16 >= arrayList.size()) {
                            i16 = 0;
                            break;
                        } else if (((SnsInfo) arrayList.get(i16)).field_snsId == snsInfo.field_snsId) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    baseViewHolder.F0.setText("top:" + strS0 + "bottom:" + strS02 + "\nsnsid:" + pw3.x0.s0(snsInfo.field_snsId) + "\nindexInGroup:" + i16);
                    baseViewHolder.F0.setVisibility(0);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkWsFoldDebug", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:647:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:651:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x0bf1  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0bf5  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0c01  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0c0b  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0c17  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0c2b  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x0c3c  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x0caa  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0cef  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0d82  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x0dac  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0dd7  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0e06  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x0e2a  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x0e72  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0e8f  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0e92  */
    /* JADX WARN: Removed duplicated region for block: B:800:0x0ee7  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x0efa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r46, int r47, com.tencent.mm.plugin.sns.storage.SnsInfo r48, com.tencent.mm.protocal.protobuf.TimeLineObject r49, int r50, com.tencent.mm.plugin.sns.ui.pp r51, com.tencent.mm.plugin.sns.ui.vs r52) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.o(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp, com.tencent.mm.plugin.sns.ui.vs):void");
    }

    public final void p(ADInfo aDInfo, BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("fillDynamicAdTailItem", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (aDInfo == null || baseViewHolder == null) {
            m2.j("MicroMsg.BaseTimeLineItem", "adInfo or holder is null", null);
            SnsMethodCalculate.markEndTimeMs("fillDynamicAdTailItem", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
            return;
        }
        try {
            if (aDInfo.adChainType == 1 && !x8.K0(aDInfo.adActionExtTailFormattedWording)) {
                String strSubstring = aDInfo.adActionExtTailUserDisplayName;
                String str = aDInfo.adActionExtTailFormattedWording;
                com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Fa(this.f159342f, str, baseViewHolder.F.getTextSize(), 1));
                d0Var.a(null, str, 33);
                TextPaint paint = baseViewHolder.F.getPaint();
                int i16 = 0;
                if (is4.a.c(this.f159342f, (int) Layout.getDesiredWidth(d0Var, 0, d0Var.length(), paint)) > 210) {
                    while (strSubstring.length() > 1) {
                        strSubstring = strSubstring.substring(i16, strSubstring.length() - 2);
                        String str2 = aDInfo.adActionExtTailWording;
                        Object[] objArr = new Object[1];
                        objArr[i16] = strSubstring + "...";
                        String str3 = String.format(str2, objArr);
                        com.tencent.mm.pluginsdk.ui.span.d0 d0Var2 = new com.tencent.mm.pluginsdk.ui.span.d0(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Fa(this.f159342f, str3, baseViewHolder.F.getTextSize(), 1));
                        d0Var2.a(null, str3, 33);
                        int iC = is4.a.c(this.f159342f, (int) Layout.getDesiredWidth(d0Var2, 0, d0Var2.length(), paint));
                        baseViewHolder.F.setText(d0Var2, TextView.BufferType.SPANNABLE);
                        baseViewHolder.F.setVisibility(0);
                        if (iC <= 210) {
                            break;
                        } else {
                            i16 = 0;
                        }
                    }
                } else {
                    baseViewHolder.F.setText(d0Var, TextView.BufferType.SPANNABLE);
                    baseViewHolder.F.setVisibility(0);
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.BaseTimeLineItem", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("fillDynamicAdTailItem", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public abstract void q(BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar);

    public final String r(BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("getContentAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        String content = baseViewHolder.f159378m.getContent();
        if (TextUtils.isEmpty(content)) {
            content = "";
        }
        String strB = baseViewHolder.b();
        if (!TextUtils.isEmpty(strB)) {
            content = content + "\uff0c" + strB;
        }
        SnsMethodCalculate.markEndTimeMs("getContentAccessibilityDesc", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        return content;
    }

    public final void t(BaseViewHolder baseViewHolder, SnsInfo snsInfo) {
        AdFrameLayout adFrameLayout;
        SnsMethodCalculate.markStartTimeMs("initAdClickQualityRecorder", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (baseViewHolder != null && snsInfo != null && snsInfo.isAd()) {
            MMActivity context = this.f159344h.f160251i;
            nr3.i iVar = nr3.i.f313677a;
            SnsMethodCalculate.markStartTimeMs("isAdClickCoordinateReportHelperDisabled", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
            kotlin.jvm.internal.o.g(context, "context");
            boolean z16 = pw3.l0.l0(iw1.c0.clicfg_ad_timeline_click_quality_click_report_disabled, 0) == 1 || context.getResources().getConfiguration().orientation == 2 || oj.Q() || oj.y() || oj.z(context.getTaskId());
            SnsMethodCalculate.markEndTimeMs("isAdClickCoordinateReportHelperDisabled", "com.tencent.mm.plugin.sns.ad.helper.AdClickCoordinateReportHelper");
            if (!z16 && E()) {
                m2.j("MicroMsg.BaseTimeLineItem", "initAdClickQualityRecorder, snsId = " + snsInfo.getSnsId(), null);
                SnsMethodCalculate.markStartTimeMs("recordClickCoordinate", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
                View view = baseViewHolder.f159397v0;
                if (view == null || (adFrameLayout = (AdFrameLayout) view.findViewById(R.id.n9g)) == null) {
                    SnsMethodCalculate.markEndTimeMs("recordClickCoordinate", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
                } else {
                    adFrameLayout.setOnDispatchTouchEventListener(new a(this, snsInfo, baseViewHolder));
                    SnsMethodCalculate.markEndTimeMs("recordClickCoordinate", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("initAdClickQualityRecorder", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View v(android.app.Activity r21, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r22, int r23, com.tencent.mm.plugin.sns.ui.pp r24, com.tencent.mm.plugin.sns.storage.SnsInfo r25) {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.v(android.app.Activity, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.pp, com.tencent.mm.plugin.sns.storage.SnsInfo):android.view.View");
    }

    public abstract String w();

    public void x(r6 r6Var, BaseViewHolder baseViewHolder, String str, String str2) {
        SnsTranslateResultView snsTranslateResultView;
        SnsMethodCalculate.markStartTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (baseViewHolder != null && (snsTranslateResultView = baseViewHolder.f159380n) != null) {
            snsTranslateResultView.d(r6Var, 1, str, str2, r6Var.f154892g);
            baseViewHolder.f159380n.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("postDescTranslateFinish", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public final void y(vs vsVar, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("reportReadMsg", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (vsVar == null || timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("reportReadMsg", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
            return;
        }
        d8 d8Var = timeLineObject.AppInfo;
        String str = d8Var == null ? null : d8Var.f397209d;
        if (!x8.K0(str)) {
            q1 q1VarAa = ((ur.d) ((v1) bv4.n0.c(v1.class))).aa();
            Activity activity = this.f159342f;
            String str2 = timeLineObject.UserName;
            int i16 = timeLineObject.ContentObj.f408747e;
            String str3 = timeLineObject.statisticsData;
            long j16 = vsVar.f160856j;
            ((f7) q1VarAa).getClass();
            vt2.b1 b1VarA = vt2.a1.a();
            if (b1VarA != null) {
                ((com.tencent.mm.plugin.game.h0) b1VarA).ma(activity, str, str2, i16, 4, str3, j16, "", 0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("reportReadMsg", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }

    public void z(BaseViewHolder baseViewHolder) {
        SnsTranslateResultView snsTranslateResultView;
        SnsMethodCalculate.markStartTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
        if (baseViewHolder != null && (snsTranslateResultView = baseViewHolder.f159380n) != null) {
            snsTranslateResultView.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
    }
}
