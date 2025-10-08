package wu3;

import android.os.Message;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;

/* loaded from: classes4.dex */
public final class y0 implements OnlineVideoView.IVideoViewCallback {

    /* renamed from: a */
    public final /* synthetic */ int f417529a;

    /* renamed from: b */
    public final /* synthetic */ OnlineVideoView f417530b;

    /* renamed from: c */
    public final /* synthetic */ z0 f417531c;

    public y0(int i16, OnlineVideoView onlineVideoView, z0 z0Var) {
        this.f417529a = i16;
        this.f417530b = onlineVideoView;
        this.f417531c = z0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$startPlay$1");
        int i17 = this.f417529a;
        if (i17 != -1) {
            SnsMethodCalculate.markStartTimeMs("access$getMVideoPlayNotifyHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            x0 x0Var = this.f417531c.f417536d;
            SnsMethodCalculate.markEndTimeMs("access$getMVideoPlayNotifyHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            Message messageObtainMessage = x0Var.obtainMessage(3, i17, i16);
            if (messageObtainMessage != null) {
                messageObtainMessage.sendToTarget();
            }
        }
        SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$startPlay$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$startPlay$1");
        StringBuilder sb6 = new StringBuilder("onStart, pos=");
        int i17 = this.f417529a;
        sb6.append(i17);
        sb6.append(", durationSecond=");
        sb6.append(i16);
        sb6.append(", view.duration=");
        OnlineVideoView onlineVideoView = this.f417530b;
        sb6.append(onlineVideoView.getDuration());
        m2.j("AdLookbookVideoManager", sb6.toString(), null);
        if (i17 != -1) {
            SnsMethodCalculate.markStartTimeMs("access$getMVideoPlayNotifyHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            x0 x0Var = this.f417531c.f417536d;
            SnsMethodCalculate.markEndTimeMs("access$getMVideoPlayNotifyHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            Message messageObtainMessage = x0Var.obtainMessage(1, i17, onlineVideoView.getDuration());
            if (messageObtainMessage != null) {
                messageObtainMessage.sendToTarget();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$startPlay$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$startPlay$1");
        StringBuilder sb6 = new StringBuilder("onCompletion, pos=");
        int i16 = this.f417529a;
        sb6.append(i16);
        m2.j("AdLookbookVideoManager", sb6.toString(), null);
        if (i16 != -1) {
            this.f417530b.J(0, true);
            SnsMethodCalculate.markStartTimeMs("access$getMVideoPlayNotifyHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            x0 x0Var = this.f417531c.f417536d;
            SnsMethodCalculate.markEndTimeMs("access$getMVideoPlayNotifyHandler$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
            Message messageObtainMessage = x0Var.obtainMessage(2, i16, 0);
            if (messageObtainMessage != null) {
                messageObtainMessage.sendToTarget();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$startPlay$1");
    }
}
