package ru3;

import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv3.t0;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mt3.a1;
import mt3.i0;
import n04.e0;
import pw3.x0;
import uq3.g0;

/* loaded from: classes4.dex */
public class c extends BaseTimeLineItem implements n04.d, vv3.i, i0 {
    public xu3.b A;

    /* renamed from: t, reason: collision with root package name */
    public CardLayoutManager f349677t;

    /* renamed from: v, reason: collision with root package name */
    public b f349679v;

    /* renamed from: w, reason: collision with root package name */
    public SnsInfo f349680w;

    /* renamed from: x, reason: collision with root package name */
    public xu3.c f349681x;

    /* renamed from: y, reason: collision with root package name */
    public xu3.h f349682y;

    /* renamed from: u, reason: collision with root package name */
    public final av3.i f349678u = new av3.i();

    /* renamed from: z, reason: collision with root package name */
    public final xu3.d f349683z = new xu3.d();

    public final void G(SnsInfo snsInfo, pp ppVar) {
        a1 a1VarT7;
        l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        if (ppVar == null || (l1Var = ppVar.f160244b) == null || (a1VarT7 = l1Var.f159688c) == null) {
            Activity activity = this.f159342f;
            a1VarT7 = activity instanceof SnsTimeLineUI ? ((SnsTimeLineUI) activity).t7() : null;
        }
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        if (a1VarT7 != null) {
            String strV = x0.V(snsInfo);
            if (!TextUtils.isEmpty(strV) && !"0".equals(strV)) {
                a1VarT7.a(strV, this);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    public void H(View view, SnsInfo snsInfo) {
        a1 a1VarT7;
        SnsMethodCalculate.markStartTimeMs("doMaterialClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        Activity activity = this.f159342f;
        SnsMethodCalculate.markStartTimeMs("makeFinderTopicCardAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        zt3.c cVarA = zt3.a.a(5, activity);
        SnsMethodCalculate.markEndTimeMs("makeFinderTopicCardAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.AdTimelinePartActionMaker");
        if (cVarA != null) {
            zt3.d dVar = new zt3.d();
            Activity activity2 = this.f159342f;
            if ((activity2 instanceof SnsTimeLineUI) && (a1VarT7 = ((SnsTimeLineUI) activity2).t7()) != null) {
                dVar.a("sns_ad_statistic", a1VarT7);
            }
            cVarA.a(view, 0, snsInfo, dVar);
            SnsInfo snsInfo2 = this.f349680w;
            SnsMethodCalculate.markStartTimeMs("doDynamicRequest", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            xu3.c cVar = this.f349681x;
            if (cVar != null) {
                cVar.a(snsInfo2, false);
            }
            SnsMethodCalculate.markEndTimeMs("doDynamicRequest", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        }
        SnsMethodCalculate.markEndTimeMs("doMaterialClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(ru3.b r10, com.tencent.mm.plugin.sns.storage.SnsInfo r11, uq3.g0 r12) {
        /*
            r9 = this;
            java.lang.String r12 = "fillTopicCardContent"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r12, r0)
            xu3.h r1 = r9.f349682y
            if (r1 == 0) goto L18
            java.lang.String r2 = "setSnsInfo"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r1.f427734d = r11
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
        L18:
            androidx.recyclerview.widget.RecyclerView r1 = r10.J0
            if (r1 == 0) goto L71
            androidx.recyclerview.widget.c2 r2 = r1.getAdapter()
            boolean r3 = r2 instanceof xu3.e
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardRecyclerViewAdapter"
            r5 = 1
            if (r3 == 0) goto L56
            r3 = r2
            xu3.e r3 = (xu3.e) r3
            r3.getClass()
            java.lang.String r6 = "isSameSnsInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r4)
            r7 = 0
            if (r11 != 0) goto L3a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
            goto L4f
        L3a:
            com.tencent.mm.plugin.sns.storage.SnsInfo r3 = r3.f427716f     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = pw3.x0.V(r3)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r8 = pw3.x0.V(r11)     // Catch: java.lang.Throwable -> L4c
            boolean r3 = java.util.Objects.equals(r3, r8)     // Catch: java.lang.Throwable -> L4c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
            goto L50
        L4c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r4)
        L4f:
            r3 = r7
        L50:
            if (r3 == 0) goto L56
            r2.notifyDataSetChanged()
            goto L57
        L56:
            r7 = r5
        L57:
            if (r7 == 0) goto L71
            xu3.e r2 = new xu3.e
            androidx.recyclerview.widget.RecyclerView r10 = r10.J0
            r2.<init>(r10, r11)
            r2.setHasStableIds(r5)
            java.lang.String r10 = "setItemClickListener"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r4)
            r2.f427718h = r9
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r4)
            r1.setAdapter(r2)
        L71:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r12, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru3.c.I(ru3.b, com.tencent.mm.plugin.sns.storage.SnsInfo, uq3.g0):void");
    }

    public final void J(b bVar) {
        SnsMethodCalculate.markStartTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        if (bVar == null) {
            SnsMethodCalculate.markEndTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        ViewGroup viewGroup = bVar.H0;
        if (viewGroup == null) {
            m2.e("SnsAd.FinderTopicTimeLineItem", "fillViewHolder::the root null, is it right????", null);
            SnsMethodCalculate.markEndTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        bVar.I0 = (RoundedCornerFrameLayout) viewGroup.findViewById(R.id.n3c);
        bVar.J0 = (RecyclerView) viewGroup.findViewById(R.id.n3b);
        bVar.L0 = (ImageView) viewGroup.findViewById(R.id.n39);
        bVar.M0 = (TextView) viewGroup.findViewById(R.id.n3a);
        bVar.N0 = (StackUpLayout) viewGroup.findViewById(R.id.n38);
        bVar.O0 = (TextView) viewGroup.findViewById(R.id.n37);
        bVar.K0 = (ViewGroup) viewGroup.findViewById(R.id.n3_);
        ImageView imageView = bVar.L0;
        if (imageView != null) {
            imageView.setImageResource(R.raw.sns_ad_finder_topic_item_rear_flag);
        }
        StackUpLayout stackUpLayout = bVar.N0;
        if (stackUpLayout != null) {
            stackUpLayout.setStackUpWidthSize(is4.a.b(this.f159342f, 6));
            int iB = is4.a.b(this.f159342f, 20);
            SnsMethodCalculate.markStartTimeMs("setChildSize", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
            stackUpLayout.f154092e = iB;
            stackUpLayout.f154093f = iB;
            SnsMethodCalculate.markEndTimeMs("setChildSize", "com.tencent.mm.plugin.sns.ad.widget.stackup.StackUpLayout");
        }
        if (bVar.I0 != null) {
            float fB = is4.a.b(this.f159342f, 8);
            bVar.I0.b(fB, fB, 0.0f, 0.0f);
        }
        RecyclerView recyclerView = bVar.J0;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            CardLayoutManager cardLayoutManager = new CardLayoutManager(bVar.J0);
            this.f349677t = cardLayoutManager;
            this.f349682y = new xu3.h(this.f349678u, this.A);
            cardLayoutManager.A(new vv3.g(is4.a.b(this.f159342f, 12), is4.a.b(this.f159342f, 8)));
            this.f349677t.B(this.f349682y);
            bVar.J0.setLayoutManager(this.f349677t);
        }
        this.f349681x = new xu3.c(this.f159342f, bVar.O0, bVar.J0);
        SnsMethodCalculate.markEndTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // vv3.i
    public void b(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            H(view, this.f349680w);
            xu3.b bVar = this.A;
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
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            SnsInfo snsInfo = this.f349680w;
            if (snsInfo != null) {
                String strV = x0.V(snsInfo);
                if (!TextUtils.isEmpty(strV) && strV.equals(str)) {
                    t0.a(this.A);
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            e0.d().k();
            n04.g.a().e(this);
            xu3.h hVar = this.f349682y;
            if (hVar != null) {
                hVar.g(this.f349677t);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            CardLayoutManager cardLayoutManager = this.f349677t;
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            xu3.h hVar = this.f349682y;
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
            if (cardLayoutManager != null) {
                cardLayoutManager.o();
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        RoundedCornerFrameLayout roundedCornerFrameLayout;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            b bVar = this.f349679v;
            if (bVar != null && (roundedCornerFrameLayout = bVar.I0) != null) {
                int[] iArr = new int[2];
                roundedCornerFrameLayout.getLocationOnScreen(iArr);
                int i16 = iArr[0];
                int i17 = iArr[1];
                Rect rect = new Rect(i16, i17, bVar.I0.getWidth() + i16, bVar.I0.getHeight() + i17);
                SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
                return rect;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        return null;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        if (!(baseViewHolder instanceof b)) {
            m2.e("SnsAd.FinderTopicTimeLineItem", "buildContent::the holder is not type of FinderTopicItemViewHolder!!!", null);
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        this.f349679v = (b) baseViewHolder;
        try {
            if (BaseTimeLineItem.s(baseViewHolder) != null) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cot);
                if (!baseViewHolder.f159386q) {
                    this.f349679v.H0 = (ViewGroup) BaseTimeLineItem.s(baseViewHolder).inflate();
                    baseViewHolder.f159386q = true;
                }
            } else if (!baseViewHolder.f159386q) {
                this.f349679v.H0 = (ViewGroup) baseViewHolder.f159370i.findViewById(R.id.f39365jn);
                baseViewHolder.f159386q = true;
            }
            this.A = new xu3.b(1);
            J(this.f349679v);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            CardLayoutManager cardLayoutManager = this.f349677t;
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            xu3.h hVar = this.f349682y;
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
            if (cardLayoutManager != null) {
                cardLayoutManager.o();
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        if (!(baseViewHolder instanceof b)) {
            m2.e("SnsAd.FinderTopicTimeLineItem", "fillItem::the holder is not type of FinderTopicItemViewHolder!!!", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        if (vsVar == null) {
            m2.e("SnsAd.FinderTopicTimeLineItem", "fillItem::the struct is null!!!", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        if (baseViewHolder.f159399w0) {
            m2.j("SnsAd.FinderTopicTimeLineItem", "holder is busy", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        baseViewHolder.f159399w0 = true;
        SnsInfo snsInfo = vsVar.f160842a;
        if (snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            return;
        }
        this.f349680w = snsInfo;
        StringBuilder sb6 = new StringBuilder("ad fillItem, finderTopicItem, pos=");
        sb6.append(i16);
        sb6.append(", snsId=");
        sb6.append(timeLineObject == null ? "" : timeLineObject.Id);
        sb6.append(", hash=");
        sb6.append(hashCode());
        m2.j("SnsAd.FinderTopicTimeLineItem", sb6.toString(), null);
        try {
            b bVar = (b) baseViewHolder;
            g0 g0Var = snsInfo.getAdXml().adFinderTopicInfo;
            SnsMethodCalculate.markStartTimeMs("fillRelationAvatarAndText", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            y0.k(bVar.O0, g0Var.f374911d);
            this.f349683z.c(bVar.N0, snsInfo);
            SnsMethodCalculate.markEndTimeMs("fillRelationAvatarAndText", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            SnsMethodCalculate.markStartTimeMs("fillTopicRearFlagTextAndImage", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            TextView textView = bVar.M0;
            if (textView != null) {
                textView.setText(g0Var.f374910c);
            }
            ViewGroup viewGroup = bVar.K0;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(new a(this, snsInfo));
            }
            SnsMethodCalculate.markEndTimeMs("fillTopicRearFlagTextAndImage", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            I(bVar, snsInfo, g0Var);
            SnsMethodCalculate.markStartTimeMs("doDynamicRequest", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            xu3.c cVar = this.f349681x;
            if (cVar != null) {
                cVar.a(snsInfo, true);
            }
            SnsMethodCalculate.markEndTimeMs("doDynamicRequest", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
            xu3.b bVar2 = this.A;
            if (bVar2 != null) {
                bVar2.e(snsInfo, 0, g0Var);
            }
            G(snsInfo, ppVar);
        } catch (Throwable unused) {
        }
        baseViewHolder.f159399w0 = false;
        h(vsVar, 3);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        try {
            av3.i iVar = this.f349678u;
            if (iVar != null) {
                iVar.i();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.AdFinderTopicTimeLineItem");
        return "AdFinderTopicTimeLineItem";
    }
}
