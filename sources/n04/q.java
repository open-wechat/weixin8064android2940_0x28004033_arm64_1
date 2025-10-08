package n04;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import gl.d4;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class q implements OnlineVideoView.IVideoViewCallbackEx {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f308031a;

    /* renamed from: b */
    public final /* synthetic */ OnlineVideoView f308032b;

    public q(WeakReference weakReference, OnlineVideoView onlineVideoView) {
        this.f308031a = weakReference;
        this.f308032b = onlineVideoView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void c(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        SuspendableHeroSeekBarView suspendableHeroSeekBarView = (SuspendableHeroSeekBarView) this.f308031a.get();
        if (suspendableHeroSeekBarView == null) {
            SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        } else {
            suspendableHeroSeekBarView.l(true);
            SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void d(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        SuspendableHeroSeekBarView suspendableHeroSeekBarView = (SuspendableHeroSeekBarView) this.f308031a.get();
        if (suspendableHeroSeekBarView == null) {
            SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        } else {
            suspendableHeroSeekBarView.l(true);
            SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallback
    public void onCompletion() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        SuspendableHeroSeekBarView suspendableHeroSeekBarView = (SuspendableHeroSeekBarView) this.f308031a.get();
        if (suspendableHeroSeekBarView == null) {
            SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
            return;
        }
        suspendableHeroSeekBarView.l(false);
        this.f308032b.H();
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoView.IVideoViewCallbackEx
    public void onPause() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        SuspendableHeroSeekBarView suspendableHeroSeekBarView = (SuspendableHeroSeekBarView) this.f308031a.get();
        if (suspendableHeroSeekBarView == null) {
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        } else {
            suspendableHeroSeekBarView.l(false);
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initPlayStatus$2");
        }
    }
}
