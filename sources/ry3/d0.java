package ry3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.countdown.PromotionBarLayout;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.oa;
import com.tencent.mm.plugin.sns.ui.qa;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import mt3.a1;
import nr3.s3;
import qu3.p1;
import y45.i2;

/* loaded from: classes4.dex */
public class d0 extends v implements mt3.i0 {
    public View A;
    public View B;
    public View C;
    public View D;
    public PromotionBarLayout E;
    public final a1 F;
    public int G;
    public oa H;
    public qa I;

    /* renamed from: J */
    public LivingDescBarLayout f350685J;
    public ViewGroup K;
    public com.tencent.mm.plugin.sns.ad.widget.living.j0 L;
    public LivingDescBarLayout M;
    public p1 N;
    public ViewStub P;
    public FinderLivingAnimWrapper Q;
    public ViewStub R;
    public AdLivingStreamContainer S;
    public com.tencent.mm.plugin.sns.ad.widget.living.v T;
    public ViewStub U;
    public cr3.k V;
    public ViewGroup W;
    public SnsTimelineVideoView X;
    public boolean Y;
    public final String Z;

    /* renamed from: p */
    public Context f350687p;

    /* renamed from: q */
    public TextView f350690q;

    /* renamed from: q1 */
    public CommonShakeLogic f350691q1;

    /* renamed from: r */
    public TextView f350692r;

    /* renamed from: s */
    public View f350694s;

    /* renamed from: t */
    public Button f350695t;

    /* renamed from: u */
    public Button f350696u;

    /* renamed from: v */
    public View f350697v;

    /* renamed from: w */
    public View f350698w;

    /* renamed from: x */
    public ImageView f350699x;

    /* renamed from: x0 */
    public com.tencent.mm.plugin.sns.ui.widget.l f350700x0;

    /* renamed from: y */
    public MaskImageView f350701y;

    /* renamed from: y0 */
    public View f350702y0;

    /* renamed from: z */
    public SnsCardAdTagListView f350703z;

    /* renamed from: p0 */
    public final Handler f350688p0 = new Handler(Looper.getMainLooper());

    /* renamed from: l1 */
    public final au3.l f350686l1 = new z(this);

    /* renamed from: p1 */
    public boolean f350689p1 = false;

    /* renamed from: r1 */
    public final boolean f350693r1 = CommonShakeLogic.e();

    public d0(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var) {
        this.f350791d = timeLineObject;
        this.f350792e = snsInfo;
        this.f350798n = iVar;
        this.F = a1Var;
        this.Z = snsInfo.getLocalid();
    }

    @Override // mt3.i0
    public void c(String str) {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f350792e) && (vVar = this.T) != null) {
            vVar.b();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    @Override // ry3.v
    public void d(View view, View view2) throws Resources.NotFoundException {
        int i16;
        int i17;
        int i18;
        ViewStub viewStub;
        com.tencent.mm.plugin.sns.ui.widget.l lVarG;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        this.f350793f = view;
        this.f350687p = view.getContext();
        SnsMethodCalculate.markStartTimeMs("initActiontButtonComponent", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        Object obj = this.f350687p;
        this.f350700x0 = new w(this, "actionButtonLayoutRoot", obj instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) obj : null, this.f350793f);
        SnsMethodCalculate.markEndTimeMs("initActiontButtonComponent", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        this.f350794g = view2;
        View viewFindViewById = this.f350793f.findViewById(R.id.jdk);
        this.B = viewFindViewById;
        if (viewFindViewById instanceof RoundedCornerFrameLayout) {
            ((RoundedCornerFrameLayout) viewFindViewById).setRadius(is4.a.b(this.f350687p, 4));
        }
        this.C = this.f350793f.findViewById(R.id.kmv);
        View viewFindViewById2 = this.f350793f.findViewById(R.id.b8d);
        this.f350694s = viewFindViewById2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f350697v = this.f350793f.findViewById(R.id.bcp);
        this.f350698w = this.f350793f.findViewById(R.id.bcq);
        this.f350699x = (ImageView) this.f350793f.findViewById(R.id.phc);
        View view3 = this.f350697v;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f350698w;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f350701y = (MaskImageView) this.f350793f.findViewById(R.id.n6s);
        this.f350695t = (Button) this.f350793f.findViewById(R.id.b8e);
        this.f350696u = (Button) this.f350793f.findViewById(R.id.b8f);
        this.D = this.f350793f.findViewById(R.id.eu);
        this.W = (ViewGroup) this.f350793f.findViewById(R.id.n6t);
        this.R = (ViewStub) this.f350793f.findViewById(R.id.n4i);
        this.U = (ViewStub) this.f350793f.findViewById(R.id.b9y);
        this.f350699x.setTag("");
        if (this.f350699x.getVisibility() == 0) {
            this.f350699x.setVisibility(4);
        }
        TextView textView = (TextView) this.f350793f.findViewById(R.id.phf);
        textView.setTextSize(0, is4.a.f(a3.f181960a, R.dimen.akg));
        SnsInfo snsInfo = this.f350792e;
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        boolean z16 = true;
        a1 a1Var = this.F;
        if (a1Var != null) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            i16 = a1Var.f306594j;
        } else {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            i16 = 1;
        }
        int iQ = pw3.l0.q(snsInfo, i16, 0);
        ADInfo adInfo = this.f350792e.getAdInfo();
        if (adInfo != null && adInfo.isWeapp() && !this.f350792e.isTurnCardAd()) {
            View view5 = this.f350697v;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f350698w;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(R.string.j6j);
            s3.c(adInfo.actionExtWeApp.f156217a, this.f350699x, adInfo);
        } else if (iQ == 1) {
            View view7 = this.f350697v;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = this.f350698w;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(R.string.j6j);
        } else if (iQ == 3) {
            View view9 = this.f350697v;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = this.f350698w;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText(R.string.clc);
        } else if (qu3.i0.b(adInfo)) {
            y0.o(this.f350697v, true);
            y0.o(this.f350698w, true);
            textView.setText(R.string.m6o);
        }
        if (this.f350697v.getVisibility() == 0) {
            ImageView imageView = (ImageView) this.f350793f.findViewById(R.id.phe);
            if (oj.C()) {
                if (iQ == 3) {
                    imageView.setImageResource(R.raw.album_ad_finder_link_dark_icon);
                } else if (qu3.i0.b(adInfo)) {
                    imageView.setImageResource(R.raw.sns_ad_mini_shop_dark_icon);
                } else {
                    imageView.setImageResource(R.raw.album_ad_link_tag_weapp_dark);
                }
            } else if (iQ == 3) {
                imageView.setImageResource(R.raw.album_ad_finder_link_icon);
            } else if (qu3.i0.b(adInfo)) {
                imageView.setImageResource(R.raw.sns_ad_mini_shop_icon);
            } else {
                imageView.setImageResource(R.raw.album_ad_link_tag_weapp);
            }
        }
        TextView textView2 = (TextView) this.f350793f.findViewById(R.id.cue);
        this.f350692r = textView2;
        textView2.setClickable(false);
        this.f350692r.setLongClickable(false);
        this.Y = true;
        StringBuilder sb6 = new StringBuilder("card ad detail useOnlineVideo=");
        sb6.append(this.Y);
        sb6.append(", snsId=");
        TimeLineObject timeLineObject = this.f350791d;
        sb6.append(timeLineObject != null ? timeLineObject.Id : "");
        sb6.append(", inLargeWindow is ");
        sb6.append(this.f350799o);
        m2.j("MicroMsg.CardAdDetailItemView", sb6.toString(), null);
        Context context = this.f350687p;
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        if (a1Var != null) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            i17 = a1Var.f306594j;
        } else {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            i17 = 1;
        }
        this.G = pw3.l0.u("MicroMsg.CardAdDetailItemView", context, i17, this.f350799o);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f350793f.getLayoutParams();
        marginLayoutParams.topMargin = this.f350687p.getResources().getDimensionPixelOffset(R.dimen.hx);
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.width = this.G;
        marginLayoutParams.height = -2;
        this.f350793f.setLayoutParams(marginLayoutParams);
        m2.j("MicroMsg.CardAdDetailItemView", "initView, contentLayoutParam width is " + marginLayoutParams.width + ", contentLayoutParam height is " + marginLayoutParams.height + ", contentLayoutParam topMargin is " + marginLayoutParams.topMargin + ", contentLayoutParam bottomMargin is " + marginLayoutParams.bottomMargin, null);
        this.f350793f.setBackground(this.f350687p.getResources().getDrawable(R.drawable.b18));
        TextView textView3 = (TextView) this.f350793f.findViewById(R.id.cud);
        this.f350690q = textView3;
        textView3.setClickable(false);
        this.f350690q.setLongClickable(false);
        if (x8.K0(this.f350792e.getAdXml().adCardTitle)) {
            i18 = 8;
            this.f350690q.setVisibility(8);
        } else {
            w1 w1VarGa = w1.ga();
            this.f350690q.getContext();
            this.f350690q.setText(w1VarGa.sa(this.f350792e.getAdXml().adCardTitle, true));
            this.f350690q.setVisibility(0);
            i18 = 8;
        }
        String str = x8.K0(this.f350792e.getAdXml().adCardDesc) ? this.f350791d.ContentDesc : this.f350792e.getAdXml().adCardDesc;
        if (x8.K0(str)) {
            this.f350692r.setVisibility(i18);
        } else {
            w1 w1VarGa2 = w1.ga();
            this.f350692r.getContext();
            this.f350692r.setText(w1VarGa2.sa(str, true));
            this.f350692r.setVisibility(0);
        }
        if (!this.f350792e.getAdXml().hasSelectInfo() && !this.f350792e.getAdXml().hasVoteInfo()) {
            View view11 = this.f350694s;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(Integer.valueOf(i18));
            Collections.reverse(arrayList10);
            ie0.a.d(view11, arrayList10.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qa qaVar = this.I;
            if (qaVar != null) {
                qaVar.b();
            }
        } else if (this.f350792e.getAdXml().isNewStyleVote()) {
            if (this.I == null && (viewStub = (ViewStub) this.f350793f.findViewById(R.id.n21)) != null && y0.g(viewStub) != null) {
                this.I = new qa(this.f350687p, this.f350793f, this.f350798n);
            }
            qa qaVar2 = this.I;
            if (qaVar2 != null) {
                qaVar2.c(this.f350792e, this);
                this.I.d();
            }
            View view12 = this.f350694s;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(Integer.valueOf(i18));
            Collections.reverse(arrayList11);
            ie0.a.d(view12, arrayList11.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView4 = this.f350690q;
            if (textView4 != null) {
                textView4.setVisibility(i18);
            }
            TextView textView5 = this.f350692r;
            if (textView5 != null) {
                textView5.setVisibility(i18);
            }
        } else {
            View view13 = this.f350694s;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(0);
            Collections.reverse(arrayList12);
            ie0.a.d(view13, arrayList12.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            qa qaVar3 = this.I;
            if (qaVar3 != null) {
                qaVar3.b();
            }
            q(this.f350792e);
        }
        f9 f9Var = new f9();
        this.f350795h = f9Var;
        f9Var.f158537h = this.f350793f.findViewById(R.id.n6u);
        f9 f9Var2 = this.f350795h;
        View view14 = f9Var2.f158537h;
        f9Var2.f158533d = view14;
        view14.setOnClickListener(this.f350798n.I);
        f9 f9Var3 = this.f350795h;
        f9Var3.f158538i = (ImageView) f9Var3.f158537h.findViewById(R.id.nhn);
        f9 f9Var4 = this.f350795h;
        f9Var4.f158539j = (MMPinProgressBtn) f9Var4.f158537h.findViewById(R.id.lbi);
        f9 f9Var5 = this.f350795h;
        f9Var5.f158541l = (TextView) f9Var5.f158537h.findViewById(R.id.dgp);
        f9 f9Var6 = this.f350795h;
        f9Var6.f158540k = (TextView) f9Var6.f158537h.findViewById(R.id.dhd);
        this.f350702y0 = this.f350793f.findViewById(R.id.kwm);
        this.A = this.f350793f.findViewById(R.id.n1x);
        SnsMethodCalculate.markStartTimeMs("initCardAdHeader", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        SnsCardAdTagListView snsCardAdTagListView = (SnsCardAdTagListView) this.f350793f.findViewById(R.id.b7k);
        this.f350703z = snsCardAdTagListView;
        snsCardAdTagListView.setActivityContext((Activity) this.f350687p);
        try {
            String snsId = this.f350792e.getSnsId();
            String originSnsId = this.f350703z.getOriginSnsId();
            SnsMethodCalculate.markStartTimeMs("isSameAd", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils");
            if (TextUtils.isEmpty(originSnsId) || !originSnsId.equals(snsId)) {
                SnsMethodCalculate.markEndTimeMs("isSameAd", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils");
                z16 = false;
            } else {
                SnsMethodCalculate.markEndTimeMs("isSameAd", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils");
            }
            if (!z16) {
                this.f350703z.removeAllViews();
                if (((ArrayList) this.f350792e.getAdXml().adCardTagInfo.f156295a).size() > 0) {
                    this.f350703z.setVisibility(0);
                    this.f350703z.setTagSpace(is4.a.b(this.f350687p, i18));
                    this.f350703z.a(this.f350792e.getAdXml().adCardTagInfo.f156295a);
                }
                this.f350703z.setOriginSnsId(snsId);
            } else if (((ArrayList) this.f350792e.getAdXml().adCardTagInfo.f156295a).size() > 0) {
                this.f350703z.setVisibility(0);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.CardAdDetailItemView", e16.toString(), null);
        }
        if (pw3.l0.S(this.f350687p)) {
            this.f350703z.setVisibility(i18);
        }
        com.tencent.mm.plugin.sns.ui.widget.l lVar = this.f350700x0;
        if (lVar != null && (lVarG = lVar.g("singleActionButton")) != null && lVarG.n(this.f350792e)) {
            this.f350703z.setVisibility(i18);
        }
        if (!x8.K0(this.f350792e.getAdXml().adCard3dHeadTitle)) {
            View view15 = this.A;
            ArrayList arrayList13 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList13.add(0);
            Collections.reverse(arrayList13);
            ie0.a.d(view15, arrayList13.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initCardAdHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view15.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view15, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initCardAdHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = this.A.findViewById(R.id.n1y);
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(0);
            Collections.reverse(arrayList14);
            ie0.a.d(viewFindViewById3, arrayList14.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initCardAdHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initCardAdHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) this.A.findViewById(R.id.n1y)).setText(this.f350792e.getAdXml().adCard3dHeadTitle);
        }
        if (!x8.K0(this.f350792e.getAdXml().adCard3dHeadUrl)) {
            mx3.t0.a(this.f350792e.getAdXml().adCard3dHeadUrl, false, 41, 0, new a0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initCardAdHeader", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        this.f350701y.setVisibility(i18);
        this.f350701y.setScaleType(i2.CENTER_CROP);
        View view16 = this.f350795h.f158533d;
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(Integer.valueOf(i18));
        Collections.reverse(arrayList15);
        ie0.a.d(view16, arrayList15.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view16.setVisibility(((Integer) arrayList15.get(0)).intValue());
        ie0.a.f(view16, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "initView", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f350793f.setOnClickListener(this.f350798n.S);
        this.P = (ViewStub) view.findViewById(R.id.k6);
        SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        if (a1Var != null) {
            String strV = pw3.x0.V(this.f350792e);
            if (!TextUtils.isEmpty(strV) && !"0".equals(strV)) {
                a1Var.a(strV, this);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    @Override // ry3.v
    public void g() {
        boolean zA;
        SnsInfo snsInfo;
        SnsTimelineVideoView snsTimelineVideoView;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        try {
            zA = com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f350792e);
            m2.j("MicroMsg.CardAdDetailItemView", "onPause, hasPlayedVideo=" + this.f350689p1 + ", useOnlineVideo=" + this.Y + ", isAdLivingStream=" + zA, null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.CardAdDetailItemView", "onPause, exp=" + th6.toString(), null);
        }
        if (zA) {
            this.T.g();
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            return;
        }
        if (this.f350689p1 && this.f350795h != null) {
            if (this.Y && (snsTimelineVideoView = this.X) != null) {
                snsTimelineVideoView.C();
            }
            a1 a1Var = this.F;
            if (a1Var != null && (snsInfo = this.f350792e) != null) {
                a1Var.s(snsInfo.field_snsId);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    @Override // ry3.v
    public void h() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        CommonShakeLogic commonShakeLogic = this.f350691q1;
        if (commonShakeLogic != null) {
            commonShakeLogic.d2();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:253|(3:255|(1:257)(1:258)|259)(2:260|(25:267|(7:269|(1:273)|274|(1:276)(3:277|(1:279)|280)|281|(1:285)|286)(8:287|(1:289)|290|(2:292|(1:294)(2:295|(1:297)(2:298|(1:300)(2:301|(1:303)))))(2:304|(1:306)(2:307|(1:313)(1:312)))|314|(5:316|(1:318)(1:319)|320|(1:322)(1:323)|324)|325|(5:327|(1:329)(1:330)|331|(1:333)|334)(1:335))|336|337|(1:341)|342|(1:344)(2:345|(1:351))|352|447|353|(1:367)(3:358|(1:365)(1:364)|366)|(4:369|(1:373)|374|(1:376))(2:377|(1:379))|380|449|381|(1:388)(1:387)|389|(14:391|(1:395)|396|(4:400|(1:402)|403|(1:405))|406|407|415|(1:417)|418|448|419|(2:429|(1:431))(4:423|(1:425)|426|(1:428))|435|(1:441))(2:408|(1:410))|414|415|(0)|418|448|419|(5:421|429|(0)|435|(3:437|439|441))(0))(1:265))|266|337|(2:339|341)|342|(0)(0)|352|447|353|(8:355|357|367|(0)(0)|380|449|381|(11:383|388|389|(0)(0)|414|415|(0)|418|448|419|(0)(0))(0))(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:267|(7:269|(1:273)|274|(1:276)(3:277|(1:279)|280)|281|(1:285)|286)(8:287|(1:289)|290|(2:292|(1:294)(2:295|(1:297)(2:298|(1:300)(2:301|(1:303)))))(2:304|(1:306)(2:307|(1:313)(1:312)))|314|(5:316|(1:318)(1:319)|320|(1:322)(1:323)|324)|325|(5:327|(1:329)(1:330)|331|(1:333)|334)(1:335))|336|337|(1:341)|342|(1:344)(2:345|(1:351))|352|447|353|(1:367)(3:358|(1:365)(1:364)|366)|(4:369|(1:373)|374|(1:376))(2:377|(1:379))|380|449|381|(1:388)(1:387)|389|(14:391|(1:395)|396|(4:400|(1:402)|403|(1:405))|406|407|415|(1:417)|418|448|419|(2:429|(1:431))(4:423|(1:425)|426|(1:428))|435|(1:441))(2:408|(1:410))|414|415|(0)|418|448|419|(5:421|429|(0)|435|(3:437|439|441))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0817, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0818, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAdDetailItemView", "refreshCommonShakeView, exp=" + r0, null);
        pw3.p.c("refreshCommonShakeView, cardAdDetail", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:344:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06a9 A[Catch: all -> 0x0708, TryCatch #1 {all -> 0x0708, blocks: (B:353:0x0679, B:355:0x0681, B:358:0x0688, B:360:0x0690, B:362:0x069a, B:366:0x06a5, B:369:0x06af, B:371:0x06b9, B:373:0x06c6, B:374:0x06ce, B:376:0x06d2, B:377:0x06ff, B:379:0x0703, B:367:0x06a9), top: B:447:0x0679 }] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x06af A[Catch: all -> 0x0708, TryCatch #1 {all -> 0x0708, blocks: (B:353:0x0679, B:355:0x0681, B:358:0x0688, B:360:0x0690, B:362:0x069a, B:366:0x06a5, B:369:0x06af, B:371:0x06b9, B:373:0x06c6, B:374:0x06ce, B:376:0x06d2, B:377:0x06ff, B:379:0x0703, B:367:0x06a9), top: B:447:0x0679 }] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x06ff A[Catch: all -> 0x0708, TryCatch #1 {all -> 0x0708, blocks: (B:353:0x0679, B:355:0x0681, B:358:0x0688, B:360:0x0690, B:362:0x069a, B:366:0x06a5, B:369:0x06af, B:371:0x06b9, B:373:0x06c6, B:374:0x06ce, B:376:0x06d2, B:377:0x06ff, B:379:0x0703, B:367:0x06a9), top: B:447:0x0679 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0730 A[Catch: all -> 0x07ad, TryCatch #3 {all -> 0x07ad, blocks: (B:381:0x0712, B:383:0x071a, B:385:0x0720, B:389:0x072b, B:391:0x0730, B:393:0x073a, B:395:0x0747, B:396:0x0755, B:400:0x075c, B:402:0x0760, B:403:0x0767, B:405:0x0790, B:406:0x0798, B:408:0x07a3, B:410:0x07a7), top: B:449:0x0712 }] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07a3 A[Catch: all -> 0x07ad, TRY_ENTER, TryCatch #3 {all -> 0x07ad, blocks: (B:381:0x0712, B:383:0x071a, B:385:0x0720, B:389:0x072b, B:391:0x0730, B:393:0x073a, B:395:0x0747, B:396:0x0755, B:400:0x075c, B:402:0x0760, B:403:0x0767, B:405:0x0790, B:406:0x0798, B:408:0x07a3, B:410:0x07a7), top: B:449:0x0712 }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07ed A[Catch: Exception -> 0x0817, TryCatch #2 {Exception -> 0x0817, blocks: (B:419:0x07e9, B:421:0x07ed, B:423:0x07f5, B:425:0x07f9, B:426:0x07fc, B:428:0x0800, B:429:0x080c, B:431:0x0810), top: B:448:0x07e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x080c A[Catch: Exception -> 0x0817, TryCatch #2 {Exception -> 0x0817, blocks: (B:419:0x07e9, B:421:0x07ed, B:423:0x07f5, B:425:0x07f9, B:426:0x07fc, B:428:0x0800, B:429:0x080c, B:431:0x0810), top: B:448:0x07e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0810 A[Catch: Exception -> 0x0817, TRY_LEAVE, TryCatch #2 {Exception -> 0x0817, blocks: (B:419:0x07e9, B:421:0x07ed, B:423:0x07f5, B:425:0x07f9, B:426:0x07fc, B:428:0x0800, B:429:0x080c, B:431:0x0810), top: B:448:0x07e9 }] */
    @Override // ry3.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2119
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ry3.d0.j():void");
    }

    public final void l(uq3.q0 q0Var, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        if (FinderLivingAnimWrapper.e(q0Var, z16)) {
            if (this.Q == null) {
                this.Q = (FinderLivingAnimWrapper) this.P.inflate();
            }
            if (this.Q != null) {
                x3.i(new b0(this, q0Var, str), 150L);
            }
        } else {
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.Q;
            if (finderLivingAnimWrapper != null) {
                finderLivingAnimWrapper.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    public final void m(SnsInfo snsInfo) {
        LivingDescBarLayout livingDescBarLayout;
        ViewStub viewStub;
        ViewStub viewStub2;
        SnsMethodCalculate.markStartTimeMs("fillLivingStatus", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        try {
            if (o(snsInfo)) {
                TimeLineObject timeLine = snsInfo.getTimeLine();
                if (this.K == null && (viewStub2 = (ViewStub) this.f350793f.findViewById(R.id.ke)) != null) {
                    this.K = (ViewGroup) y0.g(viewStub2);
                }
                if (this.f350685J == null && (viewStub = (ViewStub) this.f350793f.findViewById(R.id.kb)) != null) {
                    this.f350685J = (LivingDescBarLayout) y0.g(viewStub);
                }
                ViewGroup viewGroup = this.K;
                if (viewGroup != null && (livingDescBarLayout = this.f350685J) != null) {
                    if (this.L == null) {
                        this.L = new com.tencent.mm.plugin.sns.ad.widget.living.j0(viewGroup, livingDescBarLayout, this.H);
                    }
                    if (timeLine != null && this.L != null) {
                        uq3.q0 q0Var = snsInfo.getAdXml().adLiveInfo;
                        int iC = com.tencent.mm.plugin.sns.ad.widget.living.i0.c(timeLine.Id, q0Var.f375003a);
                        this.L.g(timeLine.Id, q0Var);
                        this.L.h(iC);
                        com.tencent.mm.plugin.sns.ad.widget.living.i0.a(timeLine.Id, this.L);
                        if (!com.tencent.mm.plugin.sns.ad.widget.living.v.a(snsInfo)) {
                            iu3.g.e().c(1, snsInfo);
                        }
                        l(q0Var, timeLine.Id, com.tencent.mm.plugin.sns.ad.widget.living.j0.f(iC));
                    }
                    if (pw3.l0.S(this.f350687p)) {
                        this.f350685J.setVisibility(8);
                    }
                }
                m2.e("MicroMsg.CardAdDetailItemView", "the livingStatusLayout or livingDescBar is null!!", null);
                SnsMethodCalculate.markEndTimeMs("fillLivingStatus", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
                return;
            }
            ViewGroup viewGroup2 = this.K;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            LivingDescBarLayout livingDescBarLayout2 = this.f350685J;
            if (livingDescBarLayout2 != null) {
                livingDescBarLayout2.setVisibility(8);
            }
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.Q;
            if (finderLivingAnimWrapper != null) {
                finderLivingAnimWrapper.setVisibility(8);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.CardAdDetailItemView", "fillLivingViewInfo, exp=" + Log.getStackTraceString(th6), null);
        }
        SnsMethodCalculate.markEndTimeMs("fillLivingStatus", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    public final void n() {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        View view = this.B;
        if (view instanceof FrameLayout) {
            frameLayout = (FrameLayout) view;
        } else {
            m2.e("MicroMsg.CardAdDetailItemView", "initCommonShakeLogic, mediaContainer err", null);
            frameLayout = null;
        }
        View viewFindViewById = this.f350793f.findViewById(R.id.jn);
        Context context = this.f350687p;
        if (context == null || frameLayout == null || viewFindViewById == null) {
            m2.e("MicroMsg.CardAdDetailItemView", "initCommonShakeLogic, params err", null);
        } else {
            this.f350691q1 = new CommonShakeLogic(context, frameLayout, viewFindViewById, 1, new c0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    public final boolean o(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adLiveInfo == null) {
            SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        return true;
    }

    public final void p() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        m2.j("MicroMsg.CardAdDetailItemView", "showPlayBtn", null);
        View view = this.f350702y0;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "showPlayBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem", "showPlayBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }

    public final void q(SnsInfo snsInfo) throws Resources.NotFoundException {
        int iB;
        SnsMethodCalculate.markStartTimeMs("updateHeaderCardBtnState", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
        if (snsInfo == null || !snsInfo.isCardAd()) {
            SnsMethodCalculate.markEndTimeMs("updateHeaderCardBtnState", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            return;
        }
        int color = this.f350687p.getResources().getColor(R.color.ff);
        int color2 = this.f350687p.getResources().getColor(R.color.BW_0_Alpha_0_2);
        Button button = this.f350695t;
        if (button == null || this.f350696u == null) {
            SnsMethodCalculate.markEndTimeMs("updateHeaderCardBtnState", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
            return;
        }
        button.setOnClickListener(this.f350798n.Q);
        this.f350696u.setOnClickListener(this.f350798n.R);
        boolean z16 = true;
        if (snsInfo.getAdXml().hasVoteInfo() && (iB = r2.b(snsInfo.getAdXml().adVoteInfo.f156383a, snsInfo.getUxinfo())) > 0 && iB <= 2) {
            if (iB == 1) {
                this.f350696u.setTextColor(color2);
                this.f350696u.setText(snsInfo.getAdXml().adVoteInfo.a(1));
                this.f350695t.setTextColor(color);
                this.f350695t.setText(snsInfo.getAdXml().adVoteInfo.b(0));
            } else if (iB == 2) {
                this.f350695t.setTextColor(color2);
                this.f350695t.setText(snsInfo.getAdXml().adVoteInfo.a(0));
                this.f350696u.setTextColor(color);
                this.f350696u.setText(snsInfo.getAdXml().adVoteInfo.b(1));
            }
            z16 = false;
        }
        if (z16) {
            this.f350695t.setTextColor(color);
            this.f350696u.setTextColor(color);
            this.f350695t.setText(snsInfo.getAdXml().getCardSelectLeftTitle());
            this.f350696u.setText(snsInfo.getAdXml().getCardSelectRightTitle());
        }
        SnsMethodCalculate.markEndTimeMs("updateHeaderCardBtnState", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem");
    }
}
