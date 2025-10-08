package ty3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import java.util.HashSet;

/* loaded from: classes4.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f368122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(0);
        this.f368122d = f0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        SuspendableHeroSeekBarView mediaControlBar;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$7");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$7");
        SnsMethodCalculate.markStartTimeMs("access$getSeekBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        f0 f0Var = this.f368122d;
        HeroSeekBarView heroSeekBarView = f0Var.f368140f;
        SnsMethodCalculate.markEndTimeMs("access$getSeekBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
        boolean z16 = false;
        if (heroSeekBarView != null) {
            FlexibleVideoView flexibleVideoViewB3 = f0.B3(f0Var);
            HeroSeekBarView.h(heroSeekBarView, flexibleVideoViewB3 != null ? flexibleVideoViewB3.getVideoSpeedRatio() : 1.0f, false, 2, null);
        }
        if (fz3.d.f234378a.r()) {
            ExpandableHeroSeekBarView expandableHeroSeekBarView = (ExpandableHeroSeekBarView) f0Var.findViewById(R.id.ncv);
            SnsMethodCalculate.markStartTimeMs("access$setExpandableBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            f0Var.f368139e = expandableHeroSeekBarView;
            SnsMethodCalculate.markEndTimeMs("access$setExpandableBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            SnsMethodCalculate.markStartTimeMs("access$getExpandableBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            ExpandableHeroSeekBarView expandableHeroSeekBarView2 = f0Var.f368139e;
            SnsMethodCalculate.markEndTimeMs("access$getExpandableBarView$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC");
            if (expandableHeroSeekBarView2 != null && (mediaControlBar = expandableHeroSeekBarView2.getMediaControlBar()) != null) {
                FlexibleVideoView flexibleVideoViewB32 = f0.B3(f0Var);
                if (flexibleVideoViewB32 != null) {
                    SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                    boolean z17 = flexibleVideoViewB32.f159322r;
                    SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                    z16 = z17;
                }
                mediaControlBar.l(z16);
            }
            FlexibleVideoView flexibleVideoViewB33 = f0.B3(f0Var);
            if (flexibleVideoViewB33 != null) {
                c0 c0Var = new c0(f0Var);
                SnsMethodCalculate.markStartTimeMs("addPlayerStateChangeListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                w64.g gVar = flexibleVideoViewB33.f159318n.f389443e;
                if (gVar != null) {
                    HashSet hashSet = gVar.f389414w;
                    hashSet.add(c0Var);
                    if (hashSet.size() == 1) {
                        gVar.f432422q = new w64.d(gVar);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("addPlayerStateChangeListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$7");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSeekbarUIC$initSeekBar$7");
        return f0Var2;
    }
}
