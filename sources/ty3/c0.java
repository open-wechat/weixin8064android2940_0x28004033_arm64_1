package ty3;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes4.dex */
public final class c0 implements ITPPlayerListener.IOnStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f368111d;

    public c0(f0 f0Var) {
        this.f368111d = f0Var;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public final void onStateChange(int i16, int i17) throws Resources.NotFoundException {
        SuspendableHeroSeekBarView mediaControlBar;
        SnsMethodCalculate.markStartTimeMs("onStateChange", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$7$1");
        SnsMethodCalculate.markStartTimeMs("access$getExpandableBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f368111d.f368139e;
        SnsMethodCalculate.markEndTimeMs("access$getExpandableBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        if (expandableHeroSeekBarView != null && (mediaControlBar = expandableHeroSeekBarView.getMediaControlBar()) != null) {
            mediaControlBar.l(i17 == 5);
        }
        SnsMethodCalculate.markEndTimeMs("onStateChange", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$7$1");
    }
}
