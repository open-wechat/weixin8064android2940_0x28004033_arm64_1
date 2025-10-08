package su3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;

/* loaded from: classes4.dex */
public class a1 implements OnlineVideoView.IVideoViewCallback {

    /* renamed from: a, reason: collision with root package name */
    public final OnlineVideoView f359044a;

    /* renamed from: b, reason: collision with root package name */
    public final CardLayoutManager f359045b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f359046c = false;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f359047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f359048e;

    public a1(b1 b1Var, CardLayoutManager cardLayoutManager, OnlineVideoView onlineVideoView, int i16) {
        this.f359048e = b1Var;
        this.f359047d = -1;
        this.f359044a = onlineVideoView;
        this.f359045b = cardLayoutManager;
        this.f359047d = Math.max(i16, 0);
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void c(int i16) {
        OnlineVideoView onlineVideoView;
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
        try {
            CardLayoutManager cardLayoutManager = this.f359045b;
            if (cardLayoutManager != null) {
                int iP = cardLayoutManager.p();
                if (iP != this.f359047d) {
                    SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
                    return;
                }
                if (this.f359048e.f359063e != null && (onlineVideoView = this.f359044a) != null) {
                    Object tag = onlineVideoView.getTag(R.id.f43203n33);
                    if ((tag instanceof Integer) && ((Integer) tag).intValue() == 1) {
                        this.f359044a.setTag(R.id.f43203n33, 0);
                        this.f359046c = false;
                        b0 b0Var = this.f359048e.f359063e;
                        b0Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("adjustItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                        a0 a0VarD = b0Var.d(iP);
                        if (a0VarD != null) {
                            a0VarD.f359038i += a0VarD.f359041l;
                            a0VarD.f359041l = 0;
                        }
                        SnsMethodCalculate.markEndTimeMs("adjustItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                    }
                    b0 b0Var2 = this.f359048e.f359063e;
                    b0Var2.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                    a0 a0VarD2 = b0Var2.d(iP);
                    if (a0VarD2 != null) {
                        if (i16 >= a0VarD2.f359041l) {
                            a0VarD2.f359041l = i16;
                        }
                        if (a0VarD2.f359039j < i16) {
                            a0VarD2.f359039j = i16;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("updateItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                    int i17 = i16 / 1000;
                    if (!this.f359046c && i17 >= 1) {
                        this.f359046c = true;
                        b0 b0Var3 = this.f359048e.f359063e;
                        b0Var3.getClass();
                        SnsMethodCalculate.markStartTimeMs("updateItemPlayCountOneSecond", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                        a0 a0VarD3 = b0Var3.d(iP);
                        if (a0VarD3 != null) {
                            a0VarD3.f359036g++;
                        }
                        SnsMethodCalculate.markEndTimeMs("updateItemPlayCountOneSecond", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                    }
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void d(int i16) {
        OnlineVideoView onlineVideoView;
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
        try {
            CardLayoutManager cardLayoutManager = this.f359045b;
            if (cardLayoutManager != null) {
                int iP = cardLayoutManager.p();
                this.f359047d = iP;
                b0 b0Var = this.f359048e.f359063e;
                if (b0Var != null && (onlineVideoView = this.f359044a) != null) {
                    b0Var.f(iP, onlineVideoView.getDuration());
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
        try {
            this.f359046c = false;
            CardLayoutManager cardLayoutManager = this.f359045b;
            OnlineVideoView onlineVideoView = this.f359044a;
            b1 b1Var = this.f359048e;
            if (cardLayoutManager != null) {
                int iP = cardLayoutManager.p();
                b0 b0Var = b1Var.f359063e;
                if (b0Var != null && onlineVideoView != null) {
                    b0Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateItemDataFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                    a0 a0VarD = b0Var.d(iP);
                    if (a0VarD != null) {
                        a0VarD.f359037h++;
                        a0VarD.f359038i += a0VarD.f359040k;
                        a0VarD.f359041l = 0;
                    }
                    SnsMethodCalculate.markEndTimeMs("updateItemDataFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardAdChannelData");
                    b1Var.f359063e.f(iP, onlineVideoView.getDuration());
                }
            }
            b1Var.g(cardLayoutManager, onlineVideoView);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper$CardVideoViewCallback");
    }
}
