package xu3;

import android.view.ViewGroup;
import android.widget.ImageView;
import av3.i;
import bv3.y0;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import n04.b0;

/* loaded from: classes4.dex */
public class h implements vv3.c {

    /* renamed from: a */
    public boolean f427731a;

    /* renamed from: b */
    public boolean f427732b;

    /* renamed from: c */
    public final i f427733c;

    /* renamed from: d */
    public SnsInfo f427734d;

    /* renamed from: e */
    public final b f427735e;

    public h(i iVar, b bVar) {
        this.f427733c = iVar;
        this.f427735e = bVar;
    }

    @Override // vv3.c
    public void a(CardLayoutManager cardLayoutManager, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("onVisibleItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        try {
            b bVar = this.f427735e;
            if (bVar != null) {
                bVar.getClass();
                SnsMethodCalculate.markStartTimeMs("updateItemDataExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                if (i16 == bVar.f427702f) {
                    SnsMethodCalculate.markEndTimeMs("updateItemDataExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                } else {
                    bVar.f427702f = i16;
                    a aVarD = bVar.d(i16);
                    if (aVarD != null) {
                        aVarD.f427688c++;
                    }
                    SnsMethodCalculate.markEndTimeMs("updateItemDataExposure", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardAdChannelData");
                }
            }
            SnsMethodCalculate.markStartTimeMs("triggerPlayByItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            e(cardLayoutManager, i16, false);
            SnsMethodCalculate.markEndTimeMs("triggerPlayByItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onVisibleItemChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
    }

    @Override // vv3.c
    public void b(CardLayoutManager cardLayoutManager, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        try {
            if (i16 == 1) {
                SnsMethodCalculate.markStartTimeMs("onRecyclerViewPressed", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
                this.f427731a = true;
                if (cardLayoutManager != null) {
                    cardLayoutManager.o();
                }
                SnsMethodCalculate.markEndTimeMs("onRecyclerViewPressed", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            } else {
                SnsMethodCalculate.markStartTimeMs("onRecyclerViewPressReleased", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
                this.f427731a = false;
                SnsMethodCalculate.markEndTimeMs("onRecyclerViewPressReleased", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
    }

    @Override // vv3.c
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("onAutoScrollNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        SnsMethodCalculate.markEndTimeMs("onAutoScrollNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
    }

    @Override // vv3.c
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onNotifyActionUp", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        SnsMethodCalculate.markEndTimeMs("onNotifyActionUp", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xu3.h.e(com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager, int, boolean):void");
    }

    public final void f(OnlineVideoView onlineVideoView, CardLayoutManager cardLayoutManager, ViewGroup viewGroup, b0 b0Var) {
        i iVar;
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        if (onlineVideoView != null && (iVar = this.f427733c) != null) {
            y0.h(onlineVideoView);
            y0.n(onlineVideoView, -1, -1);
            y0.b(viewGroup, onlineVideoView, 0);
            y0.o(onlineVideoView, true);
            onlineVideoView.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
            onlineVideoView.setVideoScaleType(k1.COVER);
            onlineVideoView.setVideoCallback(new g(this, cardLayoutManager, onlineVideoView));
            String str = b0Var.f307994d;
            String str2 = b0Var.f307991a.f408099d;
            SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
            iVar.h(onlineVideoView, b0Var, str, str2, 0);
            SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
    }

    public void g(CardLayoutManager cardLayoutManager) {
        SnsMethodCalculate.markStartTimeMs("triggerPlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
        m2.j("SnsAd.TopicCardVideoPlayHelper", "resumePlayByTimeline is called!", null);
        this.f427732b = true;
        if (cardLayoutManager != null) {
            try {
                int iP = cardLayoutManager.p();
                if (iP >= 0) {
                    e(cardLayoutManager, iP, true);
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("triggerPlayByTimeline", "com.tencent.mm.plugin.sns.ad.timeline.item.topic.TopicCardVideoPlayHelper");
    }
}
