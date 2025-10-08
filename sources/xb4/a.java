package xb4;

import android.graphics.Rect;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropSliderSeekBar;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f422222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f422223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f422224f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TimeCropSliderSeekBar f422225g;

    public a(TimeCropSliderSeekBar timeCropSliderSeekBar, int i16, int i17, int i18) {
        this.f422225g = timeCropSliderSeekBar;
        this.f422222d = i16;
        this.f422223e = i17;
        this.f422224f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        TimeCropSliderSeekBar timeCropSliderSeekBar = this.f422225g;
        int i16 = timeCropSliderSeekBar.f165865p * 2;
        int i17 = this.f422222d;
        if (i17 <= i16) {
            throw new IllegalStateException("MaxExtent can not less than sliderWidth * 2");
        }
        timeCropSliderSeekBar.f165857e = true;
        int i18 = this.f422223e;
        timeCropSliderSeekBar.D = i18;
        timeCropSliderSeekBar.f165859g = Math.min(i17, timeCropSliderSeekBar.getWidth() - (i18 * 2));
        timeCropSliderSeekBar.f165860h = Math.max(this.f422224f, timeCropSliderSeekBar.f165865p * 2);
        timeCropSliderSeekBar.e();
        if (timeCropSliderSeekBar.F == null && timeCropSliderSeekBar.G == null) {
            timeCropSliderSeekBar.F = new Rect(timeCropSliderSeekBar.f165863n.getBounds().left, timeCropSliderSeekBar.f165863n.getBounds().top, timeCropSliderSeekBar.f165863n.getBounds().right, timeCropSliderSeekBar.f165863n.getBounds().bottom);
            timeCropSliderSeekBar.G = new Rect(timeCropSliderSeekBar.f165864o.getBounds().left, timeCropSliderSeekBar.f165864o.getBounds().top, timeCropSliderSeekBar.f165864o.getBounds().right, timeCropSliderSeekBar.f165864o.getBounds().bottom);
        }
        timeCropSliderSeekBar.invalidate();
    }
}
