package su3;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;

/* loaded from: classes4.dex */
public class e extends BaseTimeLineItem implements n04.d, vv3.i, vv3.h, mt3.i0 {
    public int A;
    public Point B;
    public ViewGroup C;
    public zv3.g D;
    public FrameLayout E;
    public z H;
    public vv3.k I;

    /* renamed from: J, reason: collision with root package name */
    public au3.n f359086J;
    public d0 K;

    /* renamed from: t, reason: collision with root package name */
    public d f359087t;

    /* renamed from: u, reason: collision with root package name */
    public SnsInfo f359088u;

    /* renamed from: v, reason: collision with root package name */
    public CardLayoutManager f359089v;

    /* renamed from: x, reason: collision with root package name */
    public b1 f359091x;

    /* renamed from: y, reason: collision with root package name */
    public b0 f359092y;

    /* renamed from: z, reason: collision with root package name */
    public au3.n f359093z;

    /* renamed from: w, reason: collision with root package name */
    public final av3.i f359090w = new av3.i();
    public final Rect F = new Rect();
    public final Point G = new Point();
    public final zv3.a L = new b(this);

    public void G(View view, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adSliderFullCardInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            return;
        }
        uq3.x0 x0Var = snsInfo.getAdXml().adSliderFullCardInfo;
        List<uq3.u0> list = x0Var.resInfoList;
        if (list == null || list.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            return;
        }
        uq3.u0 u0Var = x0Var.resInfoList.get(i16);
        if (u0Var == null || u0Var.clickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            return;
        }
        int iA = x0Var.a(i16);
        AdClickActionInfo adClickActionInfo = u0Var.clickActionInfo;
        adClickActionInfo.f152819a = 3;
        this.f359093z.p(adClickActionInfo, snsInfo, iA);
        this.f359093z.k(view);
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void H(su3.d r18, com.tencent.mm.plugin.sns.storage.SnsInfo r19, uq3.x0 r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.String r3 = "fillSlideFullCardContent"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            su3.b1 r5 = r0.f359091x
            if (r5 == 0) goto L1e
            java.lang.String r6 = "setSnsInfo"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            r5.f359062d = r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
        L1e:
            com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView r5 = r1.J0
            if (r5 == 0) goto Lb6
            androidx.recyclerview.widget.c2 r6 = r5.getAdapter()
            boolean r7 = r6 instanceof su3.x0
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardRecyclerViewAdapter"
            r9 = 1
            if (r7 == 0) goto L5c
            r7 = r6
            su3.x0 r7 = (su3.x0) r7
            r7.getClass()
            java.lang.String r10 = "isSameSnsInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r8)
            r11 = 0
            if (r2 != 0) goto L40
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r8)
            goto L55
        L40:
            com.tencent.mm.plugin.sns.storage.SnsInfo r7 = r7.f359200e     // Catch: java.lang.Throwable -> L52
            java.lang.String r7 = pw3.x0.V(r7)     // Catch: java.lang.Throwable -> L52
            java.lang.String r12 = pw3.x0.V(r19)     // Catch: java.lang.Throwable -> L52
            boolean r7 = java.util.Objects.equals(r7, r12)     // Catch: java.lang.Throwable -> L52
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r8)
            goto L56
        L52:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r8)
        L55:
            r7 = r11
        L56:
            if (r7 == 0) goto L5c
            r6.notifyDataSetChanged()
            goto L5d
        L5c:
            r11 = r9
        L5d:
            if (r11 == 0) goto Lb6
            com.tencent.mm.plugin.sns.ui.pp r6 = r0.f159344h
            su3.x0 r7 = new su3.x0
            com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView r10 = r1.J0
            au3.n r15 = new au3.n
            android.app.Activity r12 = r0.f159342f
            r13 = 0
            mt3.a1 r14 = r0.J(r6)
            r16 = 0
            su3.c r11 = new su3.c
            r11.<init>(r0, r6, r1)
            r1 = r11
            r11 = r15
            r6 = r15
            r15 = r16
            r16 = r1
            r11.<init>(r12, r13, r14, r15, r16)
            r7.<init>(r10, r2, r6)
            int r1 = r0.A
            r7.w(r1)
            java.lang.String r1 = "getItemMaterialSize"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r8)
            android.graphics.Point r2 = new android.graphics.Point
            int r6 = r7.f359206n
            int r10 = r7.f359207o
            r2.<init>(r6, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r8)
            r0.B = r2
            r7.setHasStableIds(r9)
            java.lang.String r1 = "setItemClickListener"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r8)
            r7.f359203h = r0
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r8)
            java.lang.String r1 = "setItemActionBtnClickListener"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r8)
            r7.f359204i = r0
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r8)
            r5.setAdapter(r7)
        Lb6:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.e.H(su3.d, com.tencent.mm.plugin.sns.storage.SnsInfo, uq3.x0):void");
    }

    public final void I(d dVar) {
        SnsMethodCalculate.markStartTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            return;
        }
        ViewGroup viewGroup = this.f359087t.H0;
        if (viewGroup == null) {
            m2.e("SnsAd.AdSlideFullCardTimeLineItem", "fillViewHolder::the root null, is it right????", null);
            SnsMethodCalculate.markEndTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            return;
        }
        dVar.I0 = (RoundedCornerFrameLayout) viewGroup.findViewById(R.id.n5p);
        dVar.J0 = (AdSlideRecyclerView) viewGroup.findViewById(R.id.n5o);
        dVar.L0 = (ViewStub) viewGroup.findViewById(R.id.qpg);
        View view = dVar.f159373j0;
        if (view instanceof ViewGroup) {
            this.C = (ViewGroup) view;
        }
        if (dVar.J0 != null) {
            this.A = t0.c(this.f159342f, 0, this.f159340d);
            dVar.J0.setHasFixedSize(true);
            this.f359089v = new CardLayoutManager(dVar.J0);
            this.f359091x = new b1(this.f359090w, this.f359092y, 0);
            vv3.k kVar = new vv3.k(is4.a.b(this.f159342f, 12), is4.a.b(this.f159342f, 8));
            this.I = kVar;
            this.f359089v.A(kVar);
            this.f359089v.B(this.f359091x);
            dVar.J0.setLayoutManager(this.f359089v);
            this.f359093z = new au3.n(this.f159342f, 0, J(this.f159344h), null, new a(this, dVar));
        }
        SnsMethodCalculate.markEndTimeMs("fillViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    public mt3.a1 J(pp ppVar) {
        mt3.a1 a1VarT7;
        l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        if (ppVar == null || (l1Var = ppVar.f160244b) == null || (a1VarT7 = l1Var.f159688c) == null) {
            Activity activity = this.f159342f;
            a1VarT7 = activity instanceof SnsTimeLineUI ? ((SnsTimeLineUI) activity).t7() : null;
        }
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        return a1VarT7;
    }

    public void K(CardLayoutManager cardLayoutManager) {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        b1 b1Var = this.f359091x;
        if (b1Var != null) {
            SnsMethodCalculate.markStartTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            b1Var.f359060b = false;
            av3.i iVar = b1Var.f359061c;
            if (iVar != null) {
                try {
                    iVar.d();
                } catch (Throwable unused) {
                }
            }
            SnsMethodCalculate.markEndTimeMs("pausePlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        }
        if (cardLayoutManager != null) {
            cardLayoutManager.o();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // vv3.h
    public void a(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemActionBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            b0 b0Var = this.f359092y;
            if (b0Var != null) {
                SnsMethodCalculate.markStartTimeMs("updateItemDataBtnClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                a0 a0VarD = b0Var.d(i16);
                if (a0VarD != null) {
                    a0VarD.f359035f++;
                }
                SnsMethodCalculate.markEndTimeMs("updateItemDataBtnClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onItemActionBtnClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // vv3.i
    public void b(ViewGroup viewGroup, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            G(view, this.f359088u, i16);
            b0 b0Var = this.f359092y;
            if (b0Var != null) {
                SnsMethodCalculate.markStartTimeMs("updateItemDataClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                a0 a0VarD = b0Var.d(i16);
                if (a0VarD != null) {
                    a0VarD.f359034e++;
                }
                SnsMethodCalculate.markEndTimeMs("updateItemDataClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            b0 b0Var = this.f359092y;
            if (b0Var != null) {
                SnsMethodCalculate.markStartTimeMs("resetCurrentIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                b0Var.f359058i = -1;
                SnsMethodCalculate.markEndTimeMs("resetCurrentIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            }
            if (this.f159342f instanceof ImproveSnsTimelineUI) {
                K(this.f359089v);
            }
            SnsInfo snsInfo = this.f359088u;
            if (snsInfo != null) {
                String strV = pw3.x0.V(snsInfo);
                if (!TextUtils.isEmpty(strV) && strV.equals(str)) {
                    bv3.t0.a(this.f359092y);
                }
            }
            d0 d0Var = this.K;
            if (d0Var != null) {
                d0Var.c();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markStartTimeMs("reportTouchDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            ADXml adXml = this.f359088u.getAdXml();
            boolean z16 = (adXml == null || adXml.touchParticleAnimConfig == null || this.E == null) ? false : true;
            AdSlideRecyclerView adSlideRecyclerView = this.f359087t.J0;
            int totalTouchDuration = (int) adSlideRecyclerView.getTotalTouchDuration();
            int totalTouchCount = adSlideRecyclerView.getTotalTouchCount();
            SnsMethodCalculate.markStartTimeMs("resetTouchReportData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
            m2.j("AdSlideRecyclerView", "reset", null);
            adSlideRecyclerView.V1 = 0L;
            adSlideRecyclerView.X1 = 0L;
            adSlideRecyclerView.W1 = 0;
            SnsMethodCalculate.markEndTimeMs("resetTouchReportData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView");
            bv3.t0.a(new v(this.f359088u, 1, totalTouchDuration, totalTouchCount, z16));
        } catch (Throwable th6) {
            m2.e("SnsAd.AdSlideFullCardTimeLineItem", "reportTouchDuration, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportTouchDuration", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            n04.e0.d().k();
            n04.g.a().e(this);
            b1 b1Var = this.f359091x;
            if (b1Var != null) {
                b1Var.l(this.f359089v);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            K(this.f359089v);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // vv3.h
    public void f(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("onItemProductClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        b0 b0Var = this.f359092y;
        if (b0Var != null) {
            SnsMethodCalculate.markStartTimeMs("updateItemDataProductClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            a0 a0VarD = b0Var.d(i16);
            if (a0VarD != null) {
                a0VarD.f359043n++;
            }
            SnsMethodCalculate.markEndTimeMs("updateItemDataProductClickCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
        }
        SnsMethodCalculate.markEndTimeMs("onItemProductClick", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        RoundedCornerFrameLayout roundedCornerFrameLayout;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            d dVar = this.f359087t;
            if (dVar != null && (roundedCornerFrameLayout = dVar.I0) != null) {
                int[] iArr = new int[2];
                roundedCornerFrameLayout.getLocationOnScreen(iArr);
                int i16 = iArr[0];
                int i17 = iArr[1];
                Rect rect = new Rect(i16, i17, dVar.I0.getWidth() + i16, dVar.I0.getHeight() + i17);
                SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                return rect;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        return null;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        if (!(baseViewHolder instanceof d)) {
            m2.e("SnsAd.AdSlideFullCardTimeLineItem", "buildContent::the holder is not type of AdSlideFullCardItemViewHolder!!!", null);
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            return;
        }
        this.f359087t = (d) baseViewHolder;
        try {
            if (BaseTimeLineItem.s(baseViewHolder) != null) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cq_);
                if (!baseViewHolder.f159386q) {
                    this.f359087t.H0 = (ViewGroup) BaseTimeLineItem.s(baseViewHolder).inflate();
                    baseViewHolder.f159386q = true;
                }
            } else if (!baseViewHolder.f159386q) {
                this.f359087t.H0 = (ViewGroup) baseViewHolder.f159370i.findViewById(R.id.n5j);
                baseViewHolder.f159386q = true;
            }
            this.f359092y = new b0(1);
            I(this.f359087t);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            K(this.f359089v);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0225 A[Catch: all -> 0x022b, TRY_LEAVE, TryCatch #5 {all -> 0x022b, blocks: (B:92:0x0221, B:94:0x0225), top: B:116:0x0221 }] */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r26, int r27, com.tencent.mm.plugin.sns.ui.vs r28, com.tencent.mm.protocal.protobuf.TimeLineObject r29, int r30, com.tencent.mm.plugin.sns.ui.pp r31) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.e.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        try {
            av3.i iVar = this.f359090w;
            if (iVar != null) {
                iVar.i();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        return "AdSlideFullCardTimeLineItem";
    }
}
