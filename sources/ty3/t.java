package ty3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import gx3.w0;
import pw3.x0;
import y45.i3;

/* loaded from: classes3.dex */
public final class t implements i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f368205a;

    public t(v vVar) {
        this.f368205a = vVar;
    }

    @Override // y45.i3
    public void a(int i16, float f16) {
        HeroSeekBarView heroSeekBarViewB3;
        SnsMethodCalculate.markStartTimeMs("scaleEnd", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$3");
        if (!fz3.d.f234378a.r()) {
            if (x0.i0() && (heroSeekBarViewB3 = v.B3(this.f368205a)) != null) {
                heroSeekBarViewB3.setInitVisible(true);
            }
            w0.f256930a.a(i16, f16);
        }
        SnsMethodCalculate.markEndTimeMs("scaleEnd", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$3");
    }
}
