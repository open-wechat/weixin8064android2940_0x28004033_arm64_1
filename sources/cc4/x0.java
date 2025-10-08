package cc4;

import com.tencent.mm.plugin.mmsight.segment.SliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;

/* loaded from: classes13.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TrackCropView f22911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f22912e;

    public x0(TrackCropView trackCropView, int i16) {
        this.f22911d = trackCropView;
        this.f22912e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TrackCropView trackCropView = this.f22911d;
        SliderSeekBar seekSlider = trackCropView.getSeekSlider();
        int i16 = this.f22912e;
        if (seekSlider != null) {
            seekSlider.f(true, (trackCropView.f166009s + (trackCropView.f166006p * trackCropView.f166008r)) - i16);
        }
        SliderSeekBar seekSlider2 = trackCropView.getSeekSlider();
        if (seekSlider2 != null) {
            seekSlider2.f(false, (trackCropView.f166009s + (trackCropView.f166007q * trackCropView.f166008r)) - i16);
        }
        trackCropView.f166016z = true;
    }
}
