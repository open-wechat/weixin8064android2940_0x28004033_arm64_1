package su3;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b1 implements vv3.c {

    /* renamed from: a */
    public boolean f359059a;

    /* renamed from: b */
    public boolean f359060b;

    /* renamed from: c */
    public final av3.i f359061c;

    /* renamed from: d */
    public SnsInfo f359062d;

    /* renamed from: e */
    public final b0 f359063e;

    /* renamed from: g */
    public d0 f359065g;

    /* renamed from: i */
    public final int f359067i;

    /* renamed from: f */
    public boolean f359064f = true;

    /* renamed from: h */
    public int f359066h = 0;

    /* renamed from: j */
    public boolean f359068j = false;

    /* renamed from: k */
    public final Handler f359069k = new Handler(Looper.getMainLooper());

    public b1(av3.i iVar, b0 b0Var, int i16) {
        this.f359061c = iVar;
        this.f359063e = b0Var;
        this.f359067i = i16;
    }

    @Override // vv3.c
    public void a(CardLayoutManager cardLayoutManager, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onVisibleItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        try {
            b0 b0Var = this.f359063e;
            if (b0Var != null) {
                b0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("updateItemDataExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                if (i16 == b0Var.f359058i) {
                    SnsMethodCalculate.markEndTimeMs("updateItemDataExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                } else {
                    b0Var.f359058i = i16;
                    a0 a0VarD = b0Var.d(i16);
                    if (a0VarD != null) {
                        a0VarD.f359032c++;
                    }
                    SnsMethodCalculate.markEndTimeMs("updateItemDataExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                }
            }
            SnsMethodCalculate.markStartTimeMs("triggerPlayByItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            h(cardLayoutManager, i16, false, i18);
            SnsMethodCalculate.markEndTimeMs("triggerPlayByItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onVisibleItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }

    @Override // vv3.c
    public void b(CardLayoutManager cardLayoutManager, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        try {
            if (i16 == 1) {
                SnsMethodCalculate.markStartTimeMs("onRecyclerViewPressed", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                this.f359059a = true;
                if (cardLayoutManager != null) {
                    cardLayoutManager.o();
                }
                SnsMethodCalculate.markEndTimeMs("onRecyclerViewPressed", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            } else {
                SnsMethodCalculate.markStartTimeMs("onRecyclerViewPressReleased", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                this.f359059a = false;
                SnsMethodCalculate.markEndTimeMs("onRecyclerViewPressReleased", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }

    @Override // vv3.c
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("onAutoScrollNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        try {
            b0 b0Var = this.f359063e;
            if (b0Var != null) {
                b0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("updateItemDataAutoSlideInCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                a0 a0VarD = b0Var.d(i16);
                if (a0VarD != null) {
                    a0VarD.f359033d++;
                }
                SnsMethodCalculate.markEndTimeMs("updateItemDataAutoSlideInCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onAutoScrollNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }

    @Override // vv3.c
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onNotifyActionUp", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        if (this.f359065g != null) {
            m2.j("SnsAd.SlideFullCardVideoPlayHelper", "onNotifyActionUp, do notifyBindCurrentProductViewData, targetPosition is " + i16, null);
            this.f359065g.b(i16);
        }
        SnsMethodCalculate.markEndTimeMs("onNotifyActionUp", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }

    public final uq3.u0 e(CardLayoutManager cardLayoutManager, int i16) {
        c2 adapter;
        RecyclerView recyclerView;
        SnsMethodCalculate.markStartTimeMs("getAdSlideFullCardItemInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        if (cardLayoutManager == null) {
            SnsMethodCalculate.markEndTimeMs("getAdSlideFullCardItemInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            return null;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("getRecyclerViewAdapter", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            try {
                recyclerView = cardLayoutManager.f154007t;
            } catch (Throwable unused) {
            }
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
                SnsMethodCalculate.markEndTimeMs("getRecyclerViewAdapter", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            } else {
                SnsMethodCalculate.markEndTimeMs("getRecyclerViewAdapter", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                adapter = null;
            }
            if (adapter instanceof x0) {
                uq3.u0 u0VarY = ((x0) adapter).y(i16);
                SnsMethodCalculate.markEndTimeMs("getAdSlideFullCardItemInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                return u0VarY;
            }
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("getAdSlideFullCardItemInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        return null;
    }

    public final y0 f(CardLayoutManager cardLayoutManager, int i16) {
        SnsMethodCalculate.markStartTimeMs("getCardViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        if (cardLayoutManager == null) {
            SnsMethodCalculate.markEndTimeMs("getCardViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            return null;
        }
        try {
            h3 h3VarT = cardLayoutManager.t(i16);
            if (h3VarT instanceof y0) {
                y0 y0Var = (y0) h3VarT;
                SnsMethodCalculate.markEndTimeMs("getCardViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                return y0Var;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("getCardViewHolder", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        return null;
    }

    public void g(CardLayoutManager cardLayoutManager, OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("onVideoCompleted", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        if (this.f359059a) {
            m2.j("SnsAd.SlideFullCardVideoPlayHelper", "onVideoCompleted, mIsContentPressed=true, replay", null);
            if (onlineVideoView != null) {
                onlineVideoView.J(0, true);
            }
        } else if (!this.f359064f) {
            boolean zU = cardLayoutManager.u();
            m2.j("SnsAd.SlideFullCardVideoPlayHelper", "onVideoCompleted, autoLoop=false, isLastItem=" + zU, null);
            if (!zU) {
                cardLayoutManager.y();
            } else if (onlineVideoView != null) {
                m2.j("SnsAd.SlideFullCardVideoPlayHelper", "onVideoCompleted, autoLoop=false, replay", null);
                onlineVideoView.J(0, true);
            }
        } else if (cardLayoutManager != null) {
            cardLayoutManager.y();
        }
        SnsMethodCalculate.markEndTimeMs("onVideoCompleted", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager r22, int r23, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.b1.h(com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager, int, boolean, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager r9, android.view.ViewGroup r10, com.tencent.mm.plugin.sns.storage.SnsInfo r11, wq4.q84 r12, boolean r13) {
        /*
            r8 = this;
            java.lang.String r0 = "playVideo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            av3.i r3 = r8.f359061c
            if (r3 == 0) goto L79
            if (r9 == 0) goto L79
            if (r10 == 0) goto L79
            if (r11 == 0) goto L79
            if (r12 != 0) goto L16
            goto L79
        L16:
            n04.b0 r4 = new n04.b0
            r4.<init>()
            r4.f307991a = r12
            java.lang.String r5 = r11.getLocalid()
            r4.f307992b = r5
            long r5 = r11.field_snsId
            java.lang.String r5 = pw3.x0.t0(r5)
            r4.f307994d = r5
            int r11 = r11.getCreateTime()
            r4.f307993c = r11
            android.content.Context r11 = r10.getContext()
            java.lang.String r5 = r12.f408099d
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r11 = r3.a(r11, r5)
            java.lang.String r5 = "getVideoViewInContainer"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            boolean r6 = bv3.y0.e(r10)
            if (r6 == 0) goto L56
            r6 = 0
            android.view.View r6 = r10.getChildAt(r6)
            boolean r7 = r6 instanceof com.tencent.mm.plugin.sns.ui.OnlineVideoView
            if (r7 == 0) goto L56
            r2 = r6
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r2 = (com.tencent.mm.plugin.sns.ui.OnlineVideoView) r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            goto L59
        L56:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
        L59:
            if (r2 != 0) goto L5f
            r8.k(r11, r9, r10, r4)
            goto L75
        L5f:
            if (r2 != r11) goto L6f
            if (r13 == 0) goto L69
            java.lang.String r9 = r12.f408099d
            r3.f(r2, r9)
            goto L75
        L69:
            java.lang.String r9 = r12.f408099d
            r3.g(r2, r9)
            goto L75
        L6f:
            bv3.y0.c(r10)
            r8.k(r11, r9, r10, r4)
        L75:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L79:
            java.lang.String r9 = "SnsAd.SlideFullCardVideoPlayHelper"
            java.lang.String r10 = "the input params are invalid!!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r10, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.b1.i(com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager, android.view.ViewGroup, com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, boolean):void");
    }

    public final boolean j(int i16, uq3.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("shouldUseLongTimeExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        boolean z16 = false;
        if (i16 < 0 || u0Var == null) {
            m2.e("SnsAd.SlideFullCardVideoPlayHelper", "shouldUseLongTimeExposure, position < 0 or resInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("shouldUseLongTimeExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            return false;
        }
        if (!uq3.w0.d(this.f359062d)) {
            m2.j("SnsAd.SlideFullCardVideoPlayHelper", "shouldUseLongTimeExposure, is not slideItemProduct type", null);
            SnsMethodCalculate.markEndTimeMs("shouldUseLongTimeExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            return false;
        }
        uq3.w0 w0Var = this.f359062d.getAdXml().adSliderFullCardInfo.f375057e;
        if (w0Var == null || !w0Var.a()) {
            m2.j("SnsAd.SlideFullCardVideoPlayHelper", "shouldUseLongTimeExposure, adSlideItemProductInfo is null or not support PAG", null);
            SnsMethodCalculate.markEndTimeMs("shouldUseLongTimeExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            return false;
        }
        if (i16 == 0 && !u0Var.a()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("shouldUseLongTimeExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        return z16;
    }

    public final void k(OnlineVideoView onlineVideoView, CardLayoutManager cardLayoutManager, ViewGroup viewGroup, n04.b0 b0Var) {
        av3.i iVar;
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        if (onlineVideoView != null && (iVar = this.f359061c) != null) {
            b0Var.f307992b = pw3.l0.d(b0Var.f307992b, b0Var.f307991a.f408099d + "_");
            bv3.y0.h(onlineVideoView);
            bv3.y0.n(onlineVideoView, -1, -1);
            bv3.y0.b(viewGroup, onlineVideoView, 0);
            bv3.y0.o(onlineVideoView, true);
            onlineVideoView.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
            onlineVideoView.setVideoScaleType(k1.COVER);
            onlineVideoView.setVideoCallback(new a1(this, cardLayoutManager, onlineVideoView, cardLayoutManager.p()));
            String str = b0Var.f307994d;
            String str2 = b0Var.f307991a.f408099d;
            SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            iVar.h(onlineVideoView, b0Var, str, str2, 0);
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }

    public void l(CardLayoutManager cardLayoutManager) {
        SnsMethodCalculate.markStartTimeMs("triggerPlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
        m2.j("SnsAd.SlideFullCardVideoPlayHelper", "resumePlayByTimeline is called!", null);
        this.f359060b = true;
        if (cardLayoutManager != null) {
            try {
                int iP = cardLayoutManager.p();
                if (iP >= 0) {
                    h(cardLayoutManager, iP, true, 2);
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("triggerPlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
    }
}
