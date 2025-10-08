package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MultiTrackCropView f22864d;

    public g0(MultiTrackCropView multiTrackCropView) {
        this.f22864d = multiTrackCropView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiTrackCropView multiTrackCropView = this.f22864d;
        Objects.toString(multiTrackCropView.f165977q);
        multiTrackCropView.dispatchTouchEvent(multiTrackCropView.f165977q);
    }
}
