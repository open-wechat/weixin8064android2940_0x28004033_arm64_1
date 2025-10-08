package ty3;

import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import y45.h3;

/* loaded from: classes3.dex */
public final class s implements h3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f368203a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368204b;

    public s(v vVar, FlexibleVideoView flexibleVideoView) {
        this.f368203a = vVar;
        this.f368204b = flexibleVideoView;
    }

    @Override // y45.h3
    public Rect a() {
        SnsMethodCalculate.markStartTimeMs("getRect", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$2");
        boolean zR = fz3.d.f234378a.r();
        v vVar = this.f368203a;
        if (zR) {
            SnsMethodCalculate.markStartTimeMs("access$findExpandableSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
            vVar.getClass();
            SnsMethodCalculate.markStartTimeMs("findExpandableSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
            ExpandableHeroSeekBarView expandableHeroSeekBarView = (ExpandableHeroSeekBarView) vVar.findViewById(R.id.ncv);
            SnsMethodCalculate.markEndTimeMs("findExpandableSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
            SnsMethodCalculate.markEndTimeMs("access$findExpandableSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
            if (expandableHeroSeekBarView != null) {
                expandableHeroSeekBarView.d(false, true);
            }
        } else {
            HeroSeekBarView heroSeekBarViewB3 = v.B3(vVar);
            if (heroSeekBarViewB3 != null) {
                heroSeekBarViewB3.setInitVisible(false);
            }
        }
        Rect rect = new Rect();
        this.f368204b.getGlobalVisibleRect(rect);
        SnsMethodCalculate.markEndTimeMs("getRect", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$2");
        return rect;
    }
}
