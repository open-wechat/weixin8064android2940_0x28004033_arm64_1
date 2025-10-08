package n04;

import android.os.SystemClock;
import android.widget.SeekBar;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class m implements eq4.d0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SuspendableHeroSeekBarView f308025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f308026e;

    public m(SuspendableHeroSeekBarView suspendableHeroSeekBarView, r rVar) {
        this.f308025d = suspendableHeroSeekBarView;
        this.f308026e = rVar;
    }

    @Override // eq4.d0
    public void b0(SeekBar seekBar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onStopTrackingTouch", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$5");
        r rVar = this.f308026e;
        OnlineVideoView onlineVideoViewD = r.d(rVar);
        if (onlineVideoViewD != null) {
            onlineVideoViewD.W((int) (this.f308025d.c(i16) / 1000), true);
        }
        OnlineVideoView onlineVideoViewD2 = r.d(rVar);
        if (onlineVideoViewD2 != null) {
            onlineVideoViewD2.setAllowStart(true);
        }
        SnsMethodCalculate.markStartTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        SnsMethodCalculate.markEndTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        h hVar = rVar.f308042j;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("dispose", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$DelaySeekTask");
        SnsMethodCalculate.markStartTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        q3 q3Var = hVar.f308009f.f308041i;
        SnsMethodCalculate.markEndTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
        q3Var.removeCallbacks(hVar);
        SnsMethodCalculate.markEndTimeMs("dispose", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$DelaySeekTask");
        ExpandableHeroSeekBarView expandableHeroSeekBarViewE = r.e(rVar);
        if (expandableHeroSeekBarViewE != null) {
            expandableHeroSeekBarViewE.setBarVisibleExcludeControlArea(0);
        }
        ExpandableHeroSeekBarView expandableHeroSeekBarViewE2 = r.e(rVar);
        if (expandableHeroSeekBarViewE2 != null) {
            expandableHeroSeekBarViewE2.setCollapseEnable(true);
        }
        SnsMethodCalculate.markEndTimeMs("onStopTrackingTouch", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$5");
    }

    @Override // eq4.d0
    public void o3(SeekBar seekBar, int i16) {
        SnsMethodCalculate.markStartTimeMs("onStartTrackingTouch", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$5");
        r rVar = this.f308026e;
        OnlineVideoView onlineVideoViewD = r.d(rVar);
        if (onlineVideoViewD != null) {
            onlineVideoViewD.C();
        }
        ExpandableHeroSeekBarView expandableHeroSeekBarViewE = r.e(rVar);
        if (expandableHeroSeekBarViewE != null) {
            expandableHeroSeekBarViewE.setBarVisibleExcludeControlArea(4);
        }
        ExpandableHeroSeekBarView expandableHeroSeekBarViewE2 = r.e(rVar);
        if (expandableHeroSeekBarViewE2 != null) {
            expandableHeroSeekBarViewE2.setCollapseEnable(false);
        }
        SnsMethodCalculate.markEndTimeMs("onStartTrackingTouch", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$5");
    }

    @Override // eq4.d0
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$5");
        if (z16) {
            int iC = (int) (this.f308025d.c(i16) / 1000);
            SnsMethodCalculate.markStartTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            h hVar = this.f308026e.f308042j;
            SnsMethodCalculate.markEndTimeMs("access$getDelaySeekTask$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
            hVar.getClass();
            SnsMethodCalculate.markStartTimeMs("schedule", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$DelaySeekTask");
            hVar.f308007d = iC;
            if (SystemClock.uptimeMillis() - hVar.f308008e > 100) {
                hVar.run();
            } else {
                SnsMethodCalculate.markStartTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                r rVar = hVar.f308009f;
                q3 q3Var = rVar.f308041i;
                SnsMethodCalculate.markEndTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                q3Var.removeCallbacks(hVar);
                SnsMethodCalculate.markStartTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                q3 q3Var2 = rVar.f308041i;
                SnsMethodCalculate.markEndTimeMs("access$getUiMainHandler$p", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar");
                q3Var2.postDelayed(hVar, 100L);
            }
            SnsMethodCalculate.markEndTimeMs("schedule", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$DelaySeekTask");
        }
        SnsMethodCalculate.markEndTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.ui.video.SnsExpandableVideoSeekBar$initControlBar$5");
    }
}
