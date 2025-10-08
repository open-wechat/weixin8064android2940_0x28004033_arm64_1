package cc4;

import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackRecyclerView;

/* loaded from: classes13.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTrackCropView f22876d;

    public k0(MultiTrackCropView multiTrackCropView) {
        this.f22876d = multiTrackCropView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiTrackCropView multiTrackCropView = this.f22876d;
        MultiTrackRecyclerView multiTrackRecyclerView = multiTrackCropView.f165967d;
        if (multiTrackRecyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        multiTrackRecyclerView.scrollBy(multiTrackCropView.f165973m, 0);
        multiTrackCropView.f165978r = false;
    }
}
