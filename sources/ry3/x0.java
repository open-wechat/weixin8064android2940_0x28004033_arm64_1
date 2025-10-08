package ry3;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import mt3.a1;

/* loaded from: classes4.dex */
public class x0 extends v implements vv3.i, mt3.i0 {
    public xu3.h A;
    public xu3.c C;
    public final xu3.b D;

    /* renamed from: p, reason: collision with root package name */
    public Context f350814p;

    /* renamed from: q, reason: collision with root package name */
    public RoundedCornerFrameLayout f350815q;

    /* renamed from: r, reason: collision with root package name */
    public RecyclerView f350816r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f350817s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f350818t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f350819u;

    /* renamed from: v, reason: collision with root package name */
    public StackUpLayout f350820v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f350821w;

    /* renamed from: x, reason: collision with root package name */
    public CardLayoutManager f350822x;

    /* renamed from: y, reason: collision with root package name */
    public final a1 f350823y;

    /* renamed from: z, reason: collision with root package name */
    public final av3.i f350824z = new av3.i();
    public final xu3.d B = new xu3.d();

    public x0(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var) {
        this.f350791d = timeLineObject;
        this.f350792e = snsInfo;
        this.f350798n = iVar;
        this.f350823y = a1Var;
        this.D = new xu3.b(2);
    }

    @Override // vv3.i
    public void b(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        try {
            l(view, this.f350792e);
            xu3.b bVar = this.D;
            if (bVar != null) {
                SnsMethodCalculate.markStartTimeMs("updateItemDataClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                xu3.a aVarD = bVar.d(i16);
                if (aVarD != null) {
                    aVarD.f427689d++;
                }
                SnsMethodCalculate.markEndTimeMs("updateItemDataClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        try {
            SnsInfo snsInfo = this.f350792e;
            if (snsInfo != null) {
                String strV = pw3.x0.V(snsInfo);
                if (!TextUtils.isEmpty(strV) && strV.equals(str)) {
                    bv3.t0.a(this.D);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }

    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        try {
            m(view, view2);
        } catch (Throwable unused) {
            m2.e("SnsAd.TopicCardDetail", "the init view failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }

    @Override // ry3.v
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        try {
            super.g();
            xu3.h hVar = this.A;
            if (hVar != null) {
                SnsMethodCalculate.markStartTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
                hVar.f427732b = false;
                av3.i iVar = hVar.f427733c;
                if (iVar != null) {
                    try {
                        iVar.d();
                    } catch (Throwable unused) {
                    }
                }
                SnsMethodCalculate.markEndTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            }
            CardLayoutManager cardLayoutManager = this.f350822x;
            if (cardLayoutManager != null) {
                cardLayoutManager.o();
            }
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }

    @Override // ry3.v
    public void j() {
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        try {
            xu3.h hVar = this.A;
            if (hVar != null) {
                hVar.g(this.f350822x);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }

    public void l(View view, SnsInfo snsInfo) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("doMaterialClick", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        Context context = this.f350814p;
        SnsMethodCalculate.markStartTimeMs("makeFinderTopicCardAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        zt3.c cVarA = zt3.a.a(5, context);
        SnsMethodCalculate.markEndTimeMs("makeFinderTopicCardAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        if (cVarA != null) {
            zt3.d dVar = new zt3.d();
            a1 a1Var = this.f350823y;
            if (a1Var != null) {
                dVar.a("sns_ad_statistic", a1Var);
            }
            SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
            if (a1Var != null) {
                SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
                i16 = a1Var.f306594j;
            } else {
                SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
                i16 = 1;
            }
            cVarA.a(view, i16, snsInfo, dVar);
        }
        xu3.c cVar = this.C;
        if (cVar != null) {
            cVar.a(snsInfo, false);
        }
        SnsMethodCalculate.markEndTimeMs("doMaterialClick", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }

    public void m(View view, View view2) {
        SnsInfo snsInfo;
        ViewGroup.LayoutParams layoutParams;
        int i16;
        SnsMethodCalculate.markStartTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        if (view == null || (snsInfo = this.f350792e) == null || snsInfo.getAdXml() == null) {
            m2.s("SnsAd.TopicCardDetail", "the content view is null??? the init view can't complete!!!!", null);
            SnsMethodCalculate.markEndTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
            return;
        }
        uq3.g0 g0Var = this.f350792e.getAdXml().adFinderTopicInfo;
        if (g0Var == null) {
            m2.s("SnsAd.TopicCardDetail", "the adFinderTopicInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
            return;
        }
        a1 a1Var = this.f350823y;
        xu3.b bVar = this.D;
        if (bVar != null) {
            SnsInfo snsInfo2 = this.f350792e;
            SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
            if (a1Var != null) {
                SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
                i16 = a1Var.f306594j;
            } else {
                SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
                i16 = 1;
            }
            bVar.e(snsInfo2, i16, g0Var);
        }
        this.f350814p = view.getContext();
        this.f350815q = (RoundedCornerFrameLayout) view.findViewById(R.id.n3c);
        this.f350816r = (RecyclerView) view.findViewById(R.id.n3b);
        this.f350818t = (ImageView) view.findViewById(R.id.n39);
        this.f350819u = (TextView) view.findViewById(R.id.n3a);
        this.f350820v = (StackUpLayout) view.findViewById(R.id.n38);
        this.f350821w = (TextView) view.findViewById(R.id.n37);
        this.f350817s = (ViewGroup) view.findViewById(R.id.n3_);
        ImageView imageView = this.f350818t;
        if (imageView != null) {
            imageView.setImageResource(R.raw.sns_ad_finder_topic_item_rear_flag);
        }
        ViewGroup viewGroup = this.f350817s;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new w0(this));
        }
        y0.k(this.f350819u, g0Var.f374910c);
        y0.k(this.f350821w, g0Var.f374911d);
        StackUpLayout stackUpLayout = this.f350820v;
        if (stackUpLayout != null) {
            stackUpLayout.setStackUpWidthSize(is4.a.b(this.f350814p, 6));
            int iB = is4.a.b(this.f350814p, 20);
            StackUpLayout stackUpLayout2 = this.f350820v;
            stackUpLayout2.getClass();
            SnsMethodCalculate.markStartTimeMs("setChildSize", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
            stackUpLayout2.f154092e = iB;
            stackUpLayout2.f154093f = iB;
            SnsMethodCalculate.markEndTimeMs("setChildSize", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
            this.B.c(this.f350820v, this.f350792e);
        }
        if (this.f350815q != null) {
            float fB = is4.a.b(this.f350814p, 8);
            this.f350815q.b(fB, fB, 0.0f, 0.0f);
        }
        if (this.f350816r != null) {
            SnsMethodCalculate.markStartTimeMs("resetRecyclerViewLayoutParams", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
            RecyclerView recyclerView = this.f350816r;
            if (recyclerView != null && (layoutParams = recyclerView.getLayoutParams()) != null) {
                layoutParams.height = is4.a.b(this.f350814p, 222);
            }
            SnsMethodCalculate.markEndTimeMs("resetRecyclerViewLayoutParams", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
            this.f350822x = new CardLayoutManager(this.f350816r);
            xu3.h hVar = new xu3.h(this.f350824z, bVar);
            this.A = hVar;
            SnsInfo snsInfo3 = this.f350792e;
            SnsMethodCalculate.markStartTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            hVar.f427734d = snsInfo3;
            SnsMethodCalculate.markEndTimeMs("setSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            this.f350822x.A(new vv3.g(is4.a.b(this.f350814p, 12), is4.a.b(this.f350814p, 8)));
            this.f350822x.B(this.A);
            this.f350816r.setLayoutManager(this.f350822x);
            xu3.e eVar = new xu3.e(this.f350816r, this.f350792e);
            eVar.setHasStableIds(true);
            SnsMethodCalculate.markStartTimeMs("setItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            eVar.f427718h = this;
            SnsMethodCalculate.markEndTimeMs("setItemClickListener", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter");
            this.f350816r.setAdapter(eVar);
        }
        Context context = this.f350814p;
        if (context instanceof Activity) {
            xu3.c cVar = new xu3.c((Activity) context, this.f350821w, this.f350816r);
            this.C = cVar;
            cVar.a(this.f350792e, true);
        }
        SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        if (a1Var != null) {
            String strV = pw3.x0.V(this.f350792e);
            if (!TextUtils.isEmpty(strV) && !"0".equals(strV)) {
                a1Var.a(strV, this);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
        SnsMethodCalculate.markEndTimeMs("initViewInternal", "com.tencent.mm.plugin.sns.ui.detail.item.TopicCardDetailItem");
    }
}
