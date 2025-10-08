package xb4;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropSliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f422251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(0);
        this.f422251d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        TimeCropViewGroup timeCropViewGroup = (TimeCropViewGroup) ((ViewGroup) ((oh5.n) this.f422251d.f422253g).getValue()).findViewById(R.id.oi4);
        TimeCropSliderSeekBar seekSlider = timeCropViewGroup.getSeekSlider();
        if (seekSlider != null) {
            seekSlider.d();
        }
        return timeCropViewGroup;
    }
}
