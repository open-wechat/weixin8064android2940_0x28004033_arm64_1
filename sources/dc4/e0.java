package dc4;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropSliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f210000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var) {
        super(0);
        this.f210000d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TimeCropViewGroup timeCropViewGroup = (TimeCropViewGroup) ((ViewGroup) ((oh5.n) this.f210000d.f210003g).getValue()).findViewById(R.id.oi4);
        TimeCropSliderSeekBar seekSlider = timeCropViewGroup.getSeekSlider();
        if (seekSlider != null) {
            seekSlider.d();
        }
        return timeCropViewGroup;
    }
}
