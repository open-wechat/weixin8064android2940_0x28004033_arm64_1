package xu3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;

/* loaded from: classes4.dex */
public class g implements OnlineVideoView.IVideoViewCallback {

    /* renamed from: a, reason: collision with root package name */
    public final OnlineVideoView f427727a;

    /* renamed from: b, reason: collision with root package name */
    public final CardLayoutManager f427728b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f427729c = false;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f427730d;

    public g(h hVar, CardLayoutManager cardLayoutManager, OnlineVideoView onlineVideoView) {
        this.f427730d = hVar;
        this.f427727a = onlineVideoView;
        this.f427728b = cardLayoutManager;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void c(int i16) {
        OnlineVideoView onlineVideoView;
        h hVar = this.f427730d;
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper$CardVideoViewCallback");
        int i17 = i16 / 1000;
        try {
            CardLayoutManager cardLayoutManager = this.f427728b;
            if (cardLayoutManager != null) {
                int iP = cardLayoutManager.p();
                if (hVar.f427735e != null && (onlineVideoView = this.f427727a) != null) {
                    Object tag = onlineVideoView.getTag(R.id.f43203n33);
                    if ((tag instanceof Integer) && ((Integer) tag).intValue() == 1) {
                        onlineVideoView.setTag(R.id.f43203n33, 0);
                        this.f427729c = false;
                        b bVar = hVar.f427735e;
                        bVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("adjustItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                        a aVarD = bVar.d(iP);
                        if (aVarD != null) {
                            aVarD.f427692g += aVarD.f427696k;
                            aVarD.f427696k = 0;
                        }
                        SnsMethodCalculate.markEndTimeMs("adjustItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                    }
                    b bVar2 = hVar.f427735e;
                    int i18 = i17 * 1000;
                    bVar2.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                    a aVarD2 = bVar2.d(iP);
                    if (aVarD2 != null) {
                        aVarD2.f427696k = i18;
                        if (aVarD2.f427693h < i18) {
                            aVarD2.f427693h = i18;
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("updateItemDataPlayTotalTime", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                    if (!this.f427729c && i17 >= 1) {
                        this.f427729c = true;
                        b bVar3 = hVar.f427735e;
                        bVar3.getClass();
                        SnsMethodCalculate.markStartTimeMs("updateItemPlayCountOneSecond", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                        a aVarD3 = bVar3.d(iP);
                        if (aVarD3 != null) {
                            aVarD3.f427690e++;
                        }
                        SnsMethodCalculate.markEndTimeMs("updateItemPlayCountOneSecond", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                    }
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper$CardVideoViewCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void d(int i16) {
        OnlineVideoView onlineVideoView;
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper$CardVideoViewCallback");
        try {
            CardLayoutManager cardLayoutManager = this.f427728b;
            if (cardLayoutManager != null) {
                int iP = cardLayoutManager.p();
                b bVar = this.f427730d.f427735e;
                if (bVar != null && (onlineVideoView = this.f427727a) != null) {
                    bVar.f(iP, onlineVideoView.getDuration());
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper$CardVideoViewCallback");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper$CardVideoViewCallback");
        try {
            this.f427729c = false;
            CardLayoutManager cardLayoutManager = this.f427728b;
            OnlineVideoView onlineVideoView = this.f427727a;
            h hVar = this.f427730d;
            if (cardLayoutManager != null) {
                int iP = cardLayoutManager.p();
                b bVar = hVar.f427735e;
                if (bVar != null && onlineVideoView != null) {
                    bVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("updateItemDataFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                    a aVarD = bVar.d(iP);
                    if (aVarD != null) {
                        aVarD.f427691f++;
                        aVarD.f427692g += aVarD.f427694i;
                        aVarD.f427696k = 0;
                    }
                    SnsMethodCalculate.markEndTimeMs("updateItemDataFinishPlayCount", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                    hVar.f427735e.f(iP, onlineVideoView.getDuration());
                }
            }
            hVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onVideoCompleted", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            if (hVar.f427731a) {
                if (onlineVideoView != null) {
                    onlineVideoView.J(0, true);
                }
            } else if (cardLayoutManager != null) {
                cardLayoutManager.y();
            }
            SnsMethodCalculate.markEndTimeMs("onVideoCompleted", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper$CardVideoViewCallback");
    }
}
