package xb4;

import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropSliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeCropViewGroup f422238d;

    public g(TimeCropViewGroup timeCropViewGroup) {
        this.f422238d = timeCropViewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimeCropViewGroup timeCropViewGroup = this.f422238d;
        TimeCropSliderSeekBar seekSlider = timeCropViewGroup.getSeekSlider();
        if (seekSlider != null) {
            seekSlider.f(true, timeCropViewGroup.f165887r + (timeCropViewGroup.f165884o * timeCropViewGroup.f165886q));
        }
        TimeCropSliderSeekBar seekSlider2 = timeCropViewGroup.getSeekSlider();
        if (seekSlider2 != null) {
            seekSlider2.f(false, timeCropViewGroup.f165887r + (timeCropViewGroup.f165885p * timeCropViewGroup.f165886q));
        }
    }
}
